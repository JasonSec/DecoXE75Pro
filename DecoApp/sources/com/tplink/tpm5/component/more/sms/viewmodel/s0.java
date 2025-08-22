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
import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2DeleteParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2MarkParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NumMsgResult;
import com.tplink.tpm5.component.more.sms.repository.w;
import com.tplink.tpm5.component.more.sms.repository.z;
import io.reactivex.e0;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class s0 extends h {

    /* renamed from: n  reason: collision with root package name */
    private static final int f65187n = 5000;

    /* renamed from: o  reason: collision with root package name */
    private static final int f65188o = 8;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final w f65189e = ((w) t.a(this.f60585c, y()));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65190f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65191g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65192h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<androidx.paging.h<SmsV2Bean>> f65193i = new SingleLiveEvent<>();

    /* renamed from: j  reason: collision with root package name */
    private final b f65194j = new b();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f65195k;

    /* renamed from: l  reason: collision with root package name */
    private io.reactivex.disposables.b f65196l = null;

    /* renamed from: m  reason: collision with root package name */
    private boolean f65197m = false;

    private class b extends l<SmsV2Bean> {
        private b() {
        }

        private void u(l.b<SmsV2Bean> bVar) {
            bVar.a(s0.this.f65189e.U(s0.this.f65195k).h(), 0);
        }

        private void w(l.e<SmsV2Bean> eVar) {
            if (s0.this.f65189e.U(s0.this.f65195k).l()) {
                s0.this.f65189e.X(new SmsV2LoadParams(s0.this.f65195k, (Integer) null, Integer.valueOf(s0.this.f65189e.U(s0.this.f65195k).f()))).subscribe(new t0(eVar));
            }
        }

        public void n(@NonNull l.d dVar, @NonNull l.b<SmsV2Bean> bVar) {
            u(bVar);
        }

        public void o(@NonNull l.g gVar, @NonNull l.e<SmsV2Bean> eVar) {
            w(eVar);
        }

        @SuppressLint({"RestrictedApi"})
        public androidx.paging.h<SmsV2Bean> t() {
            return new h.d(this, new h.f.a().e(8).c(8).b(false).f(1).a()).c(androidx.arch.core.executor.a.e()).e(androidx.arch.core.executor.a.g()).a();
        }
    }

    public s0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean H(z.a aVar) throws Exception {
        return !aVar.m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f65197m = false;
        this.f65193i.n(this.f65194j.t());
        this.f65192h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void J(SmsV2LoadParams smsV2LoadParams, SmsV2NumMsgResult smsV2NumMsgResult) throws Exception {
        List<SmsV2Bean> messageList = smsV2NumMsgResult.getMessageList();
        if (!messageList.isEmpty()) {
            smsV2LoadParams.setFromId(Integer.valueOf(messageList.get(messageList.size() - 1).getId()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(boolean z10, SmsV2NumMsgResult smsV2NumMsgResult) throws Exception {
        this.f65193i.n(this.f65194j.t());
        if (z10 || !smsV2NumMsgResult.isMore()) {
            this.f65197m = false;
            this.f65192h.n(Boolean.TRUE);
            return;
        }
        List<SmsV2Bean> messageList = smsV2NumMsgResult.getMessageList();
        if (!messageList.isEmpty()) {
            z(messageList.get(messageList.size() - 1).getId());
        } else {
            this.f65197m = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(boolean z10, Throwable th2) throws Exception {
        if (z10) {
            this.f65192h.n(Boolean.FALSE);
        }
        this.f65197m = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f65190f.n(Boolean.TRUE);
        if (F() && G()) {
            B();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f65190f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(io.reactivex.disposables.b bVar) throws Exception {
        this.f65190f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(SmsIdBean smsIdBean) throws Exception {
        Y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(io.reactivex.disposables.b bVar) throws Exception {
        this.f65191g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(SmsIdBean smsIdBean) throws Exception {
        Y();
        this.f65191g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f65191g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 T(Throwable th2) throws Exception {
        return TMPException.isClientException(th2) ? io.reactivex.z.error(th2) : io.reactivex.z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 V(io.reactivex.z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Long l10) throws Exception {
        A();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        Y();
        this.f65197m = false;
        d0();
    }

    private void z(int i10) {
        z.a U = this.f65189e.U(this.f65195k);
        SmsV2LoadParams smsV2LoadParams = new SmsV2LoadParams(this.f65195k, (Integer) null, Integer.valueOf(i10));
        this.f65189e.X(smsV2LoadParams).repeatUntil(new r0(U)).doFinally(new b0(this)).subscribe(new c0(smsV2LoadParams));
    }

    public void A() {
        if (!this.f65197m) {
            this.f65197m = true;
            boolean F = F();
            w wVar = this.f65189e;
            String str = this.f65195k;
            wVar.X(new SmsV2LoadParams(str, Integer.valueOf(wVar.U(str).j()), (Integer) null)).subscribe(new h0(this, F), new i0(this, F));
        }
    }

    public void B() {
        if (F()) {
            this.f65192h.n(null);
        }
        A();
    }

    public LiveData<Boolean> C() {
        return this.f65191g;
    }

    public LiveData<SmsSendResult> D() {
        return this.f65189e.D();
    }

    public LiveData<androidx.paging.h<SmsV2Bean>> E() {
        return this.f65193i;
    }

    public boolean F() {
        return this.f65189e.U(this.f65195k).i().isEmpty();
    }

    public boolean G() {
        return this.f65189e.U(this.f65195k).l();
    }

    public void Y() {
        this.f65193i.n(this.f65194j.t());
    }

    public void Z(boolean z10, List<Integer> list) {
        this.f65189e.D0(new SmsV2DeleteParams(this.f65195k, z10, list)).R(new d0(this)).M(new e0(this)).O(new f0(this)).L(new g0(this)).J0();
    }

    public void a0(SmsV2Bean smsV2Bean) {
        v(smsV2Bean.getId());
        this.f65189e.L0(new SmsSendParams(smsV2Bean.getContent(), this.f65195k)).retry(1).subscribe(new n0(this));
    }

    public void b0(String str) {
        this.f65189e.L0(new SmsSendParams(str, this.f65195k)).doOnSubscribe(new o0(this)).retry(1).subscribe(new p0(this), new q0(this));
    }

    public void c0(String str) {
        this.f65195k = str;
        this.f65189e.A0(new SmsV2MarkParams(Collections.singletonList(str))).J0();
    }

    public void d0() {
        e0();
        this.f65196l = io.reactivex.z.timer(CoroutineLiveDataKt.f11872a, TimeUnit.MILLISECONDS).retryWhen(new j0()).repeatWhen(new k0()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new l0(this), new m0(this));
    }

    public void e0() {
        io.reactivex.disposables.b bVar = this.f65196l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65196l.dispose();
            this.f65196l = null;
        }
    }

    public void v(int i10) {
        this.f65189e.B(i10, this.f65195k);
    }

    public LiveData<Boolean> w() {
        return this.f65190f;
    }

    public LiveData<Boolean> x() {
        return this.f65192h;
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> y() {
        return w.class;
    }
}
