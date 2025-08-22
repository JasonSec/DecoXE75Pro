package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60130a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60131b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60132c;

    public /* synthetic */ e(l lVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60130a = lVar;
        this.f60131b = appWidgetManager;
        this.f60132c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60130a.N(this.f60131b, this.f60132c, (Boolean) obj);
    }
}
