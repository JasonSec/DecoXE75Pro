package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.view.View;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gk.sh;
import ub.b;

public final /* synthetic */ class g implements b.C0423b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerConfigAdapter f69354a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ sh f69355b;

    public /* synthetic */ g(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, sh shVar) {
        this.f69354a = thirdPartyServerConfigAdapter;
        this.f69355b = shVar;
    }

    public final void a(View view, Object obj) {
        ThirdPartyServerConfigAdapter.R(this.f69354a, this.f69355b, view, (ThirdPartyServerBean) obj);
    }
}
