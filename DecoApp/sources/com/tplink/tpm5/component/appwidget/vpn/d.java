package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f60374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60375b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60376c;

    public /* synthetic */ d(j jVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60374a = jVar;
        this.f60375b = appWidgetManager;
        this.f60376c = remoteViews;
    }

    public final void run() {
        this.f60374a.D(this.f60375b, this.f60376c);
    }
}
