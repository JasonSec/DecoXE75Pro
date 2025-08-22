package com.tplink.tpm5.component.more.workingmode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import org.jetbrains.annotations.NotNull;

public class z extends h {

    /* renamed from: e  reason: collision with root package name */
    protected j f72104e = ((j) t.a(this.f60585c, m()));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72105f = new SingleLiveEvent<>();

    public z(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean q(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OfflineDetectionBean r(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (OfflineDetectionBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(OfflineDetectionBean offlineDetectionBean) throws Exception {
        this.f72105f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Throwable th2) throws Exception {
        this.f72105f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(OfflineDetectionBean offlineDetectionBean) throws Exception {
        this.f72105f.n(Boolean.TRUE);
        x(offlineDetectionBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(OfflineDetectionBean offlineDetectionBean, Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f72105f.n(Boolean.FALSE);
            x(offlineDetectionBean, false);
        }
    }

    private void x(OfflineDetectionBean offlineDetectionBean, boolean z10) {
        if (offlineDetectionBean.getDetectMode() != null) {
            p.t().g3(offlineDetectionBean.getDetectMode(), z10);
        }
        if (offlineDetectionBean.getPing() != null) {
            p.t().f3(z10);
        }
    }

    public LiveData<Boolean> i() {
        return r0.b(this.f60585c.w(), new v(this));
    }

    public LiveData<OfflineDetectionBean> j() {
        return r0.b(this.f72104e.p(), new y());
    }

    public LiveData<Boolean> k() {
        return this.f72105f;
    }

    public void l() {
        this.f72104e.q().subscribe(new t(this), new u(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends j> m() {
        return j.class;
    }

    public boolean n() {
        return this.f60585c.o0();
    }

    public boolean o() {
        return this.f60585c.z6();
    }

    public boolean p() {
        return this.f60585c.P();
    }

    public void w(OfflineDetectionBean offlineDetectionBean) {
        this.f72104e.N(offlineDetectionBean).L0(new w(this, offlineDetectionBean), new x(this, offlineDetectionBean));
    }
}
