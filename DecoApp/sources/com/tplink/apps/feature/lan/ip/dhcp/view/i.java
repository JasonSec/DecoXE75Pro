package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

public final /* synthetic */ class i implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DHCPServerConfigFragment f31986a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f31987b;

    public /* synthetic */ i(DHCPServerConfigFragment dHCPServerConfigFragment, ArrayList arrayList) {
        this.f31986a = dHCPServerConfigFragment;
        this.f31987b = arrayList;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        DHCPServerConfigFragment.d2(this.f31986a, this.f31987b, adapterView, view, i10, j10);
    }
}
