package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;

public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f40478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40479b;

    public /* synthetic */ s(w wVar, IotClientBean iotClientBean) {
        this.f40478a = wVar;
        this.f40479b = iotClientBean;
    }

    public final void onClick(View view) {
        this.f40478a.G(this.f40479b, view);
    }
}
