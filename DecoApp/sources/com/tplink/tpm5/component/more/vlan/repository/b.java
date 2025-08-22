package com.tplink.tpm5.component.more.vlan.repository;

import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f65792a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VlanBean f65793b;

    public /* synthetic */ b(k kVar, VlanBean vlanBean) {
        this.f65792a = kVar;
        this.f65793b = vlanBean;
    }

    public final Object call() {
        return this.f65792a.L(this.f65793b);
    }
}
