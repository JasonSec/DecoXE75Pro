package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.TerminalInfoQueryType;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import io.reactivex.schedulers.b;
import java.util.List;
import mb.d;

public class f extends u {

    /* renamed from: g  reason: collision with root package name */
    private final f0<MfaResult> f58961g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f58962h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f58963i = new SingleLiveEvent<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f58964j = new SingleLiveEvent<>();

    public f(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            this.f59004c.y3(((MfaResult) cloudResult.getResult()).getMfaEmail());
            this.f58961g.n((MfaResult) cloudResult.getResult());
            return;
        }
        this.f58963i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        ((!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -20651) ? this.f58963i : this.f58964j).n(Boolean.TRUE);
    }

    public void A(int i10) {
        this.f58962h.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    public void i() {
        super.i();
        this.f58962h.n(0);
    }

    /* access modifiers changed from: protected */
    public void o(List<TerminalInfo> list) {
        super.o(list);
        this.f58962h.n(Integer.valueOf(list.size()));
    }

    public LiveData<Boolean> s() {
        return this.f58963i;
    }

    public void t() {
        this.f59004c.H().subscribeOn(b.d()).subscribe(new d(this), new e(this));
    }

    public LiveData<MfaResult> u() {
        return this.f58961g;
    }

    public LiveData<Boolean> v() {
        return this.f58964j;
    }

    public LiveData<Integer> w() {
        return this.f58962h;
    }

    public void z() {
        t();
        g(TerminalInfoQueryType.TRUSTED_DEVICES);
    }
}
