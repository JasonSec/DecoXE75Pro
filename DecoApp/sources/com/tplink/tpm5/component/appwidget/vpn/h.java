package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class h implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f60382a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60383b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60384c;

    public /* synthetic */ h(j jVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60382a = jVar;
        this.f60383b = appWidgetManager;
        this.f60384c = remoteViews;
    }

    public final void run() {
        this.f60382a.C(this.f60383b, this.f60384c);
    }
}
