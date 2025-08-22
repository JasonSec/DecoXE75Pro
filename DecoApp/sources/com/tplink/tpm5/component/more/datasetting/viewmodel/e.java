package com.tplink.tpm5.component.more.datasetting.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import org.jetbrains.annotations.NotNull;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f62392e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final TCMessagePushRepository f62393f;

    /* renamed from: g  reason: collision with root package name */
    private final j f62394g;

    /* renamed from: h  reason: collision with root package name */
    protected b f62395h;

    public e(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        com.tplink.cloud.core.repository.b c10 = com.tplink.apps.network.cloud.c.c(this.f60585c.g());
        this.f62393f = (TCMessagePushRepository) c10.a(TCMessagePushRepository.class);
        this.f62394g = (j) c10.a(NbuNotificationIntegratedRepository.class);
        this.f62395h = (b) t.a(this.f60585c, j());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean q(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(io.reactivex.disposables.b bVar) throws Exception {
        this.f62392e.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(DataSettingBean dataSettingBean, long j10) throws Exception {
        p t10 = p.t();
        long currentTimeMillis = System.currentTimeMillis() - j10;
        boolean z10 = true;
        t10.t2(dataSettingBean, currentTimeMillis, true);
        this.f62392e.n(Boolean.TRUE);
        if (dataSettingBean != null && dataSettingBean.getEnable() != null && dataSettingBean.getAlert() != null && dataSettingBean.getAlert().getNotification() != null) {
            if (!dataSettingBean.getEnable().booleanValue() || !dataSettingBean.getAlert().getNotification().booleanValue()) {
                z10 = false;
            }
            v(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(DataSettingBean dataSettingBean, long j10, Throwable th2) throws Exception {
        this.f62392e.n(Boolean.FALSE);
        p.t().t2(dataSettingBean, System.currentTimeMillis() - j10, false);
    }

    private void v(boolean z10) {
        this.f62393f.E3(((TCDeviceRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, TCDeviceRepository.class)).G1(false), this.f60585c.u().i(), this.f62394g.N(this.f60585c.B()), EnumMsgSubscribeType.USAGE_ALERT, z10);
    }

    public void g() {
        this.f62395h.f().subscribe();
    }

    public LiveData<Boolean> h() {
        return this.f62392e;
    }

    public LiveData<k<DataSettingBean>> i() {
        return this.f62395h.g();
    }

    /* access modifiers changed from: protected */
    public Class<? extends b> j() {
        return b.class;
    }

    public LiveData<Boolean> k() {
        return r0.b(this.f60585c.w(), new d(this));
    }

    public boolean l() {
        return this.f60585c.R1();
    }

    public boolean m() {
        return this.f60585c.o0();
    }

    public boolean n() {
        return !this.f60585c.G();
    }

    public boolean o() {
        return this.f60585c.P();
    }

    public boolean p() {
        return this.f60585c.Q7();
    }

    public void u(DataSettingBean dataSettingBean) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f62395h.k(dataSettingBean).R(new a(this)).L0(new b(this, dataSettingBean, currentTimeMillis), new c(this, dataSettingBean, currentTimeMillis));
    }
}
