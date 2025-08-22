package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import g8.x1;

public final /* synthetic */ class t2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsModeFragment f36921a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x1 f36922b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f36923c;

    public /* synthetic */ t2(AtHomeInsightsModeFragment atHomeInsightsModeFragment, x1 x1Var, TPModalBottomSheet tPModalBottomSheet) {
        this.f36921a = atHomeInsightsModeFragment;
        this.f36922b = x1Var;
        this.f36923c = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f36921a.L3(this.f36922b, this.f36923c, view);
    }
}
