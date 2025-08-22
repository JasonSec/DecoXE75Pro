package com.tplink.tpm5.component.appwidget.speed;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f60324a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60325b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60326c;

    public /* synthetic */ e(i iVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60324a = iVar;
        this.f60325b = remoteViews;
        this.f60326c = appWidgetManager;
    }

    public final void accept(Object obj) {
        this.f60324a.E(this.f60325b, this.f60326c, (Map) obj);
    }
}
