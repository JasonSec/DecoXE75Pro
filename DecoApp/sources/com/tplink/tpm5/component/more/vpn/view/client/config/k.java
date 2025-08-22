package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PptpVpnFragment f69578a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f69579b;

    public /* synthetic */ k(PptpVpnFragment pptpVpnFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f69578a = pptpVpnFragment;
        this.f69579b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        PptpVpnFragment.X4(this.f69578a, this.f69579b, view);
    }
}
