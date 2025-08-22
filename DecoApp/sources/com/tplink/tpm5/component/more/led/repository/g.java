package com.tplink.tpm5.component.more.led.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.led.repository.bo.DeviceResultBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import io.reactivex.z;
import java.util.List;

public class g extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f63671e = "AdvancedV2Model";

    /* renamed from: f  reason: collision with root package name */
    private static final String f63672f = "mLedBean";

    /* renamed from: a  reason: collision with root package name */
    private LEDBean f63673a;

    /* renamed from: b  reason: collision with root package name */
    private LEDBean f63674b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<LEDBean>> f63675c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<DeviceResultBean>> f63676d = new f0<>();

    protected g(c cVar) {
        super(cVar);
        loadFromDatabase(f63672f, LEDBean.class).F(new LEDBean()).p1(new a(this));
    }

    private void j() {
        LEDBean lEDBean = this.f63673a;
        if (lEDBean != null) {
            this.f63674b = lEDBean.copy();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LEDBean r(LEDBean lEDBean) throws Exception {
        this.f63673a = lEDBean;
        this.f63674b = (LEDBean) a.a(lEDBean);
        return this.f63673a.copy();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(LEDBean lEDBean) throws Exception {
        this.f63673a = lEDBean;
        this.f63674b = (LEDBean) a.a(lEDBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LEDBean t(LEDBean lEDBean) throws Exception {
        j();
        w(lEDBean);
        return this.f63673a.copy();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LEDBean u(Boolean bool) throws Exception {
        z();
        return this.f63673a.copy();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LEDBean v(Throwable th2) throws Exception {
        x();
        return this.f63673a.copy();
    }

    private void w(LEDBean lEDBean) {
        if (this.f63673a == null) {
            this.f63673a = new LEDBean();
        }
        if (lEDBean.getLedIndividualControl() != null) {
            this.f63673a.setLedIndividualControl(lEDBean.getLedIndividualControl());
        }
        if (lEDBean.getEnable() != null) {
            this.f63673a.setEnable(lEDBean.getEnable());
        }
        if (lEDBean.getEnableNightMode() != null) {
            this.f63673a.setEnableNightMode(lEDBean.getEnableNightMode());
        }
        if (lEDBean.getTimeBegin() != null) {
            this.f63673a.setTimeBegin(lEDBean.getTimeBegin());
        }
        if (lEDBean.getTimeEnd() != null) {
            this.f63673a.setTimeEnd(lEDBean.getTimeEnd());
        }
        if (lEDBean.getSchedule() == null) {
            return;
        }
        if (this.f63673a.getSchedule() == null) {
            this.f63673a.setSchedule(lEDBean.getSchedule());
        } else {
            this.f63673a.updateSchedule(lEDBean.getSchedule());
        }
    }

    private void x() {
        LEDBean lEDBean = this.f63674b;
        if (lEDBean != null) {
            this.f63673a = lEDBean;
        }
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f63671e;
    }

    public io.reactivex.a k(boolean z10) {
        return y(new LEDBean(Boolean.valueOf(z10)));
    }

    public z<List<DeviceResultBean.DeviceBean>> l() {
        return postRequestForGet((short) r.E8, null, DeviceResultBean.class, this.f63676d).x0(new e()).N1();
    }

    public LiveData<k<DeviceResultBean>> m() {
        return this.f63676d;
    }

    public z<LEDBean> n() {
        return postRequestForGet(r.D, null, LEDBean.class, new f(this), (ol.g<Throwable>) null, f63672f, this.f63675c).N1();
    }

    public LEDBean o() {
        return this.f63673a;
    }

    public LiveData<k<LEDBean>> p() {
        return this.f63675c;
    }

    public z<Boolean> q() {
        return this.mNetworkDataStoreDAO.i0();
    }

    public io.reactivex.a y(LEDBean lEDBean) {
        return postRequestForSet(r.E, lEDBean, Boolean.class, LEDBean.class, Boolean.TRUE, new b(this, lEDBean), new c(this), new d(this), f63672f, this.f63675c).t0();
    }

    public void z() {
        this.mNetworkDataStoreDAO.b1();
    }
}
