package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import ol.g;

public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f60370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60371b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60372c;

    public /* synthetic */ b(j jVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60370a = jVar;
        this.f60371b = appWidgetManager;
        this.f60372c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60370a.x(this.f60371b, this.f60372c, (VPNClientInfoBean) obj);
    }
}
