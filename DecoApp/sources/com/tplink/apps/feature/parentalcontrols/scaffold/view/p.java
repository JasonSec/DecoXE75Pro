package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentalControlAviraScaffoldFragment f38233a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38234b;

    public /* synthetic */ p(ParentalControlAviraScaffoldFragment parentalControlAviraScaffoldFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f38233a = parentalControlAviraScaffoldFragment;
        this.f38234b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38233a.R1(this.f38234b, view);
    }
}
