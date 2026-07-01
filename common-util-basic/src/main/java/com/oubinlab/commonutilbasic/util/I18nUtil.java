package com.oubinlab.commonutilbasic.util;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * I18nUtil - 国际化工具类
 *
 * @description: 提供便捷的国际化消息获取方法
 * @version: 1.0
 * @author: oubin on 2026/4/23
 */
@Component
public class I18nUtil {

    private static MessageSource messageSource;

    public I18nUtil(MessageSource messageSource) {
        I18nUtil.messageSource = messageSource;
    }

    /**
     * 根据消息码获取国际化消息
     *
     * @param code 消息码，如 "sign.verification.failed"
     * @return 国际化后的消息文本
     */
    public static String getMessage(String code) {
        return getMessage(code, new Object[]{});
    }

    public static String getMessage(String code, Object arg) {
        return getMessage(code, new Object[]{arg});
    }

    /**
     * 根据消息码和参数获取国际化消息
     *
     * @param code   消息码
     * @param params 消息参数，用于替换占位符 {0}, {1} 等
     * @return 国际化后的消息文本
     */
    public static String getMessage(String code, Object... params) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            return messageSource.getMessage(code, params, locale);
        } catch (Exception e) {
            // 如果找不到对应的消息，返回消息码本身
            return code;
        }
    }

    /**
     * 根据消息码、参数和默认消息获取国际化消息
     *
     * @param code           消息码
     * @param defaultMessage 默认消息（当找不到对应消息时返回）
     * @param params         消息参数
     * @return 国际化后的消息文本
     */
    public static String getMessageFull(String code, String defaultMessage, Object... params) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            return messageSource.getMessage(code, params, defaultMessage, locale);
        } catch (Exception e) {
            return defaultMessage;
        }
    }
}
