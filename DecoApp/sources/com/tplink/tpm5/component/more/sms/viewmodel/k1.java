package com.tplink.tpm5.component.more.sms.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.paging.h;
import androidx.paging.l;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2DeleteListParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2MarkParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NewestResult;
import com.tplink.tpm5.component.more.sms.repository.w;
import com.tplink.tpm5.component.more.sms.repository.z;
import io.reactivex.e0;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class k1 extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final int f65152l = 8;

    /* renamed from: m  reason: collision with root package name */
    private static final int f65153m = 5000;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final w f65154e = ((w) t.a(this.f60585c, u()));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65155f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65156g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<androidx.paging.h<SmsV2NumBean>> f65157h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final b f65158i = new b();

    /* renamed from: j  reason: collision with root package name */
    private io.reactivex.disposables.b f65159j = null;

    /* renamed from: k  reason: collision with root package name */
    private boolean f65160k = false;

    private class b extends l<SmsV2NumBean> {
        private b() {
        }

        private void u(l.b<SmsV2NumBean> bVar) {
            bVar.a(k1.this.f65154e.V().k(), 0);
        }

        private void w(l.e<SmsV2NumBean> eVar) {
            z V = k1.this.f65154e.V();
            if (V.p()) {
                k1.this.f65154e.W(new SmsV2LoadParams((String) null, (Integer) null, Integer.valueOf(V.g()))).subscribe(new l1(eVar));
            }
        }

        public void n(@NonNull l.d dVar, @NonNull l.b<SmsV2NumBean> bVar) {
            u(bVar);
        }

        public void o(@NonNull l.g gVar, @NonNull l.e<SmsV2NumBean> eVar) {
            w(eVar);
        }

        @SuppressLint({"RestrictedApi"})
        public androidx.paging.h<SmsV2NumBean> t() {
            return new h.d(this, new h.f.a().e(8).c(8).b(false).f(1).a()).c(androidx.arch.core.executor.a.e()).e(androidx.arch.core.executor.a.g()).a();
        }
    }

    public k1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C() throws Exception {
        return !this.f65154e.V().q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f65157h.n(this.f65158i.t());
        this.f65160k = false;
        this.f65156g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void E(SmsV2LoadParams smsV2LoadParams, SmsV2NewestResult smsV2NewestResult) throws Exception {
        List<SmsV2NumBean> numberInfoList = smsV2NewestResult.getNumberInfoList();
        if (!numberInfoList.isEmpty()) {
            smsV2LoadParams.setFromId(Integer.valueOf(numberInfoList.get(numberInfoList.size() - 1).getMsgInfo().getId()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(boolean z10, SmsV2NewestResult smsV2NewestResult) throws Exception {
        this.f65157h.n(this.f65158i.t());
        if (z10 || !smsV2NewestResult.isMore()) {
            this.f65160k = false;
            this.f65156g.n(Boolean.TRUE);
            return;
        }
        List<SmsV2NumBean> numberInfoList = smsV2NewestResult.getNumberInfoList();
        if (!numberInfoList.isEmpty()) {
            v(numberInfoList.get(numberInfoList.size() - 1).getMsgInfo().getId());
        } else {
            this.f65160k = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(boolean z10, Throwable th2) throws Exception {
        if (z10) {
            this.f65156g.n(Boolean.FALSE);
        }
        this.f65160k = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        this.f65155f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f65155f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(io.reactivex.disposables.b bVar) throws Exception {
        this.f65155f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() throws Exception {
        this.f65155f.n(Boolean.TRUE);
        if (B()) {
            x();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f65155f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 M(Throwable th2) throws Exception {
        return TMPException.isClientException(th2) ? io.reactivex.z.error(th2) : io.reactivex.z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 O(io.reactivex.z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Long l10) throws Exception {
        w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        S();
        this.f65160k = false;
        U();
    }

    private void v(int i10) {
        SmsV2LoadParams smsV2LoadParams = new SmsV2LoadParams((String) null, (Integer) null, Integer.valueOf(i10));
        this.f65154e.W(smsV2LoadParams).repeatUntil(new d1(this)).doFinally(new e1(this)).subscribe(new f1(smsV2LoadParams));
    }

    public boolean A() {
        return this.f60585c.P7();
    }

    public boolean B() {
        return this.f65154e.V().l().isEmpty();
    }

    public void R(List<String> list) {
        this.f65154e.A0(new SmsV2MarkParams(list)).M(new z0(this)).O(new a1(this)).J0();
    }

    public void S() {
        this.f65157h.n(this.f65158i.t());
    }

    public void T(List<String> list) {
        this.f65154e.E0(new SmsV2DeleteListParams(list)).R(new v0(this)).M(new w0(this)).O(new x0(this)).L(new y0(this)).J0();
    }

    public void U() {
        V();
        this.f65159j = io.reactivex.z.timer(CoroutineLiveDataKt.f11872a, TimeUnit.MILLISECONDS).retryWhen(new g1()).repeatWhen(new h1()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new i1(this), new j1(this));
    }

    public void V() {
        io.reactivex.disposables.b bVar = this.f65159j;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65159j.dispose();
            this.f65159j = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f65154e.G0();
        super.onCleared();
    }

    public LiveData<Boolean> s() {
        return this.f65155f;
    }

    public LiveData<Boolean> t() {
        return this.f65156g;
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> u() {
        return w.class;
    }

    public void w() {
        if (!this.f65160k) {
            this.f65160k = true;
            z V = this.f65154e.V();
            boolean B = B();
            this.f65154e.W(new SmsV2LoadParams((String) null, Integer.valueOf(V.m()), (Integer) null)).subscribe(new b1(this, B), new c1(this, B));
        }
    }

    public void x() {
        if (B()) {
            this.f65156g.n(null);
        }
        w();
    }

    public LiveData<SmsSendResult> y() {
        return this.f65154e.D();
    }

    public LiveData<androidx.paging.h<SmsV2NumBean>> z() {
        return this.f65157h;
    }
}
