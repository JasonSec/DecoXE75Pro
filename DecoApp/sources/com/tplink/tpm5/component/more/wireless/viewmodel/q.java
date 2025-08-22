package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchGetResult;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchSettingResult;
import com.tplink.tpm5.component.more.wireless.repository.e;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class q extends h {

    /* renamed from: l  reason: collision with root package name */
    public static final String f71853l = "channel_width_band_data";

    /* renamed from: m  reason: collision with root package name */
    public static final String f71854m = "support_channel_data";

    /* renamed from: n  reason: collision with root package name */
    public static final String f71855n = "afc_channel_data";

    /* renamed from: o  reason: collision with root package name */
    private static final int f71856o = 8000;

    /* renamed from: p  reason: collision with root package name */
    private static final int f71857p = 180000;

    /* renamed from: e  reason: collision with root package name */
    private final f0<Integer> f71858e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f71859f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f71860g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final e f71861h = ((e) t.a(this.f60585c, e.class));

    /* renamed from: i  reason: collision with root package name */
    private final MeshWirelessRepository f71862i = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: j  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.afc.repository.h f71863j = ((com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class));

    /* renamed from: k  reason: collision with root package name */
    private b f71864k = null;

    public q(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(b bVar) throws Exception {
        this.f71860g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(BandwidthSwitchSettingResult bandwidthSwitchSettingResult) throws Exception {
        this.f71860g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f71860g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WirelessBandwidthSwitchBean R(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (WirelessBandwidthSwitchBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        this.f71859f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(int i10, BandwidthSwitchSettingResult bandwidthSwitchSettingResult) throws Exception {
        this.f71859f.n(Integer.valueOf(bandwidthSwitchSettingResult.getCountdown()));
        p.t().T1(i10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(int i10, Throwable th2) throws Exception {
        this.f71859f.n(-1);
        p.t().T1(i10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(b bVar) throws Exception {
        this.f71859f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(BandwidthSwitchSettingResult bandwidthSwitchSettingResult) throws Exception {
        this.f71859f.n(Integer.valueOf(bandwidthSwitchSettingResult.getCountdown()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        this.f71859f.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Y(Long l10) throws Exception {
        return this.f71861h.j();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 Z(long j10, Throwable th2) throws Exception {
        return (System.currentTimeMillis() - j10 > 180000 || a.f(th2)) ? z.error(th2) : z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 b0(z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(BandwidthSwitchGetResult bandwidthSwitchGetResult) throws Exception {
        b bVar;
        if ("success".equals(bandwidthSwitchGetResult.getStatus())) {
            this.f71858e.n(0);
            bVar = this.f71864k;
            if (bVar == null) {
                return;
            }
        } else if ("fail".equals(bandwidthSwitchGetResult.getStatus())) {
            this.f71858e.n(1);
            bVar = this.f71864k;
            if (bVar == null) {
                return;
            }
        } else {
            return;
        }
        bVar.dispose();
        this.f71864k = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (a.f(th2)) {
            f0Var = this.f71858e;
            i10 = 0;
        } else {
            f0Var = this.f71858e;
            i10 = 1;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    private WirelessBandwidthSwitchBean s(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, int i10) {
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean2 = new WirelessBandwidthSwitchBean();
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean3 = (WirelessBandwidthSwitchBean) com.tplink.libtputility.serialize.a.a(wirelessBandwidthSwitchBean);
        if (Boolean.TRUE.equals(wirelessBandwidthSwitchBean3.getAutoChannel())) {
            wirelessBandwidthSwitchBean3.setChannel((Integer) null);
        }
        if (i10 == 1) {
            wirelessBandwidthSwitchBean2.setChannelWidth2G4(wirelessBandwidthSwitchBean3);
        } else if (i10 == 2) {
            wirelessBandwidthSwitchBean2.setChannelWidth5G(wirelessBandwidthSwitchBean3);
        } else if (i10 == 3) {
            wirelessBandwidthSwitchBean2.setChannelWidth5G2(wirelessBandwidthSwitchBean3);
        } else if (i10 == 4) {
            wirelessBandwidthSwitchBean2.setChannelWidth6G(wirelessBandwidthSwitchBean3);
        } else if (i10 == 5) {
            wirelessBandwidthSwitchBean2.setChannelWidth6G2(wirelessBandwidthSwitchBean3);
        }
        return wirelessBandwidthSwitchBean2;
    }

    public n<Integer, Integer> A() {
        return this.f71861h.m();
    }

    public List<WirelessBandwidthSwitchBean.SupportChannelWidthBean> B(int i10) {
        WirelessBandwidthSwitchBean channelWidth6G2;
        if (C() == null) {
            return Collections.emptyList();
        }
        if (i10 == 1 && C().getChannelWidth2G4() != null) {
            channelWidth6G2 = C().getChannelWidth2G4();
        } else if (i10 == 2 && C().getChannelWidth5G() != null) {
            channelWidth6G2 = C().getChannelWidth5G();
        } else if (i10 == 3 && C().getChannelWidth5G2() != null) {
            channelWidth6G2 = C().getChannelWidth5G2();
        } else if (i10 == 4 && C().getChannelWidth6G() != null) {
            channelWidth6G2 = C().getChannelWidth6G();
        } else if (i10 != 5 || C().getChannelWidth6G2() == null) {
            return Collections.emptyList();
        } else {
            channelWidth6G2 = C().getChannelWidth6G2();
        }
        return channelWidth6G2.getSupportBandwidth();
    }

    public WirelessBandwidthSwitchBean C() {
        return this.f71861h.o();
    }

    public LiveData<WirelessBandwidthSwitchBean> D() {
        return r0.b(this.f71861h.p(), new b());
    }

    public boolean E() {
        return this.f60585c.U0() && this.f71863j.r();
    }

    public boolean F() {
        return this.f71861h.q();
    }

    public boolean G() {
        return this.f60585c.C1();
    }

    public boolean H() {
        return this.f60585c.D1(2);
    }

    public boolean I() {
        if (!this.f60585c.k9() || !this.f71863j.r()) {
            return false;
        }
        LiveData<AfcSettingBean> m10 = this.f71863j.m();
        return m10.f() != null && m10.f().isWireless6gSyncAfc("gw");
    }

    public boolean J(int i10) {
        WirelessBandwidthSwitchBean o10 = this.f71861h.o();
        if (o10 != null) {
            return !Objects.equals(o10.getBandwidth(), Integer.valueOf(i10));
        }
        return false;
    }

    public boolean K() {
        return this.f60585c.U8();
    }

    public boolean L() {
        return this.f60585c.W8();
    }

    public boolean M() {
        return this.f60585c.m9();
    }

    public boolean N() {
        return this.f60585c.p9();
    }

    public void e0() {
        this.f71861h.C(false);
    }

    public void f0(int i10) {
        this.f71861h.x(i10).doOnSubscribe(new a(this)).subscribe(new h(this, i10), new i(this, i10));
    }

    public void g0(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, int i10) {
        this.f71861h.y(s(wirelessBandwidthSwitchBean, i10)).doOnSubscribe(new k(this)).subscribe(new l(this), new m(this));
    }

    public boolean h0(Integer num, Integer num2) {
        if (num.intValue() == 80) {
            return false;
        }
        return this.f71861h.B(num, num2);
    }

    public boolean i0() {
        if (this.f60585c.v0() <= 1) {
            return false;
        }
        boolean z10 = false;
        boolean z11 = true;
        for (GenericDevice next : this.f60585c.i()) {
            if (ld.b.q0(next)) {
                if (ld.b.T(next) != null) {
                    z10 = true;
                }
                if (!next.isMasterDevice() && !ld.b.c(next).contains(EnumConnectionType.WIRED)) {
                    z11 = false;
                }
            }
        }
        return z10 && !z11;
    }

    public void j0() {
        b bVar = this.f71864k;
        if (bVar != null) {
            bVar.dispose();
            this.f71864k = null;
        }
        this.f71864k = z.timer(8000, TimeUnit.MILLISECONDS).flatMap(new c(this)).retryWhen(new d(System.currentTimeMillis())).repeatWhen(new e()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f(this), new g(this));
    }

    public void t() {
        this.f71861h.w(false).doOnSubscribe(new n(this)).subscribe(new o(this), new p(this));
    }

    public LiveData<Boolean> u() {
        return this.f71860g;
    }

    public LiveData<Integer> v() {
        return this.f71858e;
    }

    public void w() {
        this.f71861h.i().subscribe();
    }

    public LiveData<Integer> x() {
        return this.f71859f;
    }

    public Boolean y() {
        WirelessInfoBean wirelessInfoBean;
        if (this.f71862i.p0().f() == null || (wirelessInfoBean = (WirelessInfoBean) this.f71862i.p0().f().c()) == null || wirelessInfoBean.getWirelessHost5G2() == null) {
            return null;
        }
        return Boolean.valueOf(wirelessInfoBean.getWirelessHost5G2().isEnable());
    }

    public Boolean z() {
        WirelessInfoBean wirelessInfoBean;
        if (this.f71862i.p0().f() == null || (wirelessInfoBean = (WirelessInfoBean) this.f71862i.p0().f().c()) == null || wirelessInfoBean.getWirelessHost6G2() == null) {
            return null;
        }
        return Boolean.valueOf(wirelessInfoBean.getWirelessHost6G2().isEnable());
    }
}
