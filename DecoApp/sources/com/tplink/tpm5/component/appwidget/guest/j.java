package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60139a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60140b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60141c;

    public /* synthetic */ j(l lVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60139a = lVar;
        this.f60140b = appWidgetManager;
        this.f60141c = remoteViews;
    }

    public final void run() {
        this.f60139a.K(this.f60140b, this.f60141c);
    }
}
