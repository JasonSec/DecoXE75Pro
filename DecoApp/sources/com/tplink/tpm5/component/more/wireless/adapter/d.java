package com.tplink.tpm5.component.more.wireless.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f70926a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessBandCardBean f70927b;

    public /* synthetic */ d(i iVar, WirelessBandCardBean wirelessBandCardBean) {
        this.f70926a = iVar;
        this.f70927b = wirelessBandCardBean;
    }

    public final void onClick(View view) {
        this.f70926a.n(this.f70927b, view);
    }
}
