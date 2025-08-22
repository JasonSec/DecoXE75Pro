package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import ol.o;

public final /* synthetic */ class c0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f56029b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56030c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56031d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f56032e;

    public /* synthetic */ c0(WidgetParentalControlRepository widgetParentalControlRepository, boolean z10, String str, String str2, String str3) {
        this.f56028a = widgetParentalControlRepository;
        this.f56029b = z10;
        this.f56030c = str;
        this.f56031d = str2;
        this.f56032e = str3;
    }

    public final Object apply(Object obj) {
        return this.f56028a.c3(this.f56029b, this.f56030c, this.f56031d, this.f56032e, (ProfileElapsedTimeInfo) obj);
    }
}
