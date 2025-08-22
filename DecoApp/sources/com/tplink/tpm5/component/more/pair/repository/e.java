package com.tplink.tpm5.component.more.pair.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus;
import com.tplink.tpm5.component.more.pair.repository.bo.params.PairParams;
import com.tplink.tpm5.component.more.pair.repository.bo.result.PairResult;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private PairResult f64117a = new PairResult();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<PairResult>> f64118b = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PairResult l(PairResult pairResult) throws Exception {
        this.f64117a = pairResult;
        return pairResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PairResult m(boolean z10) throws Exception {
        this.f64117a.setPairStatus(z10 ? EnumPairStatus.PAIRING : EnumPairStatus.IDLE);
        PairResult pairResult = this.f64117a;
        pairResult.setRemainingTime(pairResult.getTimeout());
        return this.f64117a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PairResult n(Boolean bool) throws Exception {
        return this.f64117a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PairResult o(boolean z10, Throwable th2) throws Exception {
        if (z10) {
            this.f64117a.setPairStatus(EnumPairStatus.FAIL);
        }
        return this.f64117a;
    }

    public z<PairResult> i() {
        return postRequestForGet(r.O2, null, PairResult.class, new d(this), (g<Throwable>) null, (String) null, this.f64118b).N1();
    }

    public LiveData<k<PairResult>> j() {
        return this.f64118b;
    }

    public PairResult k() {
        return this.f64117a;
    }

    public a p(boolean z10) {
        return postRequestForSet(r.P2, new PairParams(z10), Boolean.class, PairResult.class, Boolean.TRUE, new a(this, z10), new b(this), new c(this, z10), (String) null, this.f64118b).t0();
    }
}
