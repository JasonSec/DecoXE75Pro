package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import java.util.Map;
import ol.c;

public final /* synthetic */ class w implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60297a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60298b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f60299c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerListObtainResult f60300d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60301e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f60302f;

    public /* synthetic */ w(z zVar, RemoteViews remoteViews, Map map, OwnerListObtainResult ownerListObtainResult, AppWidgetManager appWidgetManager, Integer num) {
        this.f60297a = zVar;
        this.f60298b = remoteViews;
        this.f60299c = map;
        this.f60300d = ownerListObtainResult;
        this.f60301e = appWidgetManager;
        this.f60302f = num;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f60297a.x0(this.f60298b, this.f60299c, this.f60300d, this.f60301e, this.f60302f, (String) obj, (Boolean) obj2);
    }
}
