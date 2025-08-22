package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerManageActivity f69655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f69656b;

    public /* synthetic */ l(ServerManageActivity serverManageActivity, ServerSettingBean serverSettingBean) {
        this.f69655a = serverManageActivity;
        this.f69656b = serverSettingBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        ServerManageActivity.K2(this.f69655a, this.f69656b, dialogInterface, i10);
    }
}
