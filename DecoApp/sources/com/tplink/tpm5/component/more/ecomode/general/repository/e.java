package com.tplink.tpm5.component.more.ecomode.general.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.PowerModeBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f62740d = "EcoMode";

    /* renamed from: e  reason: collision with root package name */
    private static final String f62741e = "mEcoModeBean";

    /* renamed from: a  reason: collision with root package name */
    private EcoModeBean f62742a;

    /* renamed from: b  reason: collision with root package name */
    private EcoModeBean f62743b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<EcoModeBean>> f62744c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EcoModeBean k(EcoModeBean ecoModeBean) throws Exception {
        this.f62742a = ecoModeBean;
        this.f62743b = (EcoModeBean) a.a(ecoModeBean);
        return this.f62742a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EcoModeBean m(Boolean bool) throws Exception {
        EcoModeBean ecoModeBean = (EcoModeBean) a.a(this.f62742a);
        this.f62743b = ecoModeBean;
        return ecoModeBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EcoModeBean n(Throwable th2) throws Exception {
        EcoModeBean ecoModeBean = (EcoModeBean) a.a(this.f62743b);
        this.f62742a = ecoModeBean;
        return ecoModeBean;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public EcoModeBean l(@NonNull EcoModeBean ecoModeBean) {
        if (this.f62742a == null) {
            this.f62742a = new EcoModeBean();
        }
        this.f62742a.setEcoMode(true);
        this.f62742a.setEnable(ecoModeBean.isEnable());
        if (ecoModeBean.getPowerModeBean() != null) {
            if (this.f62742a.getPowerModeBean() == null) {
                this.f62742a.setPowerModeBean(new PowerModeBean());
            }
            PowerModeBean powerModeBean = ecoModeBean.getPowerModeBean();
            if (powerModeBean.getType() != null) {
                this.f62742a.getPowerModeBean().setType(powerModeBean.getType());
            }
            if (powerModeBean.getScheduleMode() != null) {
                this.f62742a.getPowerModeBean().setScheduleMode(powerModeBean.getScheduleMode());
            }
            if (powerModeBean.getTimeBegin() != null) {
                this.f62742a.getPowerModeBean().setTimeBegin(powerModeBean.getTimeBegin());
            }
            if (powerModeBean.getTimeEnd() != null) {
                this.f62742a.getPowerModeBean().setTimeEnd(powerModeBean.getTimeEnd());
            }
        }
        return this.f62742a;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62740d;
    }

    public z<EcoModeBean> i() {
        return postRequestForGet(r.f56283f7, null, EcoModeBean.class, new d(this), (g<Throwable>) null, f62741e, this.f62744c).N1();
    }

    public LiveData<k<EcoModeBean>> j() {
        return this.f62744c;
    }

    public io.reactivex.a o(EcoModeBean ecoModeBean) {
        return postRequestForSet(r.f56295g7, ecoModeBean, Boolean.class, EcoModeBean.class, Boolean.TRUE, new a(this, ecoModeBean), new b(this), new c(this), f62741e, this.f62744c).t0();
    }
}
