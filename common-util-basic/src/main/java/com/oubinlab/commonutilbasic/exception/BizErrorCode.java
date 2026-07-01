package com.oubinlab.commonutilbasic.exception;

import com.oubinlab.commonutilbasic.constant.ErrorTypes;
import com.oubinlab.commonutilbasic.vo.interfaces.BaseErrorCode;
import org.apache.commons.lang3.StringUtils;

/**
 * BizErrorCode
 *
 * @Description:
 * @CreateDate: 2023/11/9 21:12
 * @Version: 1.0
 * @Author: oubin
 */
public enum BizErrorCode implements BaseErrorCode {

    SUCCESS(ErrorTypes.SUCCEED, "000", "成功"),

    PARAM_ILLEGAL(ErrorTypes.BIZ, "001", "请求参数非法"),

    CONCURRENT_REQUEST(ErrorTypes.BIZ, "002", "请求过于频繁，请稍后重试"),

    TENANT_ILLEGAL(ErrorTypes.SYSTEM, "003", "租户非法"),

    TENANT_NULL(ErrorTypes.SYSTEM, "004", "租户为空"),

    TENANT_NOT_MATCH(ErrorTypes.SYSTEM, "005", "租户不匹配"),

    USER_HAS_EXISTED(ErrorTypes.BIZ, "010", "用户已经存在"),

    LOGIN_ID_DUPLICATE(ErrorTypes.BIZ, "011", "登录ID重复"),

    USER_NOT_EXIST(ErrorTypes.BIZ, "012", "用户不存在"),

    IDENTIFICATION_NOT_MATCH(ErrorTypes.BIZ, "013", "密码不匹配"),

    USER_STATUS_ERROR(ErrorTypes.BIZ, "014", "用户状态异常"),

    USER_NOT_LOGIN(ErrorTypes.BIZ, "015", "用户未登录"),

    IDENTIFICATION_SAME(ErrorTypes.BIZ, "016", "新旧密码一致"),


    SESSION_UNMATCHED(ErrorTypes.BIZ,"017", "Session不匹配"),

    IDENTIFICATION_EXISTED(ErrorTypes.BIZ, "017", "密码已经存在"),

    TOKEN_EXPIRED(ErrorTypes.BIZ, "020", "Token过期"),

    TOKEN_MISSING(ErrorTypes.BIZ, "021", "Token缺失"),

    TOKEN_UNMATCHED(ErrorTypes.BIZ, "022", "Token不匹配"),

    PERMISSION_DENY(ErrorTypes.BIZ, "030", "暂无权限"),

    VERIFY_CODE_UNMATCHED(ErrorTypes.BIZ, "040", "验证码不匹配"),

    VERIFY_CODE_EXPIRED(ErrorTypes.BIZ, "041", "验证码已过期"),

    VERIFY_CODE_EXISTED(ErrorTypes.BIZ, "042", "验证码已存在"),

    VERIFY_CODE_COMPARE_MAX_TIMES(ErrorTypes.BIZ, "043", "单个验证码已超过最大验证次数"),

    VERIFY_CODE_SEND_MAX_TIMES(ErrorTypes.BIZ, "044", "验证码已超过最大发送次数"),

    VERIFY_CODE_UNIQUE_ERROR(ErrorTypes.BIZ, "045", "验证码唯一键错误"),

    VERIFY_CODE_NOT_EXIST(ErrorTypes.BIZ, "046", "验证码不存在"),

    SYSTEM_ERROR(ErrorTypes.SYSTEM, "-100", "未知系统异常"),

    SIGNING_ERROR(ErrorTypes.BIZ, "-110", "签名错误"),

    ;

    private final String errorType;

    private final String errorCode;

    private final String errorContext;

    /**
     *
     * @param errorType {@link ErrorTypes}
     * @param errorCode error code
     * @param errorContext error context
     */
    BizErrorCode(String errorType, String errorCode, String errorContext) {
        this.errorType = errorType;
        this.errorCode = errorCode;
        this.errorContext = errorContext;
    }

    /**
     * get error code by code
     * @param code code
     * @return
     */
    public static BizErrorCode getByCode(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        for (BizErrorCode errorCode : values()) {
            if (StringUtils.equalsIgnoreCase(errorCode.errorCode, code)) {
                return errorCode;
            }
        }
        return null;
    }
    /**
     * according code get name
     *
     * @param code code
     * @return corresponding name
     */
    public static String getNameByCode(String code) {

        BizErrorCode errorCode = getByCode(code);
        return (errorCode == null) ? "" : errorCode.name();
    }

    @Override
    public String getErrorType() {
        return errorType;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String getErrorContext() {
        return errorContext;
    }
}
