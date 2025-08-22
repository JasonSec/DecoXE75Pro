package com.tplink.tpm5.component.more.vpn.view.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.view.server.VPNServerActivity;

public final /* synthetic */ class t implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerActivity f70067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f70068b;

    public /* synthetic */ t(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean) {
        this.f70067a = vPNServerActivity;
        this.f70068b = vPNServerBean;
    }

    public final boolean onLongClick(View view) {
        return VPNServerActivity.b.h(this.f70067a, this.f70068b, view);
    }
}
