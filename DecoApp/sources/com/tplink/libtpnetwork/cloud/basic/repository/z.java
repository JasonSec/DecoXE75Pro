package com.tplink.libtpnetwork.cloud.basic.repository;

import ol.o;

public final /* synthetic */ class z implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56064a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f56065b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56066c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56067d;

    public /* synthetic */ z(WidgetParentalControlRepository widgetParentalControlRepository, long j10, String str, String str2) {
        this.f56064a = widgetParentalControlRepository;
        this.f56065b = j10;
        this.f56066c = str;
        this.f56067d = str2;
    }

    public final Object apply(Object obj) {
        return this.f56064a.Z2(this.f56065b, this.f56066c, this.f56067d, (Throwable) obj);
    }
}
