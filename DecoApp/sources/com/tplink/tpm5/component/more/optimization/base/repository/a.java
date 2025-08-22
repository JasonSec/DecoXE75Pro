package com.tplink.tpm5.component.more.optimization.base.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;

public class a extends d {
    protected a(c cVar) {
        super(cVar);
    }

    public z<Boolean> e() {
        return this.mNetworkDataStoreDAO.E();
    }

    public void f(boolean z10) {
        this.mNetworkDataStoreDAO.W0(z10);
    }
}
