package com.tplink.tpm5.component.more.camerasecurity.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class q implements o {
    public final Object apply(Object obj) {
        return z.timer(1, TimeUnit.SECONDS);
    }
}
