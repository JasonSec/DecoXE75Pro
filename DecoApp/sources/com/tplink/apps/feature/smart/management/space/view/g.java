package com.tplink.apps.feature.smart.management.space.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;

public final /* synthetic */ class g implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientSpaceActivity f40744a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotLocationBean f40745b;

    public /* synthetic */ g(ClientSpaceActivity clientSpaceActivity, IotLocationBean iotLocationBean) {
        this.f40744a = clientSpaceActivity;
        this.f40745b = iotLocationBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f40744a.F2(this.f40745b, adapterView, view, i10, j10);
    }
}
