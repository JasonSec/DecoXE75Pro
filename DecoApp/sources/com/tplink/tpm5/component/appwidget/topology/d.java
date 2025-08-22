package com.tplink.tpm5.component.appwidget.topology;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60342a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60343b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60344c;

    public /* synthetic */ d(l lVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60342a = lVar;
        this.f60343b = remoteViews;
        this.f60344c = appWidgetManager;
    }

    public final void accept(Object obj) {
        this.f60342a.m0(this.f60343b, this.f60344c, (Map) obj);
    }
}
