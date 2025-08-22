package com.tplink.tpm5.component.more.optimization.avira.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanType;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityDetailBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityState;
import io.reactivex.disposables.a;
import io.reactivex.g;
import oj.s;
import org.jetbrains.annotations.NotNull;

public class h extends f {

    /* renamed from: s  reason: collision with root package name */
    private final s f64036s = ((s) t.a(this.f60585c, s.class));

    /* renamed from: t  reason: collision with root package name */
    private final a f64037t = new a();

    /* renamed from: u  reason: collision with root package name */
    private final f0<Boolean> f64038u = new f0<>();

    public h(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g U(Throwable th2) throws Exception {
        p.t().d3();
        return A();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f64038u.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(long j10) throws Exception {
        d0(true, j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(long j10, Throwable th2) throws Exception {
        d0(false, j10);
    }

    /* access modifiers changed from: private */
    public void c0() {
        this.f64037t.e();
        this.f64037t.b(this.f64036s.a0(AviraScanType.NETWORK_QUALITY, 2000).subscribe());
    }

    private void d0(boolean z10, long j10) {
        p.t().e3(z10, j10, (Q().f() == null || Q().f().getNetworkQualityInfo() == null) ? null : Boolean.valueOf(T(Q().f().getNetworkQualityInfo())));
    }

    public void P() {
        this.f64037t.e();
    }

    public LiveData<AviraScanResult> Q() {
        return this.f64036s.z();
    }

    public void R() {
        P();
        b0();
    }

    public LiveData<Boolean> S() {
        return this.f64038u;
    }

    public boolean T(@NotNull NetworkQualityBean networkQualityBean) {
        String str;
        String scanState = networkQualityBean.getScanState();
        NetworkQualityDetailBean channelQuality = networkQualityBean.getChannelQuality();
        if (channelQuality != null) {
            str = channelQuality.getQualityState();
        } else {
            str = "abort";
            if (!str.equals(scanState)) {
                str = "waiting";
                if (!str.equals(scanState)) {
                    str = "scanning".equals(scanState) ? "checking" : NetworkQualityState.OPTIMAL;
                }
            }
        }
        return NetworkQualityState.OPTIMIZABLE.equals(str);
    }

    public void a0() {
        this.f64037t.e();
        this.f64037t.b(this.f64036s.e0().u0(new d(this)).o(this.f64036s.A(AviraScanType.NETWORK_QUALITY)).doFinally(new e(this)).subscribe());
    }

    public void b0() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f64036s.f0().M(new a(this)).L0(new b(this, currentTimeMillis), new c(this, currentTimeMillis));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f64037t.dispose();
        super.onCleared();
    }

    public boolean s() {
        return this.f60585c.u1();
    }

    public void stopScan() {
        P();
        this.f64036s.h0().L0(new f(), new g());
    }
}
