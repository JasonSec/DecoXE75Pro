package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import java.util.Map;
import ol.o;

public final /* synthetic */ class p implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60269a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60270b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60271c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListResult f60272d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60273e;

    public /* synthetic */ p(z zVar, RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager) {
        this.f60269a = zVar;
        this.f60270b = remoteViews;
        this.f60271c = map;
        this.f60272d = ownerListResult;
        this.f60273e = appWidgetManager;
    }

    public final Object apply(Object obj) {
        return this.f60269a.q0(this.f60270b, this.f60271c, this.f60272d, this.f60273e, (Integer) obj);
    }
}
