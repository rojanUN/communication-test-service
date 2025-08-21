package com.swifttech.communication.enums;
public enum SettingEnum {
    DEFAULT_OTP("Default OTP"),
    SMS_ENABLE("Sms Enable"),
    SMS_MODE("Sms Mode"),
    TWILIO_SMS("Twilio Sms"),
    LIBYA_SMS("Libya Sms");
    private final String setting;
    SettingEnum(String setting) {
        this.setting = setting.toUpperCase();
    }

    public static SettingEnum getValueOf(String lang) {
        return SettingEnum.valueOf(lang.toUpperCase());
    }


}
