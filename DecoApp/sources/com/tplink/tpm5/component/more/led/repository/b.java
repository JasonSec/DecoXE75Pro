package com.tplink.tpm5.component.more.led.repository;

import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f63666a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LEDBean f63667b;

    public /* synthetic */ b(g gVar, LEDBean lEDBean) {
        this.f63666a = gVar;
        this.f63667b = lEDBean;
    }

    public final Object call() {
        return this.f63666a.t(this.f63667b);
    }
}
