package com.tplink.tpm5.component.network.qos.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.qos.dpi.model.a;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.o;
import com.tplink.tpm5.component.network.dpiqos.di.DpiQosModule;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class y extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final String f74731l = "SpeedTestDebug";

    /* renamed from: m  reason: collision with root package name */
    private static final Comparator<SpeedTestServerBean> f74732m = new r();

    /* renamed from: e  reason: collision with root package name */
    private final e f74733e;

    /* renamed from: f  reason: collision with root package name */
    private final o f74734f;

    /* renamed from: g  reason: collision with root package name */
    private final s1 f74735g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f74736h = new d0();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f74737i;

    /* renamed from: j  reason: collision with root package name */
    private b f74738j;

    /* renamed from: k  reason: collision with root package name */
    private b f74739k;

    public y(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        f0<Boolean> f0Var = new f0<>();
        this.f74737i = f0Var;
        this.f74733e = (e) t.a(this.f60585c, e.class);
        this.f74734f = (o) t.a(this.f60585c, o.class);
        this.f74735g = (s1) t.a(this.f60585c, s1.class);
        if (y()) {
            f0Var.n(Boolean.TRUE);
            return;
        }
        f0Var.n(Boolean.FALSE);
        this.f74739k = m().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F(Long l10) throws Exception {
        if (y()) {
            this.f74737i.n(Boolean.TRUE);
            return z.error((Throwable) new Exception());
        }
        f0<Boolean> f0Var = this.f74737i;
        Boolean bool = Boolean.FALSE;
        f0Var.n(bool);
        this.f74735g.W0(getApplication()).J0();
        return z.just(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I(a aVar) throws Exception {
        return this.f74733e.i();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(BandWidthBean bandWidthBean) throws Exception {
        this.f74736h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f74736h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(BandWidthBean bandWidthBean) throws Exception {
        this.f74736h.n(Boolean.TRUE);
        p.t().s3(this.f60585c, bandWidthBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        this.f74736h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int N(SpeedTestServerBean speedTestServerBean, SpeedTestServerBean speedTestServerBean2) {
        if (speedTestServerBean != null && speedTestServerBean2 != null) {
            Integer delayTime = speedTestServerBean.getDelayTime();
            Integer delayTime2 = speedTestServerBean2.getDelayTime();
            if (delayTime != null && delayTime2 != null) {
                return delayTime.compareTo(delayTime2);
            }
            if (delayTime == null && delayTime2 == null) {
                return 0;
            }
            return delayTime == null ? 1 : -1;
        } else if (speedTestServerBean == null && speedTestServerBean2 == null) {
            return 0;
        } else {
            return speedTestServerBean == null ? 1 : -1;
        }
    }

    private z<Boolean> m() {
        return z.timer(3, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new p(this)).repeatWhen(new q());
    }

    private boolean y() {
        return this.f74734f.isTMPAvailable() && ((c) this.f74734f.getNetworkContext()).q6();
    }

    public boolean A() {
        return this.f60585c.X7();
    }

    public boolean B(SpeedTestBean speedTestBean) {
        return speedTestBean != null && EnumTMPSpeedTestStatus.IDLE == speedTestBean.getStatus() && speedTestBean.isEverTested() && speedTestBean.getLastSpeedTestTime() > 0 && speedTestBean.getDownloadSpeed() >= 1000 && speedTestBean.getUploadSpeed() >= 1000;
    }

    public boolean C(SpeedTestBean speedTestBean) {
        return speedTestBean != null && speedTestBean.getLastSpeedTestTime() > 0 && speedTestBean.getDownloadSpeed() > 0 && speedTestBean.getUploadSpeed() > 0;
    }

    public boolean D() {
        return this.f60585c.W7();
    }

    public boolean E() {
        return this.f60585c.X7();
    }

    public void O(Context context, int i10, int i11) {
        DpiQosModule.f74027a.a(context, this.f60585c).b(new d(true, Integer.valueOf(i10), Integer.valueOf(i11))).flatMap(new t(this)).doOnNext(new u(this)).doOnError(new v(this)).subscribe();
    }

    public void P(BandWidthBean bandWidthBean) {
        this.f74733e.r(bandWidthBean).L0(new w(this, bandWidthBean), new x(this));
    }

    public LiveData<Boolean> l() {
        return this.f74733e.l();
    }

    public LiveData<Boolean> n() {
        return this.f74737i;
    }

    public BandWidthBean o() {
        return this.f74733e.j();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f74739k;
        if (bVar != null && !bVar.isDisposed()) {
            this.f74739k.dispose();
            this.f74739k = null;
        }
        b bVar2 = this.f74738j;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f74738j.dispose();
            this.f74738j = null;
        }
    }

    public LiveData<k<BandWidthBean>> p() {
        return this.f74733e.m();
    }

    public LiveData<Boolean> q() {
        return this.f74736h;
    }

    public String r(SpeedTestBean speedTestBean) {
        if (speedTestBean == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f", new Object[]{Float.valueOf(((float) speedTestBean.getDownloadSpeed()) / 1000.0f)});
    }

    public List<SpeedTestBean> s() {
        return this.f74734f.y();
    }

    public String t(SpeedTestBean speedTestBean) {
        if (speedTestBean == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f", new Object[]{Float.valueOf(((float) speedTestBean.getUploadSpeed()) / 1000.0f)});
    }

    public boolean u() {
        return this.f60585c.s2();
    }

    public boolean v() {
        return this.f60585c.g3();
    }

    public boolean w() {
        if (this.f60585c.W3()) {
            return ((u0) t.a(this.f60585c, u0.class)).B1();
        }
        return false;
    }

    public boolean x() {
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(this.f60585c.r());
        if (fromModelOrDefault == null || !fromModelOrDefault.isQosBandwidthLimited()) {
            return false;
        }
        RegionCode region = RegionCode.getRegion(getApplication());
        return RegionCode.PL.getRegionCode().equals(region == null ? Locale.getDefault().getCountry() : region.getRegionCode());
    }

    public boolean z(int i10, int i11) {
        return (o() != null && i10 == o().getUpstreamBandwidth() && i11 == o().getDownstreamBandwidth()) ? false : true;
    }
}
