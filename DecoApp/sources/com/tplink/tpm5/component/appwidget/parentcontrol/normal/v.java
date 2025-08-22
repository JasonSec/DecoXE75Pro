package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.g;

public final /* synthetic */ class v implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60293b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60294c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60295d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f60296e;

    public /* synthetic */ v(z zVar, RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num) {
        this.f60292a = zVar;
        this.f60293b = remoteViews;
        this.f60294c = map;
        this.f60295d = appWidgetManager;
        this.f60296e = num;
    }

    public final void accept(Object obj) {
        this.f60292a.t0(this.f60293b, this.f60294c, this.f60295d, this.f60296e, (String) obj);
    }
}
