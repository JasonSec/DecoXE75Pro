package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.View;
import com.tplink.apps.feature.security.homeshield.adapter.AntivirusHistoryAdapter;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter f39165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter.b f39166b;

    public /* synthetic */ l(AntivirusHistoryAdapter antivirusHistoryAdapter, AntivirusHistoryAdapter.b bVar) {
        this.f39165a = antivirusHistoryAdapter;
        this.f39166b = bVar;
    }

    public final void onClick(View view) {
        this.f39165a.D(this.f39166b, view);
    }
}
