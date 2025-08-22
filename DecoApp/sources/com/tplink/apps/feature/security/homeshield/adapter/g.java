package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.View;
import com.tplink.apps.feature.security.homeshield.adapter.AntivirusHistoryAdapter;
import n8.a;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter f39147a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusHistoryAdapter.b f39148b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f39149c;

    public /* synthetic */ g(AntivirusHistoryAdapter antivirusHistoryAdapter, AntivirusHistoryAdapter.b bVar, a aVar) {
        this.f39147a = antivirusHistoryAdapter;
        this.f39148b = bVar;
        this.f39149c = aVar;
    }

    public final void onClick(View view) {
        this.f39147a.x(this.f39148b, this.f39149c, view);
    }
}
