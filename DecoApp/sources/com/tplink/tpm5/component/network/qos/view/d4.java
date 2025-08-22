package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.widget.CheckBox;

public final /* synthetic */ class d4 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckBox f74487a;

    public /* synthetic */ d4(CheckBox checkBox) {
        this.f74487a = checkBox;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        QosClientSelectFragment.K3(this.f74487a, dialogInterface, i10);
    }
}
