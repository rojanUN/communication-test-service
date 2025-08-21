package com.swifttech.core.util;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
public class I18nUtils {

    private I18nUtils() {

    }

    public static String messageResolver(String code, Object... args) {
        return MessageResolveUtil.getMessage(code, LocaleContextHolder.getLocale(), args);
    }
}
