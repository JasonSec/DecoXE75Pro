package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60243a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60244b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60245c;

    public /* synthetic */ i(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60243a = zVar;
        this.f60244b = appWidgetManager;
        this.f60245c = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60243a.e0(this.f60244b, this.f60245c, (OwnerListResult) obj);
    }
}
