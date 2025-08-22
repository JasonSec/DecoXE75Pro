package com.tplink.tpm5.component.network.client.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;

public final /* synthetic */ class h4 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientListActivity f72741a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72742b;

    public /* synthetic */ h4(ClientListActivity clientListActivity, NetworkDeviceBean networkDeviceBean) {
        this.f72741a = clientListActivity;
        this.f72742b = networkDeviceBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f72741a.K3(this.f72742b, adapterView, view, i10, j10);
    }
}
