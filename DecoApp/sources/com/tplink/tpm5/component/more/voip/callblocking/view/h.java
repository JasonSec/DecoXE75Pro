package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.content.Intent;
import android.view.View;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallBlockingActivity f68568a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f68569b;

    public /* synthetic */ h(CallBlockingActivity callBlockingActivity, Intent intent) {
        this.f68568a = callBlockingActivity;
        this.f68569b = intent;
    }

    public final void onClick(View view) {
        this.f68568a.D2(this.f68569b, view);
    }
}
