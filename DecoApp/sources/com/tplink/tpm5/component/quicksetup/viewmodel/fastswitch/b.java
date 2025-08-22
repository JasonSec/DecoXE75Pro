package com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class b implements o {
    public final Object apply(Object obj) {
        return z.timer(((Long) obj).longValue(), TimeUnit.SECONDS);
    }
}
