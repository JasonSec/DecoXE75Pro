package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class q2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsModeFragment f36899a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f36900b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f36901c;

    public /* synthetic */ q2(AtHomeInsightsModeFragment atHomeInsightsModeFragment, View view, TPModalBottomSheet tPModalBottomSheet) {
        this.f36899a = atHomeInsightsModeFragment;
        this.f36900b = view;
        this.f36901c = tPModalBottomSheet;
    }

    public final void run() {
        this.f36899a.C4(this.f36900b, this.f36901c);
    }
}
