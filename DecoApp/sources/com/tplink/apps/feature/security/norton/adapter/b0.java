package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import p8.f;

public final /* synthetic */ class b0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookUpHistoryAdapter f39670a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f39671b;

    public /* synthetic */ b0(PublicIpLookUpHistoryAdapter publicIpLookUpHistoryAdapter, f fVar) {
        this.f39670a = publicIpLookUpHistoryAdapter;
        this.f39671b = fVar;
    }

    public final boolean onLongClick(View view) {
        return PublicIpLookUpHistoryAdapter.q(this.f39670a, this.f39671b, view);
    }
}
