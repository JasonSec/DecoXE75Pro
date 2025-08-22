package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.libtpnetwork.cloud.basic.bean.AppConfigureResult;
import ol.o;

public final /* synthetic */ class y implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetParentalControlRepository f56060a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f56061b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56062c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f56063d;

    public /* synthetic */ y(WidgetParentalControlRepository widgetParentalControlRepository, long j10, String str, String str2) {
        this.f56060a = widgetParentalControlRepository;
        this.f56061b = j10;
        this.f56062c = str;
        this.f56063d = str2;
    }

    public final Object apply(Object obj) {
        return this.f56060a.Y2(this.f56061b, this.f56062c, this.f56063d, (AppConfigureResult) obj);
    }
}
