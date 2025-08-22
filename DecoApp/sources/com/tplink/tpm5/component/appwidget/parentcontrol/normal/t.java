package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import ol.g;

public final /* synthetic */ class t implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60286a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60287b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60288c;

    public /* synthetic */ t(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60286a = zVar;
        this.f60287b = appWidgetManager;
        this.f60288c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60286a.i0(this.f60287b, this.f60288c, (HomeCareOwnerListResult) obj);
    }
}
