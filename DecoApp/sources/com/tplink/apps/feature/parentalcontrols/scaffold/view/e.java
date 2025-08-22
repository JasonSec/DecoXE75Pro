package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentalControlAviraScaffoldFragment f38222a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38223b;

    public /* synthetic */ e(ParentalControlAviraScaffoldFragment parentalControlAviraScaffoldFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f38222a = parentalControlAviraScaffoldFragment;
        this.f38223b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38222a.S1(this.f38223b, view);
    }
}
