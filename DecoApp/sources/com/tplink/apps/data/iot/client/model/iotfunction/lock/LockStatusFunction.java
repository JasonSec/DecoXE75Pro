package com.tplink.apps.data.iot.client.model.iotfunction.lock;

import android.text.TextUtils;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotLockStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class LockStatusFunction implements Serializable, Cloneable {
    private EnumIotLockStatus lock_status;

    public LockStatusFunction() {
    }

    public LockStatusFunction(k kVar) {
        if (kVar != null && kVar.d0("lock_status")) {
            String G = kVar.Z("lock_status").G();
            if (!TextUtils.isEmpty(G)) {
                this.lock_status = EnumIotLockStatus.fromString(G);
            }
        }
    }

    public LockStatusFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("lock_status") && (optString = jSONObject.optString("lock_status")) != null) {
            this.lock_status = EnumIotLockStatus.fromString(optString);
        }
    }

    public LockStatusFunction clone() {
        try {
            return (LockStatusFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return (obj instanceof LockStatusFunction) && c.a(this.lock_status, ((LockStatusFunction) obj).getLock_status());
    }

    public EnumIotLockStatus getLock_status() {
        return this.lock_status;
    }

    public void setLock_status(EnumIotLockStatus enumIotLockStatus) {
        this.lock_status = enumIotLockStatus;
    }
}
