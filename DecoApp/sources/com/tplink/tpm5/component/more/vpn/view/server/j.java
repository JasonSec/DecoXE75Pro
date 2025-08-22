package com.tplink.tpm5.component.more.vpn.view.server;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;

public final /* synthetic */ class j implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerActivity f70059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f70060b;

    public /* synthetic */ j(VPNServerActivity vPNServerActivity, VPNServerBean vPNServerBean) {
        this.f70059a = vPNServerActivity;
        this.f70060b = vPNServerBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        VPNServerActivity.a3(this.f70059a, this.f70060b, dialogInterface, i10);
    }
}
