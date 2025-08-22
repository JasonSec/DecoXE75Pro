package com.tplink.tpm5.component.network.device.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class q5 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceStatusFragment f73672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f73673b;

    public /* synthetic */ q5(DeviceStatusFragment deviceStatusFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f73672a = deviceStatusFragment;
        this.f73673b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f73672a.Q1(this.f73673b, view);
    }
}
