package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.viewmodel.e;
import com.tplink.tpm5.component.more.hybridmesh.repository.a;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshComponentBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshDeviceBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import java.util.HashSet;
import java.util.Set;

public class d extends e {

    /* renamed from: i  reason: collision with root package name */
    private final g f63144i = ((g) t.a(this.f60585c, g.class));

    /* renamed from: j  reason: collision with root package name */
    private boolean f63145j = false;

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        w();
    }

    private void w() {
        boolean H4;
        HybridMeshInfoBean f10 = this.f63144i.Z().f();
        HybridMeshComponentBean f11 = this.f63144i.V().f();
        if (f10 == null || f11 == null) {
            H4 = this.f60585c.H4();
        } else {
            Set hashSet = new HashSet();
            if (!(f10.getDeviceId() == null || f11.getDeviceList() == null || f11.getDeviceList().isEmpty())) {
                for (HybridMeshDeviceBean next : f11.getDeviceList()) {
                    if (next.getDeviceId() != null && next.getDeviceId().equals(f10.getDeviceId())) {
                        hashSet = next.getBackupComponentSet();
                    }
                }
            }
            H4 = hashSet.contains(EnumComponent.HY_SMS);
        }
        this.f63145j = H4;
    }

    /* access modifiers changed from: protected */
    public Class<? extends b> j() {
        return a.class;
    }

    public boolean p() {
        return this.f63145j;
    }
}
