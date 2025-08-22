package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;

public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f69652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerManageActivity f69653b;

    public /* synthetic */ i(ServerSettingBean serverSettingBean, ServerManageActivity serverManageActivity) {
        this.f69652a = serverSettingBean;
        this.f69653b = serverManageActivity;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        ServerManageActivity.J2(this.f69652a, this.f69653b, dialogInterface, i10);
    }
}
