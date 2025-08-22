package com.tplink.tpm5.component.network.device.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class f2 implements o {
    public final Object apply(Object obj) {
        return z.intervalRange(0, 18, 1000, 500, TimeUnit.MILLISECONDS);
    }
}
