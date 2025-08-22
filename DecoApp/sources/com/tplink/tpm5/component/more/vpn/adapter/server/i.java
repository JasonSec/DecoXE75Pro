package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69405a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f69406b;

    public /* synthetic */ i(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean) {
        this.f69405a = vPNServerAdapter;
        this.f69406b = vPNServerBean;
    }

    public final void onClick(View view) {
        VPNServerAdapter.v(this.f69405a, this.f69406b, view);
    }
}
