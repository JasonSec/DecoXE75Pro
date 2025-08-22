package com.tplink.tpm5.component.more.cpe.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class e1 implements o {
    public final Object apply(Object obj) {
        return z.timer(3, TimeUnit.SECONDS);
    }
}
