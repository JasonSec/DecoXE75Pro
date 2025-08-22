package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import java.util.Map;
import ol.c;

public final /* synthetic */ class l implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60255a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60256b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60257c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListResult f60258d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60259e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f60260f;

    public /* synthetic */ l(z zVar, RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num) {
        this.f60255a = zVar;
        this.f60256b = remoteViews;
        this.f60257c = map;
        this.f60258d = ownerListResult;
        this.f60259e = appWidgetManager;
        this.f60260f = num;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f60255a.r0(this.f60256b, this.f60257c, this.f60258d, this.f60259e, this.f60260f, (String) obj, (Boolean) obj2);
    }
}
