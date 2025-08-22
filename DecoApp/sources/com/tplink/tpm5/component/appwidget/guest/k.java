package com.tplink.tpm5.component.appwidget.guest;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import ol.a;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60142a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60143b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60144c;

    public /* synthetic */ k(l lVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60142a = lVar;
        this.f60143b = appWidgetManager;
        this.f60144c = remoteViews;
    }

    public final void run() {
        this.f60142a.J(this.f60143b, this.f60144c);
    }
}
