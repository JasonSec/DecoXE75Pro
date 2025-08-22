package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class z9 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessGuestSettingSupport6GFragment f71669a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f71670b;

    public /* synthetic */ z9(WirelessGuestSettingSupport6GFragment wirelessGuestSettingSupport6GFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f71669a = wirelessGuestSettingSupport6GFragment;
        this.f71670b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f71669a.I2(this.f71670b, view);
    }
}
