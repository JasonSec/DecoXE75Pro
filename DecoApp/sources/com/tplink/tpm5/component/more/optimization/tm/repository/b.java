package com.tplink.tpm5.component.more.optimization.tm.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkOptimizeInfoResult;
import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkScanResult;
import io.reactivex.a;
import io.reactivex.z;

public class b extends d {
    protected b(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(io.reactivex.disposables.b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    public z<NetworkOptimizeInfoResult> f() {
        return postRequestForGet(r.T2, null, NetworkOptimizeInfoResult.class).N1();
    }

    public a h() {
        return postRequestForSet(r.S2, null, Boolean.class).t0().R(new a(this));
    }

    public z<NetworkScanResult> i() {
        return postRequestForGet(r.R2, null, NetworkScanResult.class).N1();
    }
}
