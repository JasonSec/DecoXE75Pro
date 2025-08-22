package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.a;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b'\u0010(J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0007J\b\u0010\u0014\u001a\u00020\u0007H\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\r0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterDeviceAddViewModel;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/IoTOnboardingFlowBaseViewModel;", "Landroidx/lifecycle/LiveData;", "", "u", "Landroid/content/Context;", "context", "Lkotlin/d1;", "z", "t", "y", "", "w", "", "x", "v", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "onboardingData", "C", "q", "onCleared", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "e", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "ioTMatterConnectRepository", "kotlin.jvm.PlatformType", "f", "Ljava/lang/String;", "TAG", "Lio/reactivex/disposables/a;", "g", "Lio/reactivex/disposables/a;", "mDisposable", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "h", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mCommissionFlowAction", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/iot/onboarding/repository/d0;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IoTMatterDeviceAddViewModel extends IoTOnboardingFlowBaseViewModel {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d0 f42135e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final String f42136f = IoTMatterDeviceAddViewModel.class.getSimpleName();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a f42137g = new a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final SingleLiveEvent<Integer> f42138h = new SingleLiveEvent<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IoTMatterDeviceAddViewModel(@Nullable m0 m0Var, @NotNull d0 d0Var) {
        super(m0Var);
        f0.p(d0Var, "ioTMatterConnectRepository");
        this.f42135e = d0Var;
    }

    /* access modifiers changed from: private */
    public static final void A(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void C(@NotNull IoTOnboardingCriteria ioTOnboardingCriteria) {
        f0.p(ioTOnboardingCriteria, "onboardingData");
        this.f41997c = ioTOnboardingCriteria;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        y();
        this.f42137g.e();
    }

    public final void q() {
        this.f42137g.b(this.f42135e.i().doOnNext(new h(new IoTMatterDeviceAddViewModel$continueAddMatterDevice$1(this))).doOnError(new i(new IoTMatterDeviceAddViewModel$continueAddMatterDevice$2(this))).subscribe());
    }

    public final void t() {
        this.f42137g.b(this.f42135e.f().J0());
    }

    @NotNull
    public final LiveData<Integer> u() {
        return this.f42138h;
    }

    @NotNull
    public final String v() {
        String g10 = this.f42135e.a().g();
        return g10 == null ? "" : g10;
    }

    public final long w() {
        return this.f42135e.a().f();
    }

    @NotNull
    public final String x() {
        String h10 = this.f42135e.a().h();
        return h10 == null ? "" : h10;
    }

    public final void y() {
        this.f42135e.g();
    }

    public final void z(@NotNull Context context) {
        f0.p(context, "context");
        a aVar = this.f42137g;
        d0 d0Var = this.f42135e;
        int a10 = this.f41997c.getMatterOnboardingBean().a();
        String accessPointSSID = this.f41997c.getAccessPointSSID();
        String accessPointPassword = this.f41997c.getAccessPointPassword();
        IotMatterInfoBean b10 = this.f41997c.getMatterOnboardingBean().b();
        f0.m(b10);
        aVar.b(d0Var.h(new b(a10, accessPointSSID, accessPointPassword, b10, context, false)).doOnNext(new f(new IoTMatterDeviceAddViewModel$startCommission$1(this))).doOnError(new g(new IoTMatterDeviceAddViewModel$startCommission$2(this))).subscribe());
    }
}
