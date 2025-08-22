package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60136a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60137b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60138c;

    public /* synthetic */ i(l lVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60136a = lVar;
        this.f60137b = appWidgetManager;
        this.f60138c = remoteViews;
    }

    public final void run() {
        this.f60136a.L(this.f60137b, this.f60138c);
    }
}
