package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69398a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f69399b;

    public /* synthetic */ f(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean) {
        this.f69398a = vPNServerAdapter;
        this.f69399b = vPNServerBean;
    }

    public final void onClick(View view) {
        VPNServerAdapter.o(this.f69398a, this.f69399b, view);
    }
}
