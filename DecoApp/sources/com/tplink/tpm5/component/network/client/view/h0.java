package com.tplink.tpm5.component.network.client.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class h0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessModeActivity f72735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f72736b;

    public /* synthetic */ h0(ClientAccessModeActivity clientAccessModeActivity, TPModalBottomSheet tPModalBottomSheet) {
        this.f72735a = clientAccessModeActivity;
        this.f72736b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f72735a.J2(this.f72736b, view);
    }
}
