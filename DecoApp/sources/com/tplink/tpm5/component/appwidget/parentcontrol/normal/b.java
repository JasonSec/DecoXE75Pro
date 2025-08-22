package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60225a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60226b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60227c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60228d;

    public /* synthetic */ b(z zVar, RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager) {
        this.f60225a = zVar;
        this.f60226b = remoteViews;
        this.f60227c = map;
        this.f60228d = appWidgetManager;
    }

    public final Object apply(Object obj) {
        return this.f60225a.u0(this.f60226b, this.f60227c, this.f60228d, (Integer) obj);
    }
}
