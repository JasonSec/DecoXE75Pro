package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerConfigAdapter f69363a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerBean f69364b;

    public /* synthetic */ l(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, ThirdPartyServerBean thirdPartyServerBean) {
        this.f69363a = thirdPartyServerConfigAdapter;
        this.f69364b = thirdPartyServerBean;
    }

    public final void onClick(View view) {
        ThirdPartyServerConfigAdapter.b0(this.f69363a, this.f69364b, view);
    }
}
