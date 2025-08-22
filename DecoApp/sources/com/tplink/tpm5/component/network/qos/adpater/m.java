package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f74313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f74314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SelectClientBean f74315c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74316d;

    public /* synthetic */ m(o oVar, e eVar, SelectClientBean selectClientBean, ClientBean clientBean) {
        this.f74313a = oVar;
        this.f74314b = eVar;
        this.f74315c = selectClientBean;
        this.f74316d = clientBean;
    }

    public final void onClick(View view) {
        this.f74313a.g(this.f74314b, this.f74315c, this.f74316d, view);
    }
}
