package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.content.Intent;
import android.view.View;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallBlockingActivity f68565a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f68566b;

    public /* synthetic */ f(CallBlockingActivity callBlockingActivity, Intent intent) {
        this.f68565a = callBlockingActivity;
        this.f68566b = intent;
    }

    public final void onClick(View view) {
        this.f68565a.C2(this.f68566b, view);
    }
}
