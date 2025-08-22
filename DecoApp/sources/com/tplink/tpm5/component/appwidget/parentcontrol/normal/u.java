package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import ol.g;

public final /* synthetic */ class u implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60290b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60291c;

    public /* synthetic */ u(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60289a = zVar;
        this.f60290b = appWidgetManager;
        this.f60291c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60289a.j0(this.f60290b, this.f60291c, (ProfileElapsedTimeInfo) obj);
    }
}
