package com.tplink.base.lib;

import java.net.URL;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f45111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ URL f45112b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f45113c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f45114d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f45115e;

    public /* synthetic */ i(k kVar, URL url, String str, String str2, String str3) {
        this.f45111a = kVar;
        this.f45112b = url;
        this.f45113c = str;
        this.f45114d = str2;
        this.f45115e = str3;
    }

    public final void run() {
        this.f45111a.R(this.f45112b, this.f45113c, this.f45114d, this.f45115e);
    }
}
