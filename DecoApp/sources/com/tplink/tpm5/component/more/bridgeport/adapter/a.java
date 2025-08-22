package com.tplink.tpm5.component.more.bridgeport.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f61412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BridgePortBean.PortBean f61413b;

    public /* synthetic */ a(c cVar, BridgePortBean.PortBean portBean) {
        this.f61412a = cVar;
        this.f61413b = portBean;
    }

    public final void onClick(View view) {
        this.f61412a.g(this.f61413b, view);
    }
}
