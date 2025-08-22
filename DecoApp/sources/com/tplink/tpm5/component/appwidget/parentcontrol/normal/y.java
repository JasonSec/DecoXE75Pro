package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import java.util.Map;
import ol.c;

public final /* synthetic */ class y implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60308a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60309b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60310c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerListResult f60311d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f60312e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f60313f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f60314g;

    public /* synthetic */ y(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, Map map, Integer num, boolean z10) {
        this.f60308a = zVar;
        this.f60309b = appWidgetManager;
        this.f60310c = remoteViews;
        this.f60311d = homeCareOwnerListResult;
        this.f60312e = map;
        this.f60313f = num;
        this.f60314g = z10;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f60308a.v0(this.f60309b, this.f60310c, this.f60311d, this.f60312e, this.f60313f, this.f60314g, (String) obj, (Boolean) obj2);
    }
}
