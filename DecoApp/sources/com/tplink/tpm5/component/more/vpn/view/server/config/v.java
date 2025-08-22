package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OpenVPNServerFragment f69944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f69945b;

    public /* synthetic */ v(OpenVPNServerFragment openVPNServerFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f69944a = openVPNServerFragment;
        this.f69945b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        OpenVPNServerFragment.O4(this.f69944a, this.f69945b, view);
    }
}
