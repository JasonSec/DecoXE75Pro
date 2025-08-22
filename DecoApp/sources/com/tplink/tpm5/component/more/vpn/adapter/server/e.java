package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f69397b;

    public /* synthetic */ e(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean) {
        this.f69396a = vPNServerAdapter;
        this.f69397b = vPNServerBean;
    }

    public final void onClick(View view) {
        VPNServerAdapter.n(this.f69396a, this.f69397b, view);
    }
}
