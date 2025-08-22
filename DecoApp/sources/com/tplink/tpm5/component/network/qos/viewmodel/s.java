package com.tplink.tpm5.component.network.qos.viewmodel;

import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class s implements o {
    public final Object apply(Object obj) {
        return z.timer(1, TimeUnit.SECONDS, b.i());
    }
}
