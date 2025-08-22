package com.tplink.tpm5.component.appwidget.guest;

import android.widget.RemoteViews;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;

public final /* synthetic */ class g implements ol.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f60133a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60134b;

    public /* synthetic */ g(l lVar, RemoteViews remoteViews) {
        this.f60133a = lVar;
        this.f60134b = remoteViews;
    }

    public final void accept(Object obj) {
        this.f60133a.F(this.f60134b, (WirelessInfoBean) obj);
    }
}
