package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60124a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60125b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60126c;

    public /* synthetic */ c(l lVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60124a = lVar;
        this.f60125b = remoteViews;
        this.f60126c = appWidgetManager;
    }

    public final void run() {
        this.f60124a.M(this.f60125b, this.f60126c);
    }
}
