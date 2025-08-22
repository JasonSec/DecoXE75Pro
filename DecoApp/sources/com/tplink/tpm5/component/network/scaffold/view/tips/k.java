package com.tplink.tpm5.component.network.scaffold.view.tips;

import android.view.View;
import androidx.activity.result.g;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class k implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GatewayDisconnectTipSheet f74986a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f74987b;

    public /* synthetic */ k(GatewayDisconnectTipSheet gatewayDisconnectTipSheet, g gVar) {
        this.f74986a = gatewayDisconnectTipSheet;
        this.f74987b = gVar;
    }

    public final void onClick(View view) {
        this.f74986a.H3(this.f74987b, view);
    }
}
