package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;

public final /* synthetic */ class t implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f60672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f60673b;

    public /* synthetic */ t(Activity activity, Intent intent) {
        this.f60672a = activity;
        this.f60673b = intent;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60672a.startActivity(this.f60673b);
    }
}
