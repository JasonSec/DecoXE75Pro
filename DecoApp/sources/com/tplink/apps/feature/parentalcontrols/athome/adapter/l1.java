package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import android.widget.TextView;
import com.tplink.apps.feature.parentalcontrols.athome.bean.e;

public final /* synthetic */ class l1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p1 f35907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f35908b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f35909c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f35910d;

    public /* synthetic */ l1(p1 p1Var, e eVar, TextView textView, int i10) {
        this.f35907a = p1Var;
        this.f35908b = eVar;
        this.f35909c = textView;
        this.f35910d = i10;
    }

    public final void onClick(View view) {
        this.f35907a.j(this.f35908b, this.f35909c, this.f35910d, view);
    }
}
