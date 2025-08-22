package com.tplink.apps.data.iot.client.model.base.tpra;

import a5.a;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.io.Serializable;

public class TpraSwitchBean extends IotSwitchBean implements Serializable, a, Cloneable {

    /* renamed from: ip  reason: collision with root package name */
    private String f28402ip;
    private String mac;

    public TpraSwitchBean() {
    }

    public TpraSwitchBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("mac")) {
                this.mac = t10.Z("mac").G();
            }
            if (t10.d0(ModuleType.MODULE_TYPE.IP_LOOK_UP)) {
                this.f28402ip = t10.Z(ModuleType.MODULE_TYPE.IP_LOOK_UP).G();
            }
        }
    }

    public TpraSwitchBean clone() {
        return (TpraSwitchBean) super.clone();
    }

    public String getIp() {
        return this.f28402ip;
    }

    public String getMac() {
        return this.mac;
    }

    public void setIp(String str) {
        this.f28402ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
