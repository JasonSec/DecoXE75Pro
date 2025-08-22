package com.tplink.tpm5.component.more.firmware.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.cloud.core.repository.b;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AutoUpdateInfoAnalysisBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import io.reactivex.z;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class i extends h {

    /* renamed from: k  reason: collision with root package name */
    private static final int f63016k = 180;

    /* renamed from: l  reason: collision with root package name */
    private static final int f63017l = 300;

    /* renamed from: e  reason: collision with root package name */
    private final m f63018e;

    /* renamed from: f  reason: collision with root package name */
    private final TCMessagePushRepository f63019f;

    /* renamed from: g  reason: collision with root package name */
    private final j f63020g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f63021h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<WorkingModeResult> f63022i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f63023j = new f0<>();

    public i(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        b c10 = com.tplink.apps.network.cloud.c.c(this.f60585c.g());
        this.f63018e = (m) t.a(this.f60585c, m.class);
        this.f63019f = (TCMessagePushRepository) c10.a(TCMessagePushRepository.class);
        this.f63020g = (j) c10.a(NbuNotificationIntegratedRepository.class);
    }

    private void C(boolean z10) {
        this.f63019f.E3(((TCDeviceRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, TCDeviceRepository.class)).G1(true), this.f60585c.u().i(), this.f63020g.N(this.f60585c.B()), EnumMsgSubscribeType.AUTO_UPGRADE, z10);
    }

    /* access modifiers changed from: private */
    public void D(AutoUpdateBean autoUpdateBean) {
        sk.c.k().v(a.b.G0, "ActionEnter", new AutoUpdateInfoAnalysisBean(this.f60392b.d().getCountryCode(), this.f60585c.r(), this.f60585c.l(), autoUpdateBean).toString());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean r(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (AutoUpdateBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(io.reactivex.disposables.b bVar) throws Exception {
        this.f63021h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(AutoUpdateBean autoUpdateBean) throws Exception {
        this.f63021h.n(Boolean.TRUE);
        C(autoUpdateBean.getEnableAutoUpdate().booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f63021h.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(io.reactivex.disposables.b bVar) throws Exception {
        this.f63022i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        f0<WorkingModeResult> f0Var;
        WorkingModeResult workingModeResult;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            f0Var = this.f63022i;
            workingModeResult = new WorkingModeResult(-1);
        } else {
            f0Var = this.f63022i;
            workingModeResult = new WorkingModeResult(0);
        }
        f0Var.n(workingModeResult);
    }

    public void A(boolean z10) {
        this.f63023j.n(Boolean.valueOf(z10));
    }

    public void B(EnumOperationMode enumOperationMode) {
        z<WorkingModeResult> doOnSubscribe = ((com.tplink.tpm5.component.more.workingmode.repository.j) t.a(this.f60585c, com.tplink.tpm5.component.more.workingmode.repository.j.class)).P(enumOperationMode).doOnSubscribe(new b(this));
        f0<WorkingModeResult> f0Var = this.f63022i;
        Objects.requireNonNull(f0Var);
        doOnSubscribe.subscribe(new c(f0Var), new d(this));
    }

    public void j() {
        this.f63018e.s().subscribe(new a(this));
    }

    public LiveData<Boolean> k() {
        return this.f63021h;
    }

    public LiveData<AutoUpdateBean> l() {
        return r0.b(this.f63018e.t(), new h());
    }

    public LiveData<Boolean> m() {
        return this.f63023j;
    }

    public LiveData<WorkingModeResult> n() {
        return this.f63022i;
    }

    public boolean o() {
        k f10 = this.f63018e.t().f();
        return this.f60585c.v8() && f10 != null && f10.c() != null && Boolean.FALSE.equals(((AutoUpdateBean) f10.c()).getEnableAutoUpdate());
    }

    public boolean p() {
        return this.f60585c.u7() && this.f60585c.O3() && this.f60585c.m0();
    }

    public boolean q(boolean z10, int i10, int i11) {
        if (!(this.f63018e.t().f() == null || this.f63018e.t().f().c() == null)) {
            AutoUpdateBean autoUpdateBean = (AutoUpdateBean) this.f63018e.t().f().c();
            return autoUpdateBean.getEnableAutoUpdate() == null || z10 != autoUpdateBean.getEnableAutoUpdate().booleanValue() || autoUpdateBean.getTimeBegin() == null || autoUpdateBean.getTimeBegin().intValue() != i10 || autoUpdateBean.getTimeEnd() == null || autoUpdateBean.getTimeEnd().intValue() != i11;
        }
    }

    public void x(AutoUpdateBean autoUpdateBean) {
        this.f63018e.b0(autoUpdateBean).R(new e(this)).L0(new f(this, autoUpdateBean), new g(this));
    }

    public void y() {
        int i10;
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
        autoUpdateBean.setEnableAutoUpdate(Boolean.TRUE);
        k f10 = this.f63018e.t().f();
        if (f10 == null || f10.c() == null || ((AutoUpdateBean) f10.c()).getTimeBegin() == null || ((AutoUpdateBean) f10.c()).getTimeEnd() == null) {
            autoUpdateBean.setTimeBegin(180);
            i10 = 300;
        } else {
            autoUpdateBean.setTimeBegin(((AutoUpdateBean) f10.c()).getTimeBegin());
            i10 = ((AutoUpdateBean) f10.c()).getTimeEnd();
        }
        autoUpdateBean.setTimeEnd(i10);
        x(autoUpdateBean);
    }

    public void z() {
        ((com.tplink.tpm5.component.more.workingmode.repository.j) t.a(this.f60585c, com.tplink.tpm5.component.more.workingmode.repository.j.class)).O().J0();
    }
}
