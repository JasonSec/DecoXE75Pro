package com.tplink.tpm5.component.more.vpn.view.server;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerActivity f70061a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f70062b;

    public /* synthetic */ l(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean) {
        this.f70061a = vPNServerActivity;
        this.f70062b = vPNServerBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        VPNServerActivity.b3(this.f70061a, this.f70062b, dialogInterface, i10);
    }
}
