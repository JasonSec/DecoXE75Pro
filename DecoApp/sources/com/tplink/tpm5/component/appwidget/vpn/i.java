package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f60385a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60386b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60387c;

    public /* synthetic */ i(j jVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60385a = jVar;
        this.f60386b = appWidgetManager;
        this.f60387c = remoteViews;
    }

    public final void run() {
        this.f60385a.E(this.f60386b, this.f60387c);
    }
}
