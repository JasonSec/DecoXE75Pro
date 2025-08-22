package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import java.util.Map;
import ol.g;

public final /* synthetic */ class x implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60303a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60304b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60305c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60306d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f60307e;

    public /* synthetic */ x(z zVar, RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num) {
        this.f60303a = zVar;
        this.f60304b = remoteViews;
        this.f60305c = map;
        this.f60306d = appWidgetManager;
        this.f60307e = num;
    }

    public final void accept(Object obj) {
        this.f60303a.n0(this.f60304b, this.f60305c, this.f60306d, this.f60307e, (String) obj);
    }
}
