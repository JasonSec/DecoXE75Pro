package com.tplink.tpm5.component.more.antenas.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.antenas.repository.bo.AntennaSwitchBean;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.Callable;
import ol.g;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {
    private AntennaSwitchBean cacheAntennasSwitchState;
    private final f0<k<AntennaSwitchBean>> mAntennasSwitchEvent = new f0<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntennaSwitchBean lambda$getAntennaSwitchResult$0(AntennaSwitchBean antennaSwitchBean) throws Exception {
        this.cacheAntennasSwitchState = antennaSwitchBean;
        return antennaSwitchBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntennaSwitchBean lambda$setAntennaSwitchInfo$1(AntennaSwitchBean antennaSwitchBean) throws Exception {
        this.cacheAntennasSwitchState.setEnable(antennaSwitchBean.isEnable());
        this.cacheAntennasSwitchState.setRebootDevices(antennaSwitchBean.getRebootDevices());
        return this.cacheAntennasSwitchState;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntennaSwitchBean lambda$setAntennaSwitchInfo$2(AntennaSwitchBean antennaSwitchBean, Throwable th2) throws Exception {
        this.cacheAntennasSwitchState.setEnable(!antennaSwitchBean.isEnable());
        this.cacheAntennasSwitchState.setRebootDevices((List<String>) null);
        return this.cacheAntennasSwitchState;
    }

    public z<AntennaSwitchBean> getAntennaSwitchResult() {
        return postRequestForGet(getOpExtAntennaSettingsGet(), null, AntennaSwitchBean.class, new c(this), (g<Throwable>) null, (String) null, this.mAntennasSwitchEvent).N1();
    }

    public LiveData<k<AntennaSwitchBean>> getAntennasSwitchEvent() {
        return this.mAntennasSwitchEvent;
    }

    /* access modifiers changed from: protected */
    public short getOpExtAntennaSettingsGet() {
        return r.f56395p4;
    }

    /* access modifiers changed from: protected */
    public short getOpExtAntennaSettingsSet() {
        return r.f56406q4;
    }

    public boolean isExternalAntennasFirstIn() {
        return this.mAppDataStoreDAO.c0();
    }

    public z<AntennaSwitchBean> setAntennaSwitchInfo(AntennaSwitchBean antennaSwitchBean) {
        return postRequestForSet(getOpExtAntennaSettingsSet(), antennaSwitchBean, AntennaSwitchBean.class, AntennaSwitchBean.class, antennaSwitchBean, (Callable) null, new a(this), new b(this, antennaSwitchBean), (String) null, this.mAntennasSwitchEvent).N1();
    }

    public void setExternalAntennasFirstIn(boolean z10) {
        this.mAppDataStoreDAO.Y0(z10);
    }
}
