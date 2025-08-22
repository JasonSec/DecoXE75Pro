package com.tplink.tpm5.component.more.ecomode.general.repository;

import com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f62735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EcoModeBean f62736b;

    public /* synthetic */ a(e eVar, EcoModeBean ecoModeBean) {
        this.f62735a = eVar;
        this.f62736b = ecoModeBean;
    }

    public final Object call() {
        return this.f62735a.l(this.f62736b);
    }
}
