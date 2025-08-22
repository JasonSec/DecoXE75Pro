package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import java.util.Set;
import ol.r;

public final /* synthetic */ class p implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f78839a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f78840b;

    public /* synthetic */ p(a0 a0Var, Set set) {
        this.f78839a = a0Var;
        this.f78840b = set;
    }

    public final boolean test(Object obj) {
        return this.f78839a.D(this.f78840b, (TDPMeshDevice) obj);
    }
}
