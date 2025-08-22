package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;

public final /* synthetic */ class h4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChannelWidthSwitchActivity f71365a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessBandwidthSwitchBean f71366b;

    public /* synthetic */ h4(ChannelWidthSwitchActivity channelWidthSwitchActivity, WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.f71365a = channelWidthSwitchActivity;
        this.f71366b = wirelessBandwidthSwitchBean;
    }

    public final void onClick(View view) {
        this.f71365a.Y2(this.f71366b, view);
    }
}
