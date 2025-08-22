package com.tplink.tpm5.component.more.dslstatus.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.dslstatus.repository.bo.result.DslStatusResult;
import io.reactivex.z;

public class b extends d {

    /* renamed from: a  reason: collision with root package name */
    private f0<DslStatusResult> f62658a = new f0<>();

    protected b(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DslStatusResult h(DslStatusResult dslStatusResult) throws Exception {
        this.f62658a.n(dslStatusResult);
        return dslStatusResult;
    }

    public LiveData<DslStatusResult> f() {
        return this.f62658a;
    }

    public z<DslStatusResult> g() {
        return postRequestForGet(r.f56507z6, null, DslStatusResult.class).x0(new a(this)).N1();
    }
}
