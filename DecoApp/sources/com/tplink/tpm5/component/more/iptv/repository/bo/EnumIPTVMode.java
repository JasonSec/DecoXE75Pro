package com.tplink.tpm5.component.more.iptv.repository.bo;

import java.util.HashMap;
import java.util.Map;

public enum EnumIPTVMode {
    SINGAPORE_SINGTEL("Singapore-Singtel", 20, 4),
    MALAYSIA_UNIFI("Malaysia-Unifi", 600, (String) null),
    MALAYSIA_MAXIS_1("Malaysia-Maxis1", 823, (String) null),
    MALAYSIA_MAXIS_2("Malaysia-Maxis2", 17, (String) null),
    CUSTOM("Custom", (int) null, (String) null);
    
    private static final Map<String, EnumIPTVMode> stringToEnum = null;
    private final String mode;
    private Integer vlanId;
    private Integer vlanPriority;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIPTVMode enumIPTVMode : values()) {
            stringToEnum.put(enumIPTVMode.getMode(), enumIPTVMode);
        }
    }

    private EnumIPTVMode(String str, Integer num, Integer num2) {
        this.mode = str;
        this.vlanId = num;
        this.vlanPriority = num2;
    }

    public static EnumIPTVMode fromIPTVBean(IPTVBean iPTVBean) {
        if (iPTVBean == null || !iPTVBean.isEnable() || iPTVBean.getMode() == null || iPTVBean.getMode().isEmpty()) {
            return null;
        }
        EnumIPTVMode enumIPTVMode = stringToEnum.get(iPTVBean.getMode());
        if (enumIPTVMode != null) {
            if (iPTVBean.getVlanId() != null) {
                enumIPTVMode.setVlanId(iPTVBean.getVlanId());
            }
            if (iPTVBean.getVlanPriority() != null) {
                enumIPTVMode.setVlanPriority(iPTVBean.getVlanPriority());
            }
        }
        return enumIPTVMode;
    }

    public String getMode() {
        return this.mode;
    }

    public Integer getVlanId() {
        return this.vlanId;
    }

    public Integer getVlanPriority() {
        return this.vlanPriority;
    }

    public void setVlanId(Integer num) {
        this.vlanId = num;
    }

    public void setVlanPriority(Integer num) {
        this.vlanPriority = num;
    }
}
