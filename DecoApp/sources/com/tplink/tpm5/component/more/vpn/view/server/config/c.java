package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L2TPVPNServerFragment f69885a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f69886b;

    public /* synthetic */ c(L2TPVPNServerFragment l2TPVPNServerFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f69885a = l2TPVPNServerFragment;
        this.f69886b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        L2TPVPNServerFragment.x4(this.f69885a, this.f69886b, view);
    }
}
