package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import java.util.Map;
import ol.c;

public final /* synthetic */ class r implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60279a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60280b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60281c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListResult f60282d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60283e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f60284f;

    public /* synthetic */ r(z zVar, RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num) {
        this.f60279a = zVar;
        this.f60280b = remoteViews;
        this.f60281c = map;
        this.f60282d = ownerListResult;
        this.f60283e = appWidgetManager;
        this.f60284f = num;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f60279a.p0(this.f60280b, this.f60281c, this.f60282d, this.f60283e, this.f60284f, (String) obj, (Boolean) obj2);
    }
}
