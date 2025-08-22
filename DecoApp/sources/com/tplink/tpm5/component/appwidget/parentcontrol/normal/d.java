package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60230a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60231b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60232c;

    public /* synthetic */ d(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60230a = zVar;
        this.f60231b = appWidgetManager;
        this.f60232c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60230a.h0(this.f60231b, this.f60232c, (HomeCareOwnerListResult) obj);
    }
}
