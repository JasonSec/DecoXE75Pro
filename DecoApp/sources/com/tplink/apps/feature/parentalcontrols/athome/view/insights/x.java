package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsDetailFragment f36944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f36945b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f36946c;

    public /* synthetic */ x(AtHomeInsightsDetailFragment atHomeInsightsDetailFragment, View view, TPModalBottomSheet tPModalBottomSheet) {
        this.f36944a = atHomeInsightsDetailFragment;
        this.f36945b = view;
        this.f36946c = tPModalBottomSheet;
    }

    public final void run() {
        this.f36944a.l3(this.f36945b, this.f36946c);
    }
}
