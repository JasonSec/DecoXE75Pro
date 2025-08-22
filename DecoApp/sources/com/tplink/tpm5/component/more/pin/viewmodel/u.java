package com.tplink.tpm5.component.more.pin.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.bean.TMPResult;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PinChangeParams;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PinVerifyParams;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PukVerifyParams;
import com.tplink.tpm5.component.more.pin.repository.bo.result.SimVerifyResult;
import com.tplink.tpm5.component.more.pin.repository.j;
import io.reactivex.disposables.b;
import java.lang.reflect.Type;
import ld.c;
import org.jetbrains.annotations.NotNull;
import rd.a;

public class u extends h {

    /* renamed from: g  reason: collision with root package name */
    private static final int f64219g = -1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f64220h = 1;

    /* renamed from: e  reason: collision with root package name */
    private final j f64221e = ((j) t.a(this.f60585c, q()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<c<Integer>> f64222f = new f0<>();

    public u(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f64222f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        u();
        p.t().m3(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        v(th2);
        p.t().m3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(b bVar) throws Exception {
        this.f64222f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        u();
        p.t().p3(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        v(th2);
        p.t().p3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(b bVar) throws Exception {
        this.f64222f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(boolean z10) throws Exception {
        u();
        p.t().l3(z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(boolean z10, Throwable th2) throws Exception {
        v(th2);
        p.t().l3(z10, false);
    }

    private void u() {
        this.f64222f.n(new c(0, 1));
    }

    private void v(Throwable th2) {
        int i10 = 1;
        int i11 = -1;
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            int errCode = tMPException.getErrCode();
            if (tMPException.getDetail() != null) {
                TMPResult tMPResult = (TMPResult) rd.b.a().o(tMPException.getDetail(), new a(TMPResult.class, new Class[]{SimVerifyResult.class}, (Type) null));
                if (!(tMPResult == null || tMPResult.getResult() == null)) {
                    i11 = ((SimVerifyResult) tMPResult.getResult()).getRemainingUnlockTrial();
                }
            }
            i10 = errCode;
        }
        this.f64222f.n(new c(i10, Integer.valueOf(i11)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(b bVar) throws Exception {
        this.f64222f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        u();
        p.t().d2(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        v(th2);
        p.t().d2(false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ PinSettingsBean z(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (PinSettingsBean) kVar.c();
    }

    public void J(String str) {
        this.f64221e.I(new PinVerifyParams(str)).R(new i(this)).L0(new j(this), new k(this));
    }

    public void K(String str, String str2) {
        this.f64221e.J(new PukVerifyParams(str, str2)).R(new l(this)).L0(new m(this), new n(this));
    }

    public void L(boolean z10, String str) {
        this.f64221e.F(new PinSettingsBean(z10, str)).R(new r(this)).L0(new s(this, z10), new t(this, z10));
    }

    public void p(String str, String str2) {
        this.f64221e.n(new PinChangeParams(str, str2)).R(new o(this)).L0(new p(this), new q(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends j> q() {
        return j.class;
    }

    public void r() {
        this.f64221e.t().subscribe();
    }

    public LiveData<PinSettingsBean> s() {
        return r0.b(this.f64221e.u(), new h());
    }

    public LiveData<c<Integer>> t() {
        return this.f64222f;
    }
}
