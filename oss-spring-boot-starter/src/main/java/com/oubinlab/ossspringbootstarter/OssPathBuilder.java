package com.oubinlab.ossspringbootstarter;

import org.apache.commons.lang3.RandomStringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * OssPathBuilder
 *
 * @description:
 * @version: 1.0
 * @author: oubin on 2026/5/17
 */
public class OssPathBuilder {

    private static final Logger log = LoggerFactory.getLogger(OssPathBuilder.class);

    private OssPathBuilder() {
    }

    /**
     * 通用文件目录规范
     * 格式: {scene}/{bizType}/{yyyy/MM/dd}/{userId}_{randomId}.{ext}
     *
     * 示例: app1/resume/2026/05/15/1243_a3f8k2m9x1.pdf
     * @param scene 场景
     * @param bizType 业务类型
     * @param originalFilename 原始文件名
     * @param userId 用户ID
     */
    public static String buildFilePath(String scene, String bizType, String originalFilename, String userId) {
        log.info("filePath scene: {}, bizType: {}, originalFilename: {}, userId: {}", scene, bizType, originalFilename, userId);
        String ext = getExtension(originalFilename);
        String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String randomId = RandomStringUtils.randomAlphanumeric(10);
        return String.format("%s/%s/%s/%s_%s.%s", scene, bizType, datePath, randomId, userId, ext);
    }

    private static String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "bin";
        }
        return filename.substring(filename.lastIndexOf(".") + 1);
    }
}