package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import java.util.Map;
import ol.o;

public final /* synthetic */ class e implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60233a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60234b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60235c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListObtainResult f60236d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60237e;

    public /* synthetic */ e(z zVar, RemoteViews remoteViews, Map map, OwnerListObtainResult ownerListObtainResult, AppWidgetManager appWidgetManager) {
        this.f60233a = zVar;
        this.f60234b = remoteViews;
        this.f60235c = map;
        this.f60236d = ownerListObtainResult;
        this.f60237e = appWidgetManager;
    }

    public final Object apply(Object obj) {
        return this.f60233a.y0(this.f60234b, this.f60235c, this.f60236d, this.f60237e, (Integer) obj);
    }
}
