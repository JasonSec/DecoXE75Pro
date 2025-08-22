package com.tplink.libtpnetwork.cloud.basic.repository;

import ol.o;

public final /* synthetic */ class w implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56054b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56055c;

    public /* synthetic */ w(WidgetParentalControlRepository widgetParentalControlRepository, String str, String str2) {
        this.f56053a = widgetParentalControlRepository;
        this.f56054b = str;
        this.f56055c = str2;
    }

    public final Object apply(Object obj) {
        return this.f56053a.b3(this.f56054b, this.f56055c, (Throwable) obj);
    }
}
