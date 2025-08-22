package com.tplink.apps.network.tapo.bean.common.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.network.tapo.bean.common.EnumIoTComponent;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentBean;
import java.io.Serializable;

public class ComponentBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private EnumIoTComponent f44755id;
    @SerializedName("ver_code")
    private int version;

    public ComponentBean(QuickSetupComponentBean quickSetupComponentBean) {
        this.f44755id = EnumIoTComponent.fromComponentName(quickSetupComponentBean.getId());
        this.version = quickSetupComponentBean.getVerCode();
    }

    public EnumIoTComponent getId() {
        return this.f44755id;
    }

    public int getVersion() {
        return this.version;
    }

    public void setId(EnumIoTComponent enumIoTComponent) {
        this.f44755id = enumIoTComponent;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
