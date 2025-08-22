package cj;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.DectSettingsModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectPairResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class u extends h {

    /* renamed from: e  reason: collision with root package name */
    private final v0 f68541e = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: f  reason: collision with root package name */
    private final p f68542f = ((p) t.a(this.f60585c, p.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f68543g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f68544h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f68545i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f68546j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private b f68547k = null;

    public u(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private boolean K() {
        DectPairResult f10 = this.f68541e.X().f();
        if (f10 == null || f10.getState() == null) {
            return false;
        }
        return f10.getState().equals("idle") || f10.getRemainingTime() <= 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(int i10, DectDeviceResult dectDeviceResult) throws Exception {
        if (dectDeviceResult == null || dectDeviceResult.getDectList() == null || i10 >= dectDeviceResult.getDectList().size()) {
            o0();
            return;
        }
        this.f68544h.n(0);
        x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f68544h.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O() throws Exception {
        this.f68543g.n(0);
        x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68543g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68543g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f68543g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f68543g.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        this.f68543g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        this.f68543g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f68543g.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(b bVar) throws Exception {
        this.f68545i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W() throws Exception {
        this.f68545i.n(0);
        x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68545i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68545i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        this.f68546j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f68546j.n(Boolean.TRUE);
        x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f68546j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b0(Long l10) throws Exception {
        return this.f68541e.Y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean c0(long j10) throws Exception {
        if (K()) {
            H();
            return true;
        }
        if (System.currentTimeMillis() - j10 >= 70000) {
            o0();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68544h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68544h.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f68544h.n(1);
    }

    /* access modifiers changed from: private */
    public void k0() {
        long currentTimeMillis = System.currentTimeMillis();
        b bVar = this.f68547k;
        if (bVar == null || bVar.isDisposed()) {
            this.f68547k = z.timer(2, TimeUnit.SECONDS).flatMap(new m(this)).repeatUntil(new n(this, currentTimeMillis)).doOnError(new o(this)).subscribe();
        }
    }

    private void x() {
        this.f68542f.A().subscribe();
    }

    public int A() {
        return this.f68541e.b0();
    }

    public LiveData<Integer> B() {
        return this.f68543g;
    }

    public LiveData<Integer> C() {
        return this.f68545i;
    }

    public LiveData<k<PhoneDeviceResult>> D() {
        return this.f68541e.c0();
    }

    public void E() {
        this.f68541e.d0().subscribe();
    }

    public void F() {
        this.f68541e.g0().subscribe();
    }

    public LiveData<Boolean> G() {
        return this.f68546j;
    }

    public void H() {
        this.f68541e.V().subscribe(new s(this, this.f68541e.W()), new t(this));
    }

    public boolean I() {
        return this.f68541e.s0();
    }

    public boolean J() {
        return this.f60585c.J2();
    }

    public boolean L() {
        return this.f60585c.p8();
    }

    public void f0(TelephonyDeviceBean telephonyDeviceBean) {
        this.f68541e.X0(telephonyDeviceBean).M(new b(this)).O(new c(this)).J0();
    }

    public void g0(boolean z10) {
        DectSettingsModifyParams dectSettingsModifyParams = new DectSettingsModifyParams();
        dectSettingsModifyParams.setEnable(Boolean.valueOf(z10));
        this.f68541e.Y0(dectSettingsModifyParams).M(new g(this)).O(new h(this)).J0();
    }

    public void h0(String str) {
        DectSettingsModifyParams dectSettingsModifyParams = new DectSettingsModifyParams();
        dectSettingsModifyParams.setPin(str);
        this.f68541e.Y0(dectSettingsModifyParams).R(new i(this)).M(new j(this)).O(new k(this)).J0();
    }

    public void i0(TelephonyDeviceBean telephonyDeviceBean) {
        this.f68541e.e1(telephonyDeviceBean).R(new p(this)).M(new q(this)).O(new r(this)).J0();
    }

    public void j0(String str) {
        this.f68541e.j1(Collections.singletonList(str)).R(new d(this)).M(new e(this)).O(new f(this)).J0();
    }

    public void l0() {
        E();
        z();
        F();
    }

    public void m0(String str) {
        TelephonyDeviceBean telephonyDeviceBean = new TelephonyDeviceBean();
        telephonyDeviceBean.setDectId(str);
        this.f68541e.n1(telephonyDeviceBean).J0();
    }

    public void n0(String str) {
        TelephonyDeviceBean telephonyDeviceBean = new TelephonyDeviceBean();
        telephonyDeviceBean.setPhoneId(str);
        this.f68541e.o1(telephonyDeviceBean).J0();
    }

    public void o0() {
        this.f68541e.q1().M(new a(this)).O(new l(this)).J0();
    }

    public void p0() {
        b bVar = this.f68547k;
        if (bVar != null) {
            bVar.dispose();
            this.f68547k = null;
        }
    }

    public LiveData<Integer> w() {
        return this.f68544h;
    }

    public LiveData<k<DectDeviceResult>> y() {
        return this.f68541e.U();
    }

    public void z() {
        if (this.f60585c.J2()) {
            this.f68541e.V().subscribe();
        }
    }
}
