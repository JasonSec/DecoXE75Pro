package com.tplink.tpm5.component.more.firewall.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class FirewallBean implements Serializable {
    @SerializedName("dos_protection_enable")
    private boolean dosProtectionEnable;
    @SerializedName("spi_firewall_enable")
    private boolean spiFirewallEnable;

    public enum EnumFirewallStatusType {
        ENABLE,
        LIMITED,
        DISABLE
    }

    public FirewallBean() {
        this.spiFirewallEnable = true;
        this.dosProtectionEnable = true;
    }

    public FirewallBean(boolean z10, boolean z11) {
        this.spiFirewallEnable = z10;
        this.dosProtectionEnable = z11;
    }

    public EnumFirewallStatusType getStatus() {
        boolean z10 = this.spiFirewallEnable;
        return (!z10 || !this.dosProtectionEnable) ? (z10 || this.dosProtectionEnable) ? EnumFirewallStatusType.LIMITED : EnumFirewallStatusType.DISABLE : EnumFirewallStatusType.ENABLE;
    }

    public boolean isDosProtectionEnable() {
        return this.dosProtectionEnable;
    }

    public boolean isSpiFirewallEnable() {
        return this.spiFirewallEnable;
    }

    public void setDosProtectionEnable(boolean z10) {
        this.dosProtectionEnable = z10;
    }

    public void setSpiFirewallEnable(boolean z10) {
        this.spiFirewallEnable = z10;
    }
}
