package com.tplink.tpm5.component.network.device.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class o5 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f73655a;

    public /* synthetic */ o5(TPModalBottomSheet tPModalBottomSheet) {
        this.f73655a = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        DeviceStatusFragment.O1(this.f73655a, view);
    }
}
