package com.tplink.apps.data.iot.client.model.iotfunction.notification;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;
import xd.a;

public class NotificationFunction implements Serializable, Cloneable {
    private String custom_info;

    public NotificationFunction() {
    }

    public NotificationFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("custom_info")) {
                this.custom_info = a.a(t10.Z("custom_info").G());
            }
        }
    }

    public NotificationFunction clone() {
        try {
            return (NotificationFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getCustom_info() {
        return this.custom_info;
    }

    public void setCustom_info(String str) {
        this.custom_info = str;
    }
}
