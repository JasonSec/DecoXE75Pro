package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import java.util.List;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69402a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter.b f69403b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f69404c;

    public /* synthetic */ h(VPNServerAdapter vPNServerAdapter, VPNServerAdapter.b bVar, List list) {
        this.f69402a = vPNServerAdapter;
        this.f69403b = bVar;
        this.f69404c = list;
    }

    public final void onClick(View view) {
        VPNServerAdapter.q(this.f69402a, this.f69403b, this.f69404c, view);
    }
}
