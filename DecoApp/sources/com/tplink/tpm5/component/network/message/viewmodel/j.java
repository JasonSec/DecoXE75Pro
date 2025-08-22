package com.tplink.tpm5.component.network.message.viewmodel;

import android.content.Context;
import ol.g;

public final /* synthetic */ class j implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74241a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74242b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f74243c;

    public /* synthetic */ j(k kVar, String str, Context context) {
        this.f74241a = kVar;
        this.f74242b = str;
        this.f74243c = context;
    }

    public final void accept(Object obj) {
        this.f74241a.m0(this.f74242b, this.f74243c, (Throwable) obj);
    }
}
