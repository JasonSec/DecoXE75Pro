package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.o;

public final /* synthetic */ class m implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60261a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60262b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60263c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60264d;

    public /* synthetic */ m(z zVar, RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager) {
        this.f60261a = zVar;
        this.f60262b = remoteViews;
        this.f60263c = map;
        this.f60264d = appWidgetManager;
    }

    public final Object apply(Object obj) {
        return this.f60261a.o0(this.f60262b, this.f60263c, this.f60264d, (Integer) obj);
    }
}
