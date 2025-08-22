package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import com.tplink.cloud.bean.update.result.AppVersionResult;

public final /* synthetic */ class o2 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f60861a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppVersionResult f60862b;

    public /* synthetic */ o2(MainActivity mainActivity, AppVersionResult appVersionResult) {
        this.f60861a = mainActivity;
        this.f60862b = appVersionResult;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60861a.W3(this.f60862b, dialogInterface);
    }
}
