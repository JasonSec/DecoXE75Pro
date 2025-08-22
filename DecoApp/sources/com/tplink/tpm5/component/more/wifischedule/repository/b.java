package com.tplink.tpm5.component.more.wifischedule.repository;

import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f70884a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WifiScheduleBean f70885b;

    public /* synthetic */ b(e eVar, WifiScheduleBean wifiScheduleBean) {
        this.f70884a = eVar;
        this.f70885b = wifiScheduleBean;
    }

    public final Object call() {
        return this.f70884a.l(this.f70885b);
    }
}
