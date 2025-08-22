package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerListAdapter f69352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f69353b;

    public /* synthetic */ f(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean) {
        this.f69352a = serverListAdapter;
        this.f69353b = serverSettingBean;
    }

    public final void onClick(View view) {
        ServerListAdapter.m(this.f69352a, this.f69353b, view);
    }
}
