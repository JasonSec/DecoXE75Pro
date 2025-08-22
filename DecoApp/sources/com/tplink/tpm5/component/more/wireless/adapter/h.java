package com.tplink.tpm5.component.more.wireless.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f70935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessBandCardBean f70936b;

    public /* synthetic */ h(i iVar, WirelessBandCardBean wirelessBandCardBean) {
        this.f70935a = iVar;
        this.f70936b = wirelessBandCardBean;
    }

    public final void onClick(View view) {
        this.f70935a.m(this.f70936b, view);
    }
}
