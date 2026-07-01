package com.oubinlab.commonutilbasic.exception;

import com.oubinlab.commonutilbasic.util.I18nUtil;

import java.io.Serial;
import java.util.Map;

/**
 * BizException
 *
 * @description:
 * @version: 1.0
 * @author: oubin on 2023/11/11
 */
public class BizException extends BaseException {

    @Serial
    private static final long serialVersionUID = 5913727621719541968L;

    private BizErrorCode errorCode;

    private Map<String, Object> extendInfo;

    public BizException(String errMessage) {
        super(errMessage);
    }

    public BizException(String errorCode, String errMessage) {
        //todo
    }

    public BizException(BizErrorCode errorCode) {
        super(I18nUtil.getMessageFull(errorCode.name(), errorCode.getErrorContext()));
        this.errorCode = errorCode;
    }

    public BizException(BizErrorCode errorCode, String errMessage) {
        super(errMessage);
        this.errorCode = errorCode;
    }

    public BizException(BizErrorCode errorCode, Map<String, Object> extendInfo) {
        super(I18nUtil.getMessageFull(errorCode.name(), errorCode.getErrorContext()));
        this.errorCode = errorCode;
        this.extendInfo = extendInfo;
    }

    public BizException(BizErrorCode errorCode, String errMessage, Map<String, Object> extendInfo) {
        super(errMessage);
        this.errorCode = errorCode;
        this.extendInfo = extendInfo;
    }



    public BizErrorCode getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(BizErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    public Map<String, Object> getExtendInfo() {
        return extendInfo;
    }

    public void setExtendInfo(Map<String, Object> extendInfo) {
        this.extendInfo = extendInfo;
    }
}
