package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import ol.g;

public final /* synthetic */ class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60266a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60267b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60268c;

    public /* synthetic */ o(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60266a = zVar;
        this.f60267b = appWidgetManager;
        this.f60268c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60266a.c0(this.f60267b, this.f60268c, (OwnerListResult) obj);
    }
}
