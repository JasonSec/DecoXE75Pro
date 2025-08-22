package com.tplink.apps.data.iot.client.model.base.hue;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.io.Serializable;

public class HueBridgeBean extends IotClientBean implements Serializable, a, Cloneable {
    private Integer badge_number;
    private String mac;

    public HueBridgeBean() {
    }

    public HueBridgeBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("mac")) {
                this.mac = t10.Z("mac").G();
            }
            if (t10.d0("badge_number")) {
                this.badge_number = Integer.valueOf(t10.Z("badge_number").o());
            }
        }
    }

    public HueBridgeBean clone() {
        return (HueBridgeBean) super.clone();
    }

    public int getBadge_number() {
        return this.badge_number.intValue();
    }

    public String getMac() {
        return this.mac;
    }

    public void setBadge_number(int i10) {
        this.badge_number = Integer.valueOf(i10);
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
