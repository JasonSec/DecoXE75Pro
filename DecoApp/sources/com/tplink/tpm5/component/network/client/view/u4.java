package com.tplink.tpm5.component.network.client.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.List;

public final /* synthetic */ class u4 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientListActivity f72868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f72869b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f72870c;

    public /* synthetic */ u4(ClientListActivity clientListActivity, List list, NetworkDeviceBean networkDeviceBean) {
        this.f72868a = clientListActivity;
        this.f72869b = list;
        this.f72870c = networkDeviceBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f72868a.J3(this.f72869b, this.f72870c, adapterView, view, i10, j10);
    }
}
