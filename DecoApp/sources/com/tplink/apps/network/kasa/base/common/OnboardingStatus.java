package com.tplink.apps.network.kasa.base.common;

public enum OnboardingStatus {
    NEW("new"),
    CONFIGURED("configured"),
    ILLEGAL("illegal"),
    UNVERIFIED("unverified"),
    AUTO_ONBOARDING("auto_onboarding"),
    AUTO_CONFIGURED("auto_configured");
    
    private String value;

    private OnboardingStatus(String str) {
        this.value = str;
    }

    public static OnboardingStatus fromValue(String str) {
        for (OnboardingStatus onboardingStatus : values()) {
            if (onboardingStatus.getValue().equalsIgnoreCase(str)) {
                return onboardingStatus;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
