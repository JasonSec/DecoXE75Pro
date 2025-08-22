package com.tplink.tpm5.component.more.vpn.view.server;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;

public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerActivity f70055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70056b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f70057c;

    public /* synthetic */ g(VPNServerActivity vPNServerActivity, String str, ClientBean clientBean) {
        this.f70055a = vPNServerActivity;
        this.f70056b = str;
        this.f70057c = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        VPNServerActivity.T2(this.f70055a, this.f70056b, this.f70057c, dialogInterface, i10);
    }
}
