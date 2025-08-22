package com.tplink.tpm5.component.more.doh.repository;

import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f62549a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DohSettingBean f62550b;

    public /* synthetic */ d(h hVar, DohSettingBean dohSettingBean) {
        this.f62549a = hVar;
        this.f62550b = dohSettingBean;
    }

    public final Object call() {
        return this.f62549a.r(this.f62550b);
    }
}
