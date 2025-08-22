package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002J\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\u000fJ\b\u0010\u0012\u001a\u00020\u000fH\u0014R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001c¨\u0006,"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterBleConnectViewModel;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/IoTOnboardingFlowBaseViewModel;", "Landroidx/lifecycle/LiveData;", "", "v", "", "y", "x", "", "w", "", "discriminator", "Landroid/content/Context;", "context", "hasShortDiscriminator", "Lkotlin/d1;", "t", "r", "onCleared", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "e", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "ioTMatterConnectRepository", "f", "Ljava/lang/String;", "TAG", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "g", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mBleConnectIdLiveData", "h", "mNodeIpScanLiveData", "i", "mErrorAction", "Lio/reactivex/disposables/a;", "j", "Lio/reactivex/disposables/a;", "mDisposable", "k", "mCheckBleOpenLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/iot/onboarding/repository/d0;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IoTMatterBleConnectViewModel extends IoTOnboardingFlowBaseViewModel {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d0 f42128e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final String f42129f = n0.d(IoTMatterBleConnectViewModel.class).t();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent<Integer> f42130g = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final SingleLiveEvent<String> f42131h = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final SingleLiveEvent<String> f42132i = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final a f42133j = new a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f42134k = new SingleLiveEvent<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IoTMatterBleConnectViewModel(@Nullable m0 m0Var, @NotNull d0 d0Var) {
        super(m0Var);
        f0.p(d0Var, "ioTMatterConnectRepository");
        this.f42128e = d0Var;
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f42128e.g();
        if (!this.f42133j.isDisposed()) {
            this.f42133j.e();
        }
    }

    public final void r() {
        this.f42133j.b(z.timer(2, TimeUnit.SECONDS).doOnNext(new a(new IoTMatterBleConnectViewModel$delayCheckBleOpen$1(this))).subscribe());
    }

    public final void t(long j10, @NotNull Context context, boolean z10) {
        f0.p(context, "context");
        this.f42128e.e(j10, z10).doOnNext(new b(new IoTMatterBleConnectViewModel$findDeviceInfo$1(this))).subscribeOn(b.d()).subscribe();
    }

    @NotNull
    public final LiveData<Integer> v() {
        return this.f42130g;
    }

    @NotNull
    public final LiveData<Boolean> w() {
        return this.f42134k;
    }

    @NotNull
    public final LiveData<String> x() {
        return this.f42132i;
    }

    @NotNull
    public final LiveData<String> y() {
        return this.f42131h;
    }
}
