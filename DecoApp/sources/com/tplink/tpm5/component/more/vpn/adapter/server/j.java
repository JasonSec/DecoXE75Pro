package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import java.util.List;

public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter f69407a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNServerAdapter.b f69408b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f69409c;

    public /* synthetic */ j(VPNServerAdapter vPNServerAdapter, VPNServerAdapter.b bVar, List list) {
        this.f69407a = vPNServerAdapter;
        this.f69408b = bVar;
        this.f69409c = list;
    }

    public final void onClick(View view) {
        VPNServerAdapter.s(this.f69407a, this.f69408b, this.f69409c, view);
    }
}
