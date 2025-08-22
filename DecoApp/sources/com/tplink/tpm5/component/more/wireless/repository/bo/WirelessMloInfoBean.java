package com.tplink.tpm5.component.more.wireless.repository.bo;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WirelessMloInfoBean implements Serializable {
    @SerializedName("config_spec")
    private WirelessSpecBean configSpec;
    private WirelessMloBean mlo;

    public WirelessSpecBean getConfigSpec() {
        return this.configSpec;
    }

    public WirelessMloBean getMlo() {
        return this.mlo;
    }

    public boolean is2g4Enable() {
        WirelessMloBean wirelessMloBean = this.mlo;
        return wirelessMloBean != null && wirelessMloBean.isEnable() && this.mlo.getBand() != null && this.mlo.getBand().contains("band2");
    }

    public boolean is6GEnable() {
        WirelessMloBean wirelessMloBean = this.mlo;
        return wirelessMloBean != null && wirelessMloBean.isEnable() && this.mlo.getBand() != null && this.mlo.getBand().contains("band6");
    }

    public boolean isEnable() {
        WirelessMloBean wirelessMloBean = this.mlo;
        return wirelessMloBean != null && wirelessMloBean.isEnable();
    }

    public boolean onBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.mlo == null) {
            return false;
        }
        boolean z14 = z10 == is2g4Enable() && z11 == (TextUtils.isEmpty(this.mlo.getPassword()) ^ true);
        return z13 ? z14 : z14 && z12 == WirelessBandBean.enableIoTOnboardingEncryptionMode(this.mlo.getEncryptionMode());
    }

    public void setConfigSpec(WirelessSpecBean wirelessSpecBean) {
        this.configSpec = wirelessSpecBean;
    }

    public void setMlo(WirelessMloBean wirelessMloBean) {
        this.mlo = wirelessMloBean;
    }
}
