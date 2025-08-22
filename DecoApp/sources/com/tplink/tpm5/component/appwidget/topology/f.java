package com.tplink.tpm5.component.appwidget.topology;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import ol.g;

public final /* synthetic */ class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60348a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60349b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60350c;

    public /* synthetic */ f(l lVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60348a = lVar;
        this.f60349b = remoteViews;
        this.f60350c = appWidgetManager;
    }

    public final void accept(Object obj) {
        this.f60348a.o0(this.f60349b, this.f60350c, (DataSettingBean) obj);
    }
}
