package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.feature.security.norton.adapter.NortonTabEntryAdapter;
import p8.d;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f39688a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NortonTabEntryAdapter.c f39689b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NortonTabEntryAdapter f39690c;

    public /* synthetic */ o(d dVar, NortonTabEntryAdapter.c cVar, NortonTabEntryAdapter nortonTabEntryAdapter) {
        this.f39688a = dVar;
        this.f39689b = cVar;
        this.f39690c = nortonTabEntryAdapter;
    }

    public final void onClick(View view) {
        NortonTabEntryAdapter.g(this.f39688a, this.f39689b, this.f39690c, view);
    }
}
