package com.tplink.base.lib;

import java.net.URL;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f45103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f45104b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f45105c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ URL f45106d;

    public /* synthetic */ f(k kVar, int i10, String str, URL url) {
        this.f45103a = kVar;
        this.f45104b = i10;
        this.f45105c = str;
        this.f45106d = url;
    }

    public final void run() {
        this.f45103a.T(this.f45104b, this.f45105c, this.f45106d);
    }
}
