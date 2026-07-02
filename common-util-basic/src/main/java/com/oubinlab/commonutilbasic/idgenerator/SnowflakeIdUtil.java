package com.oubinlab.commonutilbasic.idgenerator;

import com.oubinlab.commonutilbasic.exception.BizErrorCode;
import com.oubinlab.commonutilbasic.exception.BizException;

/**
 * SnowflakeIdUtil (fixed)
 *
 * 修复点:
 * 1. nextId() 整体加 synchronized,消除"判断-改序列号-拼ID"过程中的竞态,
 *    避免并发下生成重复 ID。
 * 2. 序列号不再用 AtomicLong 二次 get()读取,而是用同一个已经计算好的局部/
 *    成员变量值直接拼 ID,避免"increment 后被别的线程改动"的问题。
 * 3. 每次赋值都统一 & SEQUENCE_MASK,避免溢出时把高位污染进 workerId 字段。
 *
 * 注意:workerId / datacenterId 仍是静态字段,一个 JVM 进程只能持有一份配置。
 * 如果需要在同一进程内跑多个独立发号器,需要改成实例化的方式。
 *
 * @description:
 * @version: 1.1
 * @author: oubin on 2024/11/27
 */
public class SnowflakeIdUtil {

    private static final long EPOCH = 1672531200000L; // 2023-01-01 00:00:00
    private static final long WORKER_ID_BITS = 5L;
    private static final long DATACENTER_ID_BITS = 5L;
    private static final long SEQUENCE_BITS = 12L;

    private static final long MAX_WORKER_ID = ~(-1L << WORKER_ID_BITS);
    private static final long MAX_DATACENTER_ID = ~(-1L << DATACENTER_ID_BITS);

    private static final long WORKER_ID_SHIFT = SEQUENCE_BITS;
    private static final long DATACENTER_ID_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS;
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS + DATACENTER_ID_BITS;

    private static final long SEQUENCE_MASK = ~(-1L << SEQUENCE_BITS);

    // 允许的最大时钟回拨容忍度(毫秒),超过则直接拒绝生成
    private static final long MAX_BACKWARD_TOLERANCE_MILLIS = 5L;

    private static long workerId;
    private static long datacenterId;

    // 不再需要 AtomicLong:所有访问都在 synchronized 方法内完成
    private static long sequence = 0L;
    private static long lastTimestamp = -1L;

    public static synchronized void init(long workerId, long datacenterId) {
        if (workerId > MAX_WORKER_ID || workerId < 0) {
            throw new BizException(BizErrorCode.SYSTEM_ERROR,
                    String.format("Worker ID must be between 0 and %d", MAX_WORKER_ID)
            );
        }
        if (datacenterId > MAX_DATACENTER_ID || datacenterId < 0) {
            throw new BizException(BizErrorCode.SYSTEM_ERROR,
                    String.format("Datacenter ID must be between 0 and %d", MAX_DATACENTER_ID)
            );
        }
        SnowflakeIdUtil.workerId = workerId;
        SnowflakeIdUtil.datacenterId = datacenterId;
    }

    /**
     * 整个方法加锁,保证"读时间戳 -> 判断 -> 更新序列号/时间戳 -> 拼ID"是一个原子过程。
     * 这是修复重复ID问题的关键。
     */
    public static synchronized long nextId() {
        long timestamp = currentTimeMillis();

        if (timestamp < lastTimestamp) {
            long offset = lastTimestamp - timestamp;
            if (offset <= MAX_BACKWARD_TOLERANCE_MILLIS) {
                // 小幅回拨,原地等待追上即可,不用直接拒绝服务
                timestamp = waitUntilNextMillis(lastTimestamp);
            } else {
                throw new BizException(BizErrorCode.SYSTEM_ERROR,
                        String.format("Clock moved backwards by %d ms. Refusing to generate ID.", offset));
            }
        }

        if (timestamp == lastTimestamp) {
            sequence = (sequence + 1) & SEQUENCE_MASK;
            if (sequence == 0) {
                // 序列号耗尽,等待下一毫秒(此时 sequence 已经是 0,不存在未 mask 的脏值)
                timestamp = waitUntilNextMillis(lastTimestamp);
            }
        } else {
            sequence = 0L;
        }

        lastTimestamp = timestamp;

        // 直接用同一个 sequence 拼 ID,不再二次读取共享状态
        return ((timestamp - EPOCH) << TIMESTAMP_SHIFT) |
                (datacenterId << DATACENTER_ID_SHIFT) |
                (workerId << WORKER_ID_SHIFT) |
                sequence;
    }

    private static long waitUntilNextMillis(long lastTimestamp) {
        long timestamp = currentTimeMillis();
        while (timestamp <= lastTimestamp) {
            timestamp = currentTimeMillis();
        }
        return timestamp;
    }

    private static long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}