package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.lock.LockStatusFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

public class LockDetail implements a, Serializable, Cloneable {
    private LockStatusFunction lockStatusFunction;

    public LockDetail() {
    }

    public LockDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("lock_status")) {
                this.lockStatusFunction = new LockStatusFunction(t10);
            }
        }
    }

    public LockDetail(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("lock_status")) {
            this.lockStatusFunction = new LockStatusFunction(jSONObject);
        }
    }

    public LockDetail clone() {
        LockDetail lockDetail;
        CloneNotSupportedException e10;
        try {
            lockDetail = (LockDetail) super.clone();
            try {
                LockStatusFunction lockStatusFunction2 = this.lockStatusFunction;
                if (lockStatusFunction2 != null) {
                    lockDetail.setLockStatusFunction(lockStatusFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return lockDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            lockDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return lockDetail;
        }
        return lockDetail;
    }

    public LockStatusFunction getLockStatusFunction() {
        return this.lockStatusFunction;
    }

    public void setLockStatusFunction(LockStatusFunction lockStatusFunction2) {
        this.lockStatusFunction = lockStatusFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LockStatusFunction lockStatusFunction2 = this.lockStatusFunction;
        if (!(lockStatusFunction2 == null || lockStatusFunction2.getLock_status() == null)) {
            arrayList.add("lock_status");
            arrayList2.add(this.lockStatusFunction.getLock_status().toString());
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
