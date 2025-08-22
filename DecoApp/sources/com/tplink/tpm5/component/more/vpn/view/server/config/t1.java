package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.content.DialogInterface;

public final /* synthetic */ class t1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNBaseFragment f69939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f69940b;

    public /* synthetic */ t1(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, String str) {
        this.f69939a = wireGuardVPNBaseFragment;
        this.f69940b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        WireGuardVPNBaseFragment.a6(this.f69939a, this.f69940b, dialogInterface, i10);
    }
}
