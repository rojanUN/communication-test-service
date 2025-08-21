package com.swifttech.communication.enums;

import lombok.Getter;

@Getter
public enum TopicEnum {
    REGISTER("Register"),
    CUSTOMER_REGISTER("Customer Register"),
    LOGIN("Login"),
    OTP("Otp"),
    FORGOT_PASSWORD("Forgot Password"),
    RESET_PASSWORD("Reset Password"),
    KYC_SUCCESS("KYC Success"),
    KYC_FAILED("KYC Failure"),
    KYC_PENDING("KYC Pending"),
    KYC_EXPIRED("KYC Expired"),
    REGISTRATION_SUCCESS("Registration Success"),
    BENEFICIARY("Beneficiary"),
    DEFAULT("Default"),
    MFA("MFA"),
    RESET_PASSWORD_ADMIN("Reset Password Admin"),
    PARTNER_KYC("Partner Due Diligence Request "),
    PARTNER_KYC_APPROVAL("Partner Due Diligence Success"),
    PARTNER_KYC_REJECTION("Partner Due Diligence Failure"),
    PARTNER_KYC_EXPIRATION("Partner Due Diligence request Expired"),
    TRANSACTION_SUCCESS(" Transaction success"),
    TRANSACTION_FAILURE("Transaction failure"),
    LOCAL_TRANSFER_SUCCESS("Local Transfer Success"),
    LOCAL_TRANSFER_FAILURE("Local Transfer failure"),
    MOBILE_TOPUP_SUCCESS("Mobile Topup success"),
    MOBILE_TOPUP_FAILURE("Mobile Topup failure"),
    TODAYS_EXCHANGE_RATE("Todays exchange rate alert"),
    NEW_DEVICE_DETECTED("New Device Detected");

    private final String value;

    TopicEnum(String value) {
        this.value = value;
    }
}
