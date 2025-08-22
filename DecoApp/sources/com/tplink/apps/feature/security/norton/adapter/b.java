package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import p8.a;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacLookupHistoryAdapter f39668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f39669b;

    public /* synthetic */ b(MacLookupHistoryAdapter macLookupHistoryAdapter, a aVar) {
        this.f39668a = macLookupHistoryAdapter;
        this.f39669b = aVar;
    }

    public final boolean onLongClick(View view) {
        return MacLookupHistoryAdapter.q(this.f39668a, this.f39669b, view);
    }
}
