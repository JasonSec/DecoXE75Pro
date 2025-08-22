package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;

public final /* synthetic */ class s implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingItem f32658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingFragment f32659b;

    public /* synthetic */ s(IpMacBindingItem ipMacBindingItem, IpMacBindingFragment ipMacBindingFragment) {
        this.f32658a = ipMacBindingItem;
        this.f32659b = ipMacBindingFragment;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        IpMacBindingFragment.T1(this.f32658a, this.f32659b, adapterView, view, i10, j10);
    }
}
