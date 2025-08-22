package com.tplink.tpm5.component.quicksetup.viewmodel.re;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class q implements o {
    public final Object apply(Object obj) {
        return z.timer(5, TimeUnit.SECONDS);
    }
}
