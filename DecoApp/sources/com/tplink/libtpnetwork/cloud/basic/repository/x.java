package com.tplink.libtpnetwork.cloud.basic.repository;

import ol.o;

public final /* synthetic */ class x implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56057b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56058c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56059d;

    public /* synthetic */ x(WidgetParentalControlRepository widgetParentalControlRepository, String str, String str2, String str3) {
        this.f56056a = widgetParentalControlRepository;
        this.f56057b = str;
        this.f56058c = str2;
        this.f56059d = str3;
    }

    public final Object apply(Object obj) {
        return this.f56056a.d3(this.f56057b, this.f56058c, this.f56059d, (String) obj);
    }
}
