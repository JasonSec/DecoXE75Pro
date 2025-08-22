package com.tplink.tpm5.component.antivirus.tm.repository;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f59939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59940b;

    public /* synthetic */ s(w wVar, Context context) {
        this.f59939a = wVar;
        this.f59940b = context;
    }

    public final Object call() {
        return this.f59939a.n0(this.f59940b);
    }
}
