package com.tplink.tpm5.component.network.qos.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public final /* synthetic */ class y0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QoSSettingActivity f74625a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientBean f74626b;

    public /* synthetic */ y0(QoSSettingActivity qoSSettingActivity, ClientBean clientBean) {
        this.f74625a = qoSSettingActivity;
        this.f74626b = clientBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f74625a.j3(this.f74626b, adapterView, view, i10, j10);
    }
}
