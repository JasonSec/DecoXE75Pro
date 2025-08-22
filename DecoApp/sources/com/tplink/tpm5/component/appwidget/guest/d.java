package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60127a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60128b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60129c;

    public /* synthetic */ d(l lVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60127a = lVar;
        this.f60128b = appWidgetManager;
        this.f60129c = remoteViews;
    }

    public final void run() {
        this.f60127a.I(this.f60128b, this.f60129c);
    }
}
