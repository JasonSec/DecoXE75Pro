package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.content.DialogInterface;

public final /* synthetic */ class m implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DHCPServerConfigFragment f31991a;

    public /* synthetic */ m(DHCPServerConfigFragment dHCPServerConfigFragment) {
        this.f31991a = dHCPServerConfigFragment;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        DHCPServerConfigFragment$subscribeViewModel$3.c(this.f31991a, dialogInterface);
    }
}
