package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.a;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f75718a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f75719b;

    public /* synthetic */ k(e eVar, ClientBean clientBean) {
        this.f75718a = eVar;
        this.f75719b = clientBean;
    }

    public final Object invoke() {
        return g.s(this.f75718a.T().getTitle().getText().toString(), this.f75718a.T().getContext().getString(R.string.mp_report_mac_address, new Object[]{this.f75719b.getMac().replace("-", "")}));
    }
}
