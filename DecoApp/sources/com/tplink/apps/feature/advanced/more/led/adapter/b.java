package com.tplink.apps.feature.advanced.more.led.adapter;

import android.view.View;
import com.tplink.design.list.TPListItemView;
import gm.l;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPListItemView f30033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f30034b;

    public /* synthetic */ b(TPListItemView tPListItemView, l lVar) {
        this.f30033a = tPListItemView;
        this.f30034b = lVar;
    }

    public final void onClick(View view) {
        LEDControlAdapter.s(this.f30033a, this.f30034b, view);
    }
}
