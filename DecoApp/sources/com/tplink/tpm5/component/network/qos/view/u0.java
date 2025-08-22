package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class u0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QoSSettingActivity f74597a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74598b;

    public /* synthetic */ u0(QoSSettingActivity qoSSettingActivity, ClientBean clientBean) {
        this.f74597a = qoSSettingActivity;
        this.f74598b = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74597a.f3(this.f74598b, dialogInterface, i10);
    }
}
