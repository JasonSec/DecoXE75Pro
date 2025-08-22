package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class l4 implements o {
    public final Object apply(Object obj) {
        return ((z) obj).delay(2, TimeUnit.SECONDS, b.i());
    }
}
