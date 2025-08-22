package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessChannelLimitsBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.more.wireless.repository.m;
import io.reactivex.schedulers.b;

public class g0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final m f71770e = ((m) t.a(this.f60585c, m.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f71771f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f71772g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private long f71773h = 0;

    public g0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Long l10) throws Exception {
        this.f71773h = l10.longValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() throws Exception {
        this.f71772g.n(Boolean.TRUE);
        this.f71771f.i().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th2) throws Exception {
        this.f71772g.n(Boolean.FALSE);
    }

    public void f() {
        this.f71770e.h().subscribe();
    }

    public long g() {
        return this.f71773h;
    }

    public void h() {
        this.f71770e.i().subscribeOn(b.d()).doOnNext(new d0(this)).subscribe();
    }

    public LiveData<Boolean> i() {
        return this.f71772g;
    }

    public LiveData<k<WirelessChannelLimitsBean>> j() {
        return this.f71770e.j();
    }

    public boolean k() {
        return this.f60585c.n9();
    }

    public void o() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f71773h = currentTimeMillis;
        this.f71770e.o(currentTimeMillis);
    }

    public void p(WirelessChannelLimitsBean wirelessChannelLimitsBean) {
        this.f71770e.n(wirelessChannelLimitsBean).L0(new e0(this), new f0(this));
    }
}
