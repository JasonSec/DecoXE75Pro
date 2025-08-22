package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import g8.x1;

public final /* synthetic */ class l0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36862a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x1 f36863b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f36864c;

    public /* synthetic */ l0(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, x1 x1Var, TPModalBottomSheet tPModalBottomSheet) {
        this.f36862a = atHomeInsightsDetailFragment;
        this.f36863b = x1Var;
        this.f36864c = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f36862a.Q2(this.f36863b, this.f36864c, view);
    }
}
