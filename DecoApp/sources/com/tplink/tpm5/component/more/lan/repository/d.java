package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f63589a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LanIPBean f63590b;

    public /* synthetic */ d(i iVar, LanIPBean lanIPBean) {
        this.f63589a = iVar;
        this.f63590b = lanIPBean;
    }

    public final Object call() {
        return this.f63589a.y(this.f63590b);
    }
}
