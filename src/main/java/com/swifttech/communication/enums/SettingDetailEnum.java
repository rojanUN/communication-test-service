package com.swifttech.communication.enums;
public enum SettingDetailEnum {
    TWILIO_SMS("Twilio Sms"),

    TWILIO_ACCOUNT_SID("Twilio Account SID"),
    TWILIO_AUTH_TOKEN("Twilio Auth Token"),
    TWILIO_FROM_NUMBER("Twilio From Number"),
    ;

    private final String setting;
    SettingDetailEnum(String setting) {
        this.setting = setting.toUpperCase();
    }

    public static SettingDetailEnum getValueOf(String lang) {
        return SettingDetailEnum.valueOf(lang.toUpperCase());
    }


}
