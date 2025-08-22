package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import com.tplink.cloud.bean.update.result.AppVersionResult;

public final /* synthetic */ class q2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f60873a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppVersionResult f60874b;

    public /* synthetic */ q2(MainActivity mainActivity, AppVersionResult appVersionResult) {
        this.f60873a = mainActivity;
        this.f60874b = appVersionResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f60873a.Y3(this.f60874b, dialogInterface, i10);
    }
}
