package com.tplink.tpm5.component.more.voip.sipinfo.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.FxsBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.SipInfoBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    v0 f68922e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f68923f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final d0<SipInfoBean> f68924g;

    public f(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<SipInfoBean> d0Var = new d0<>();
        this.f68924g = d0Var;
        v0 v0Var = (v0) t.a(this.f60585c, v0.class);
        this.f68922e = v0Var;
        d0Var.r(v0Var.k0(), new d(this));
        d0Var.r(this.f68922e.c0(), new e(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(k kVar) {
        r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(k kVar) {
        r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f68923f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f68923f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68923f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68923f.n(1);
        }
    }

    private void r() {
        k f10 = this.f68922e.k0().f();
        k f11 = this.f68922e.c0().f();
        if (f11 == null || f10 == null || f10.c() == null) {
            this.f68924g.n(null);
            return;
        }
        SipInfoBean sipInfoBean = (SipInfoBean) f10.c();
        List<TelephonyDeviceBean> phoneList = ((PhoneDeviceResult) f11.c()).getPhoneList();
        List<FxsBean> fxsList = sipInfoBean.getFxsList();
        for (FxsBean next : fxsList) {
            Iterator<TelephonyDeviceBean> it2 = phoneList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TelephonyDeviceBean next2 = it2.next();
                if (next.getId().equals(next2.getPhoneId())) {
                    next.setName(next2.getName());
                    break;
                }
            }
        }
        sipInfoBean.setFxsList(fxsList);
        this.f68924g.n(sipInfoBean);
    }

    public void h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f68922e.j0());
        arrayList.add(this.f68922e.d0());
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public LiveData<SipInfoBean> i() {
        return this.f68924g;
    }

    public LiveData<Integer> j() {
        return this.f68923f;
    }

    public boolean k() {
        return this.f60585c.J7();
    }

    public void q(boolean z10) {
        this.f68922e.u1(new SipInfoBean(z10)).R(new a(this)).L0(new b(this), new c(this));
    }
}
