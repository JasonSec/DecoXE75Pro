package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;

public final /* synthetic */ class g implements ol.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60239a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60240b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60241c;

    public /* synthetic */ g(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60239a = zVar;
        this.f60240b = appWidgetManager;
        this.f60241c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60239a.m0(this.f60240b, this.f60241c, (OwnerListObtainResult) obj);
    }
}
