package com.tplink.tpm5.component.more.pin.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PinChangeParams;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PinVerifyParams;
import com.tplink.tpm5.component.more.pin.repository.bo.params.PukVerifyParams;
import com.tplink.tpm5.component.more.pin.repository.bo.result.SimVerifyResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class j extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<PinSettingsBean>> f64149a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private PinSettingsBean f64150b;

    protected j(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean A(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -4501) {
            return null;
        }
        return H(SimStatus.PUK_LOCK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean B(SimVerifyResult simVerifyResult) throws Exception {
        return H(SimStatus.PIN_VERIFIED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean C(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -4501) {
            return null;
        }
        return H(SimStatus.PUK_LOCK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean D(SimVerifyResult simVerifyResult) throws Exception {
        return H(SimStatus.PIN_VERIFIED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean E(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -4502) {
            return null;
        }
        return H("blocked");
    }

    private PinSettingsBean G(PinSettingsBean pinSettingsBean) {
        String str;
        PinSettingsBean pinSettingsBean2;
        if (pinSettingsBean != null) {
            if (pinSettingsBean.getPinLock() != null) {
                this.f64150b.setPinLock(pinSettingsBean.getPinLock());
                if (Boolean.TRUE.equals(pinSettingsBean.getPinLock())) {
                    pinSettingsBean2 = this.f64150b;
                    str = SimStatus.PIN_VERIFIED;
                } else {
                    pinSettingsBean2 = this.f64150b;
                    str = SimStatus.READY;
                }
                pinSettingsBean2.setSimStatus(str);
            }
            if (pinSettingsBean.getAutoUnlock() != null) {
                this.f64150b.setAutoUnlock(pinSettingsBean.getAutoUnlock());
            }
        }
        return this.f64150b;
    }

    private PinSettingsBean H(String str) {
        if (this.f64150b == null) {
            this.f64150b = new PinSettingsBean();
        }
        this.f64150b.setSimStatus(str);
        return this.f64150b;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ PinSettingsBean w(SimVerifyResult simVerifyResult) throws Exception {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean x(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -4501) {
            return null;
        }
        return H(SimStatus.PUK_LOCK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean y(PinSettingsBean pinSettingsBean) throws Exception {
        this.f64150b = pinSettingsBean;
        return pinSettingsBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PinSettingsBean z(PinSettingsBean pinSettingsBean, SimVerifyResult simVerifyResult) throws Exception {
        return G(pinSettingsBean);
    }

    public a F(PinSettingsBean pinSettingsBean) {
        return postRequestForSet(q(), pinSettingsBean, SimVerifyResult.class, PinSettingsBean.class, new SimVerifyResult(), (Callable) null, new a(this, pinSettingsBean), new b(this), (String) null, this.f64149a).t0();
    }

    public a I(PinVerifyParams pinVerifyParams) {
        return postRequestForSet(r(), pinVerifyParams, SimVerifyResult.class, PinSettingsBean.class, new SimVerifyResult(), (Callable) null, new c(this), new d(this), (String) null, this.f64149a).t0();
    }

    public a J(PukVerifyParams pukVerifyParams) {
        return postRequestForSet(s(), pukVerifyParams, SimVerifyResult.class, PinSettingsBean.class, new SimVerifyResult(), (Callable) null, new h(this), new i(this), (String) null, this.f64149a).t0();
    }

    public a n(PinChangeParams pinChangeParams) {
        return postRequestForSet(o(), pinChangeParams, SimVerifyResult.class, PinSettingsBean.class, new SimVerifyResult(), (Callable) null, new e(), new f(this), (String) null, this.f64149a).t0();
    }

    /* access modifiers changed from: protected */
    public short o() {
        return r.P3;
    }

    /* access modifiers changed from: protected */
    public short p() {
        return r.L3;
    }

    /* access modifiers changed from: protected */
    public short q() {
        return r.M3;
    }

    /* access modifiers changed from: protected */
    public short r() {
        return r.N3;
    }

    /* access modifiers changed from: protected */
    public short s() {
        return r.O3;
    }

    public z<PinSettingsBean> t() {
        return postRequestForGet(p(), null, PinSettingsBean.class, new g(this), (g<Throwable>) null, (String) null, this.f64149a).N1();
    }

    public LiveData<k<PinSettingsBean>> u() {
        return this.f64149a;
    }

    public PinSettingsBean v() {
        return this.f64150b;
    }
}
