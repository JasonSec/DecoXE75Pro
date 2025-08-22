package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerConfigAdapter f69365a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerBean f69366b;

    public /* synthetic */ m(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, ThirdPartyServerBean thirdPartyServerBean) {
        this.f69365a = thirdPartyServerConfigAdapter;
        this.f69366b = thirdPartyServerBean;
    }

    public final void onClick(View view) {
        ThirdPartyServerConfigAdapter.c0(this.f69365a, this.f69366b, view);
    }
}
