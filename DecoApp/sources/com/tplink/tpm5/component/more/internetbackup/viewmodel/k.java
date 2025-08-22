package com.tplink.tpm5.component.more.internetbackup.viewmodel;

import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.o;

public final /* synthetic */ class k implements o {
    public final Object apply(Object obj) {
        return z.timer(5, TimeUnit.SECONDS);
    }
}
