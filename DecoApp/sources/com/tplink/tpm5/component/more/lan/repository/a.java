package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f63582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DHCPServerBean f63583b;

    public /* synthetic */ a(i iVar, DHCPServerBean dHCPServerBean) {
        this.f63582a = iVar;
        this.f63583b = dHCPServerBean;
    }

    public final Object call() {
        return this.f63582a.v(this.f63583b);
    }
}
