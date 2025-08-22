package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import com.tplink.cloud.bean.update.result.AppVersionResult;

public final /* synthetic */ class p2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f60867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppVersionResult f60868b;

    public /* synthetic */ p2(MainActivity mainActivity, AppVersionResult appVersionResult) {
        this.f60867a = mainActivity;
        this.f60868b = appVersionResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f60867a.X3(this.f60868b, dialogInterface, i10);
    }
}
