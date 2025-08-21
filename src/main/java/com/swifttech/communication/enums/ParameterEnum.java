package com.swifttech.communication.enums;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import lombok.Getter;

@Getter
public enum ParameterEnum {

    NAME("Name"),
    USERNAME("username"),
    PASSWORD("password"),
    CODE("code"),
    AMOUNT("Amount"),
    LINK("link"),
    COMPANY_NAME("company name"),
    ENDPOINT("partner kyc endpoint"),
    COMPANY_LOGO("partner logo"),
    PARTNER_KYC_STATUS("partner kyc status"),
    PARTNER_KYC_REMARK("partner kyc remark");
    private final String value;

    ParameterEnum(String value) {
        this.value = value;
    }
}
