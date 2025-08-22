package com.tplink.tpm5.component.appwidget.topology;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60346b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60347c;

    public /* synthetic */ e(l lVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60345a = lVar;
        this.f60346b = remoteViews;
        this.f60347c = appWidgetManager;
    }

    public final void accept(Object obj) {
        this.f60345a.n0(this.f60346b, this.f60347c, (CpeInternetBriefInfoBean) obj);
    }
}
