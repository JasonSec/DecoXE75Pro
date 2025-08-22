package com.tplink.tpm5.component.network.client.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class p0 implements o {
    public final Object apply(Object obj) {
        return ((z) obj).delay(2, TimeUnit.SECONDS, b.i());
    }
}
