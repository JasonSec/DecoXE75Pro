package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.View;
import com.tplink.apps.feature.security.homeshield.adapter.AntivirusHistoryAdapter;
import n8.a;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter f39143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter.b f39144b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f39145c;

    public /* synthetic */ f(AntivirusHistoryAdapter antivirusHistoryAdapter, AntivirusHistoryAdapter.b bVar, a aVar) {
        this.f39143a = antivirusHistoryAdapter;
        this.f39144b = bVar;
        this.f39145c = aVar;
    }

    public final void onClick(View view) {
        this.f39143a.w(this.f39144b, this.f39145c, view);
    }
}
