package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.notification.NotificationFunction;
import java.io.Serializable;
import java.util.ArrayList;
import xd.a;

public class NotificationActionDetail implements Serializable, Cloneable {
    private NotificationFunction notificationFunction;

    public NotificationActionDetail() {
    }

    public NotificationActionDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("custom_info")) {
                this.notificationFunction = new NotificationFunction(t10);
            }
        }
    }

    public NotificationActionDetail clone() {
        NotificationActionDetail notificationActionDetail;
        CloneNotSupportedException e10;
        try {
            notificationActionDetail = (NotificationActionDetail) super.clone();
            try {
                NotificationFunction notificationFunction2 = this.notificationFunction;
                if (notificationFunction2 != null) {
                    notificationActionDetail.setNotificationFunction(notificationFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return notificationActionDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            notificationActionDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return notificationActionDetail;
        }
        return notificationActionDetail;
    }

    public String getCustom_info() {
        NotificationFunction notificationFunction2 = this.notificationFunction;
        if (notificationFunction2 != null) {
            return notificationFunction2.getCustom_info();
        }
        return null;
    }

    public NotificationFunction getNotificationFunction() {
        return this.notificationFunction;
    }

    public void setNotificationFunction(NotificationFunction notificationFunction2) {
        this.notificationFunction = notificationFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.notificationFunction != null) {
            arrayList.add("custom_info");
            arrayList2.add(a.e(this.notificationFunction.getCustom_info()));
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
