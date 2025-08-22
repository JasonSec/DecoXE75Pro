package com.tplink.tpm5.component.more.firmware.repository;

import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AutoUpdateBean f62891a;

    public /* synthetic */ h(AutoUpdateBean autoUpdateBean) {
        this.f62891a = autoUpdateBean;
    }

    public final Object call() {
        return m.Y(this.f62891a);
    }
}
