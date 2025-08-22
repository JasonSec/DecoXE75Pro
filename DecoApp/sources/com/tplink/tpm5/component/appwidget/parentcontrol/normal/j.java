package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import ol.g;

public final /* synthetic */ class j implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60247b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60248c;

    public /* synthetic */ j(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60246a = zVar;
        this.f60247b = appWidgetManager;
        this.f60248c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60246a.f0(this.f60247b, this.f60248c, (ProfileElapsedTimeInfo) obj);
    }
}
