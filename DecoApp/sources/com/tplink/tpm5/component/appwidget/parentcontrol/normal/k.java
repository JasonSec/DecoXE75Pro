package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import java.util.Map;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f60249a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppWidgetManager f60250b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteViews f60251c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ HomeCareOwnerListResult f60252d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f60253e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f60254f;

    public /* synthetic */ k(z zVar, AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, Map map, boolean z10) {
        this.f60249a = zVar;
        this.f60250b = appWidgetManager;
        this.f60251c = remoteViews;
        this.f60252d = homeCareOwnerListResult;
        this.f60253e = map;
        this.f60254f = z10;
    }

    public final Object apply(Object obj) {
        return this.f60249a.w0(this.f60250b, this.f60251c, this.f60252d, this.f60253e, this.f60254f, (Integer) obj);
    }
}
