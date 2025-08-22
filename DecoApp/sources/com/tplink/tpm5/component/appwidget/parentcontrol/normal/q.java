package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import java.util.Map;
import ol.o;

public final /* synthetic */ class q implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60274a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60275b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60276c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListResult f60277d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60278e;

    public /* synthetic */ q(z zVar, RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager) {
        this.f60274a = zVar;
        this.f60275b = remoteViews;
        this.f60276c = map;
        this.f60277d = ownerListResult;
        this.f60278e = appWidgetManager;
    }

    public final Object apply(Object obj) {
        return this.f60274a.s0(this.f60275b, this.f60276c, this.f60277d, this.f60278e, (Integer) obj);
    }
}
