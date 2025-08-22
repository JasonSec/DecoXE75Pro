package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMClientEditActivity f75947a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75948b;

    public /* synthetic */ d(ParentControlTMClientEditActivity parentControlTMClientEditActivity, ClientBean clientBean) {
        this.f75947a = parentControlTMClientEditActivity;
        this.f75948b = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f75947a.S2(this.f75948b, dialogInterface, i10);
    }
}
