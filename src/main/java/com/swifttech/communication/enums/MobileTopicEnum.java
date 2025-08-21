package com.swifttech.communication.enums;

public enum MobileTopicEnum {
    LOCAL_TRANSFER,
    MOBILE_TOP_UP,
    OVERSEAS_TRANSFER,
    TODAY_EXCHANGE_RATE,
    DEPOSIT,
    LOAN,
    ATM_WITHDRAWAL,
    NEW_DEVICE_DETECTED,
    OTHERS;

    public static boolean contains(String value) {
        for (MobileTopicEnum topic : MobileTopicEnum.values()) {
            if (topic.name()
                    .equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }
}
