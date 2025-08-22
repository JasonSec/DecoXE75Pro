package com.tplink.apps.design.view.flow.template.page;

import android.view.View;
import java.util.Map;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PagerPageFragment f29663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f29664b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f29665c;

    public /* synthetic */ b(PagerPageFragment pagerPageFragment, Map.Entry entry, View view) {
        this.f29663a = pagerPageFragment;
        this.f29664b = entry;
        this.f29665c = view;
    }

    public final void onClick(View view) {
        this.f29663a.r1(this.f29664b, this.f29665c, view);
    }
}
