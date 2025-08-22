package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class z0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QoSSettingActivity f74633a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74634b;

    public /* synthetic */ z0(QoSSettingActivity qoSSettingActivity, ClientBean clientBean) {
        this.f74633a = qoSSettingActivity;
        this.f74634b = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74633a.h3(this.f74634b, dialogInterface, i10);
    }
}
