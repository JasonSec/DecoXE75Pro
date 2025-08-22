package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;

public final /* synthetic */ class y4 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientListActivity f72906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f72907b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72908c;

    public /* synthetic */ y4(ClientListActivity clientListActivity, boolean z10, NetworkDeviceBean networkDeviceBean) {
        this.f72906a = clientListActivity;
        this.f72907b = z10;
        this.f72908c = networkDeviceBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72906a.Q3(this.f72907b, this.f72908c, dialogInterface, i10);
    }
}
