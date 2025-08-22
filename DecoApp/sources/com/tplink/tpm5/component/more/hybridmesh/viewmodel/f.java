package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.cpe.viewmodel.p0;
import com.tplink.tpm5.component.more.hybridmesh.repository.b;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshComponentBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshDeviceBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import java.util.HashSet;
import java.util.Set;

public class f extends p0 {

    /* renamed from: j  reason: collision with root package name */
    private final g f63148j = ((g) t.a(this.f60585c, g.class));

    /* renamed from: k  reason: collision with root package name */
    private boolean f63149k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f63150l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f63151m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f63152n = false;

    public f(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        f0();
    }

    private void f0() {
        boolean x42;
        HybridMeshInfoBean f10 = this.f63148j.Z().f();
        HybridMeshComponentBean f11 = this.f63148j.V().f();
        if (f10 == null || f11 == null) {
            this.f63149k = this.f60585c.w4();
            this.f63150l = this.f60585c.C4();
            this.f63151m = this.f60585c.F4();
            x42 = this.f60585c.x4();
        } else {
            Set hashSet = new HashSet();
            if (!(f10.getDeviceId() == null || f11.getDeviceList() == null || f11.getDeviceList().isEmpty())) {
                for (HybridMeshDeviceBean next : f11.getDeviceList()) {
                    if (next.getDeviceId() != null && next.getDeviceId().equals(f10.getDeviceId())) {
                        hashSet = next.getBackupComponentSet();
                    }
                }
            }
            this.f63149k = hashSet.contains(EnumComponent.HY_BAND_SEARCH);
            this.f63150l = hashSet.contains(EnumComponent.HY_NETWORK_SEARCH);
            this.f63151m = hashSet.contains(EnumComponent.HY_RADIO_FREQUENCY);
            x42 = hashSet.contains(EnumComponent.HY_CELL_LOCK);
        }
        this.f63152n = x42;
    }

    public boolean D() {
        return this.f63150l;
    }

    public boolean E() {
        return this.f63151m;
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> w() {
        return b.class;
    }

    public boolean y() {
        return this.f63149k;
    }

    public boolean z() {
        return this.f63152n;
    }
}
