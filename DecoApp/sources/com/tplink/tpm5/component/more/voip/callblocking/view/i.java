package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.content.Intent;
import android.view.View;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallBlockingActivity f68570a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f68571b;

    public /* synthetic */ i(CallBlockingActivity callBlockingActivity, Intent intent) {
        this.f68570a = callBlockingActivity;
        this.f68571b = intent;
    }

    public final void onClick(View view) {
        this.f68570a.F2(this.f68571b, view);
    }
}
