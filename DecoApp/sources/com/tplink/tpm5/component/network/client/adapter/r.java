package com.tplink.tpm5.component.network.client.adapter;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.a;

public final /* synthetic */ class r implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f72351a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f72352b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f72353c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClientBean f72354d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f72355e;

    public /* synthetic */ r(t tVar, e eVar, String str, ClientBean clientBean, IotClientBean iotClientBean) {
        this.f72351a = tVar;
        this.f72352b = eVar;
        this.f72353c = str;
        this.f72354d = clientBean;
        this.f72355e = iotClientBean;
    }

    public final Object invoke() {
        return this.f72351a.i(this.f72352b, this.f72353c, this.f72354d, this.f72355e);
    }
}
