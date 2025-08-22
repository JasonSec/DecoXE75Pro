package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class j0 implements o {
    public final Object apply(Object obj) {
        return z.timer(3, TimeUnit.SECONDS);
    }
}
