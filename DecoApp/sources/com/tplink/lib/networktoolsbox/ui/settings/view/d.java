package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.content.DialogInterface;

public final /* synthetic */ class d implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommonWebActivity f54625a;

    public /* synthetic */ d(CommonWebActivity commonWebActivity) {
        this.f54625a = commonWebActivity;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        CommonWebActivity.p3(this.f54625a, dialogInterface);
    }
}
