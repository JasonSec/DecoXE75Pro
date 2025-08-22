package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;

public final /* synthetic */ class e implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerListAdapter f69350a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f69351b;

    public /* synthetic */ e(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean) {
        this.f69350a = serverListAdapter;
        this.f69351b = serverSettingBean;
    }

    public final boolean onLongClick(View view) {
        return ServerListAdapter.l(this.f69350a, this.f69351b, view);
    }
}
