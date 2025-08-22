package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo;

import com.tplink.nbu.bean.kidshield.AgeGroup;

public enum EnumTMPParentalControlFilterLevel {
    TYKE(0, "tyke"),
    PRE_TEEN(1, "pre_teen"),
    TEEN(2, "teen"),
    ADULT(3, AgeGroup.ADULT);
    
    private final String name;
    private final int value;

    private EnumTMPParentalControlFilterLevel(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
