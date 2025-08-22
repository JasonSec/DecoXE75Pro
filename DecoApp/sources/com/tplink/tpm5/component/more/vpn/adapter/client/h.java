package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import gk.qh;
import java.util.List;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerConfigAdapter f69356a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ qh f69357b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f69358c;

    public /* synthetic */ h(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, qh qhVar, List list) {
        this.f69356a = thirdPartyServerConfigAdapter;
        this.f69357b = qhVar;
        this.f69358c = list;
    }

    public final void onClick(View view) {
        ThirdPartyServerConfigAdapter.Y(this.f69356a, this.f69357b, this.f69358c, view);
    }
}
