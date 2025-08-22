package com.tplink.tpm5.component.antivirus.tm.repository;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f59920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59921b;

    public /* synthetic */ f(w wVar, Context context) {
        this.f59920a = wVar;
        this.f59921b = context;
    }

    public final Object call() {
        return this.f59920a.o0(this.f59921b);
    }
}
