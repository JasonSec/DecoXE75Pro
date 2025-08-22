package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.DialogInterface;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMClientEditActivity f75949a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75950b;

    public /* synthetic */ e(ParentControlTMClientEditActivity parentControlTMClientEditActivity, ClientBean clientBean) {
        this.f75949a = parentControlTMClientEditActivity;
        this.f75950b = clientBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f75949a.T2(this.f75950b, dialogInterface, i10);
    }
}
