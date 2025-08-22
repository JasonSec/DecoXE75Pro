package com.tplink.tpm5.component.more.voip.telephonenumber.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class p extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final int f69062l = 5;

    /* renamed from: m  reason: collision with root package name */
    private static final int f69063m = 10;

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f69064e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f69065f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f69066g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final v0 f69067h = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: i  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.voip.scaffold.repository.p f69068i = ((com.tplink.tpm5.component.more.voip.scaffold.repository.p) t.a(this.f60585c, com.tplink.tpm5.component.more.voip.scaffold.repository.p.class));

    /* renamed from: j  reason: collision with root package name */
    private b f69069j;

    /* renamed from: k  reason: collision with root package name */
    private int f69070k = 0;

    public p(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        this.f69065f.n(0);
        t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f69065f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f69065f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(PhoneNumberSettingBean phoneNumberSettingBean) throws Exception {
        this.f69066g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f69066g.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f69064e.n(0);
        t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f69064e.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(b bVar) throws Exception {
        this.f69070k++;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 L(Long l10) throws Exception {
        return this.f69067h.g0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M(Throwable th2) throws Exception {
        return (!a.f(th2) || this.f69070k < 3) ? z.just(Boolean.TRUE) : z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N(z zVar) throws Exception {
        return zVar.flatMap(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O() throws Exception {
        return this.f69070k >= 3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        this.f69064e.n(0);
        t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f69064e.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f69066g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f69066g.n(Boolean.FALSE);
        }
    }

    private void U() {
        Y();
        this.f69069j = z.timer((long) (this.f60585c.G() ? 10 : 5), TimeUnit.SECONDS).doOnSubscribe(new o(this)).flatMap(new b(this)).retryWhen(new c(this)).repeatUntil(new d(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void t() {
        this.f69068i.A().subscribe();
    }

    public LiveData<Boolean> A() {
        return this.f69066g;
    }

    public String B() {
        return ExtensionsKt.u(this.f60585c.g(), getApplication());
    }

    public boolean C() {
        return this.f60585c.p8();
    }

    public boolean D() {
        return this.f60585c.U8();
    }

    public void T(PhoneNumberBean phoneNumberBean) {
        this.f69067h.f1(phoneNumberBean).L0(new i(this), new j(this));
    }

    public void V(String str) {
        this.f69067h.m1(Collections.singletonList(str)).L0(new m(this), new n(this));
    }

    public void W(PhoneNumberSettingBean phoneNumberSettingBean) {
        this.f69067h.t1(phoneNumberSettingBean).L0(new k(this), new l(this));
    }

    public void X() {
        U();
    }

    public void Y() {
        this.f69070k = 0;
        b bVar = this.f69069j;
        if (bVar != null) {
            bVar.dispose();
            this.f69069j = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        Y();
    }

    public void r(PhoneNumberBean phoneNumberBean) {
        this.f69067h.L(phoneNumberBean).M(new a(this)).O(new g(this)).J0();
    }

    public LiveData<Integer> s() {
        return this.f69065f;
    }

    public void u() {
        this.f69067h.g0().subscribe();
    }

    public LiveData<List<PhoneNumberBean>> v() {
        return this.f69067h.e0();
    }

    public int w() {
        return this.f69067h.f0();
    }

    public LiveData<Integer> x() {
        return this.f69064e;
    }

    public void y() {
        this.f69067h.h0().subscribe(new e(this), new f(this));
    }

    public LiveData<k<PhoneNumberSettingBean>> z() {
        return this.f69067h.i0();
    }
}
