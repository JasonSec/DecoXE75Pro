package com.tplink.tpm5.component.more.sms.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import com.tplink.tpm5.component.more.sms.repository.w;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class q extends h {

    /* renamed from: i  reason: collision with root package name */
    private static final int f65173i = 1500;

    /* renamed from: e  reason: collision with root package name */
    private final w f65174e = ((w) t.a(this.f60585c, u()));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f65175f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65176g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private b f65177h = null;

    public q(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean A() throws Exception {
        return Boolean.valueOf(v());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B(SmsSendParams smsSendParams, Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f65174e.L0(smsSendParams) : this.f65174e.J0(smsSendParams);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f65175f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(SmsIdBean smsIdBean) throws Exception {
        N(smsIdBean);
        if (v()) {
            this.f65176g.n(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f65175f.n(2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 F(Throwable th2) throws Exception {
        return a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 H(z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(int[] iArr, SmsSendResult smsSendResult) throws Exception {
        int i10;
        SingleLiveEvent<Integer> singleLiveEvent;
        if (smsSendResult.getStateCode() == 0 || smsSendResult.getStateCode() == 1) {
            singleLiveEvent = this.f65175f;
            i10 = 0;
        } else if (smsSendResult.getStateCode() != 2 && smsSendResult.getStateCode() != 3) {
            int i11 = iArr[0] + 1;
            iArr[0] = i11;
            if (i11 >= 10) {
                singleLiveEvent = this.f65175f;
                i10 = 12;
            } else {
                return;
            }
        } else if (smsSendResult.getReasonCode().intValue() == 2 || smsSendResult.getReasonCode().intValue() == 4 || smsSendResult.getReasonCode().intValue() == 6 || smsSendResult.getReasonCode().intValue() == 9) {
            singleLiveEvent = this.f65175f;
            i10 = smsSendResult.getReasonCode();
        } else {
            singleLiveEvent = this.f65175f;
            i10 = 2;
        }
        singleLiveEvent.n(i10);
        O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f65175f.n(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 K(SmsIdBean smsIdBean, Long l10) throws Exception {
        return this.f65174e.T(smsIdBean);
    }

    /* access modifiers changed from: private */
    public void N(SmsIdBean smsIdBean) {
        O();
        this.f65177h = z.timer(1500, TimeUnit.MILLISECONDS).flatMap(new a(this, smsIdBean)).retryWhen(new h()).repeatWhen(new i()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new j(this, new int[]{0}), new k(this));
    }

    private void O() {
        b bVar = this.f65177h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65177h.dispose();
            this.f65177h = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean w() throws Exception {
        return Boolean.valueOf(v());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 x(SmsSendParams smsSendParams, Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f65174e.K0(smsSendParams) : this.f65174e.J0(smsSendParams);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(b bVar) throws Exception {
        this.f65175f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f65175f.n(2);
    }

    public void L(SmsSendParams smsSendParams) {
        z.fromCallable(new c(this)).flatMap(new d(this, smsSendParams)).doOnSubscribe(new e(this)).retry(1).subscribe(new f(this), new g(this));
    }

    public void M(SmsSendParams smsSendParams) {
        z.fromCallable(new m(this)).flatMap(new n(this, smsSendParams)).doOnSubscribe(new o(this)).retry(1).subscribe(new p(this), new b(this));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        O();
    }

    public LiveData<Boolean> s() {
        return this.f65176g;
    }

    public LiveData<Integer> t() {
        return this.f65175f;
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> u() {
        return w.class;
    }

    /* access modifiers changed from: protected */
    public boolean v() {
        return this.f60585c.G4();
    }
}
