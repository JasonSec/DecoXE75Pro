package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import ol.o;

public final /* synthetic */ class v implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56051b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56052c;

    public /* synthetic */ v(WidgetParentalControlRepository widgetParentalControlRepository, String str, String str2) {
        this.f56050a = widgetParentalControlRepository;
        this.f56051b = str;
        this.f56052c = str2;
    }

    public final Object apply(Object obj) {
        return this.f56050a.a3(this.f56051b, this.f56052c, (ProfileInsightsResult) obj);
    }
}
