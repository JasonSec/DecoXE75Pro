package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class j1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69910a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f69911b;

    public /* synthetic */ j1(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f69910a = wireGuardVPNBaseFragment;
        this.f69911b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        WireGuardVPNBaseFragment.V5(this.f69910a, this.f69911b, view);
    }
}
