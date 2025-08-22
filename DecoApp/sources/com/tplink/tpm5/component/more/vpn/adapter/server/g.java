package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class g implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69400a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f69401b;

    public /* synthetic */ g(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean) {
        this.f69400a = vPNServerAdapter;
        this.f69401b = vPNServerBean;
    }

    public final boolean onLongClick(View view) {
        return VPNServerAdapter.p(this.f69400a, this.f69401b, view);
    }
}
