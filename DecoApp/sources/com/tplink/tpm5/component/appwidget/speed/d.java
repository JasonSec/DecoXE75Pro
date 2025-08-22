package com.tplink.tpm5.component.appwidget.speed;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f60321a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60322b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60323c;

    public /* synthetic */ d(i iVar, RemoteViews remoteViews, AppWidgetManager appWidgetManager) {
        this.f60321a = iVar;
        this.f60322b = remoteViews;
        this.f60323c = appWidgetManager;
    }

    public final void accept(Object obj) {
        this.f60321a.D(this.f60322b, this.f60323c, (DataSettingBean) obj);
    }
}
