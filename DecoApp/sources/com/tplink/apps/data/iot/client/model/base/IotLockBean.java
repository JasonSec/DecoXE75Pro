package com.tplink.apps.data.iot.client.model.base;

import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.EnumIotLockStatus;
import com.tplink.apps.data.iot.client.model.iotdetail.LockDetail;
import java.io.Serializable;

public class IotLockBean extends IotClientBean implements Serializable, Cloneable {
    private LockDetail lockDetail;

    public IotLockBean() {
    }

    public IotLockBean(i iVar) {
        if (iVar != null) {
            this.lockDetail = new LockDetail(iVar);
        }
    }

    public IotLockBean clone() {
        IotLockBean iotLockBean = (IotLockBean) super.clone();
        LockDetail lockDetail2 = this.lockDetail;
        if (lockDetail2 != null) {
            iotLockBean.setDetail(lockDetail2.clone());
        }
        return iotLockBean;
    }

    public Object getDetail() {
        return this.lockDetail;
    }

    public LockDetail getLockDetail() {
        return this.lockDetail;
    }

    public EnumIotLockStatus getLock_status() {
        return this.lockDetail.getLockStatusFunction() != null ? this.lockDetail.getLockStatusFunction().getLock_status() : EnumIotLockStatus.UNLOCKED;
    }

    public boolean is_empty() {
        LockDetail lockDetail2 = this.lockDetail;
        return lockDetail2 == null || lockDetail2.getLockStatusFunction() == null || this.lockDetail.getLockStatusFunction().getLock_status() == null;
    }

    public boolean is_lock_jammed() {
        LockDetail lockDetail2 = this.lockDetail;
        return lockDetail2 == null || lockDetail2.getLockStatusFunction() == null || this.lockDetail.getLockStatusFunction().getLock_status() == null || this.lockDetail.getLockStatusFunction().getLock_status() == EnumIotLockStatus.JAMMED;
    }

    public boolean is_on() {
        LockDetail lockDetail2 = this.lockDetail;
        return (lockDetail2 == null || lockDetail2.getLockStatusFunction() == null || this.lockDetail.getLockStatusFunction().getLock_status() == null || this.lockDetail.getLockStatusFunction().getLock_status() != EnumIotLockStatus.UNLOCKED) ? false : true;
    }

    public void setDetail(Object obj) {
        this.lockDetail = (LockDetail) obj;
    }

    public void setIs_on(boolean z10) {
        if (this.lockDetail.getLockStatusFunction() != null) {
            this.lockDetail.getLockStatusFunction().setLock_status(z10 ? EnumIotLockStatus.UNLOCKED : EnumIotLockStatus.LOCKED);
        }
    }

    public void setLockDetail(LockDetail lockDetail2) {
        this.lockDetail = lockDetail2;
    }

    public void setLock_status(EnumIotLockStatus enumIotLockStatus) {
        if (this.lockDetail.getLockStatusFunction() != null) {
            this.lockDetail.getLockStatusFunction().setLock_status(enumIotLockStatus);
        }
    }
}
