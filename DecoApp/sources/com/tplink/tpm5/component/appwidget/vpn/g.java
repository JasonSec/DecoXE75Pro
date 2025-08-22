package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f60379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60380b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60381c;

    public /* synthetic */ g(j jVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60379a = jVar;
        this.f60380b = appWidgetManager;
        this.f60381c = remoteViews;
    }

    public final void run() {
        this.f60379a.B(this.f60380b, this.f60381c);
    }
}
