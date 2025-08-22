package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerListAdapter f69348a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f69349b;

    public /* synthetic */ d(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean) {
        this.f69348a = serverListAdapter;
        this.f69349b = serverSettingBean;
    }

    public final void onClick(View view) {
        ServerListAdapter.k(this.f69348a, this.f69349b, view);
    }
}
