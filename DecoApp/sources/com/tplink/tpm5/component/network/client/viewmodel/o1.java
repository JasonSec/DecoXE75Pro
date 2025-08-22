package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.List;

public class o1 extends o3 {
    private static final int P = 2;
    private final d0<Void> M;

    public o1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Void> d0Var = new d0<>();
        this.M = d0Var;
        d0Var.r(this.f73081i.m0(), new n1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(WirelessInfoBean wirelessInfoBean) {
        if (!X0()) {
            this.M.n(null);
        }
    }

    private void k3() {
        p.t().B1(this.f60585c, this.f73079g.d0());
    }

    public List<ClientCategoryBean> d3(List<NetworkDeviceBean> list) {
        return j0(i0(list));
    }

    public LiveData<Void> e3() {
        return this.M;
    }

    public int f3() {
        return this.f73079g.E0() + this.f73080h.R();
    }

    public int g3() {
        return this.f73079g.I0() + this.f73080h.V();
    }

    public int h3() {
        return this.f73079g.L0() + this.f73080h.q0();
    }

    public int i3() {
        return h3() + f3() + g3();
    }

    public void w2() {
        z2();
        d0();
        k3();
        if (X0()) {
            y2(2);
        }
    }
}
