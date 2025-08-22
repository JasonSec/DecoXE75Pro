package com.tplink.apps.feature.iptv.wan.adapter;

import android.view.View;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f31871a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f31872b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortItem f31873c;

    public /* synthetic */ d(TPTwoLineItemView tPTwoLineItemView, e eVar, PortItem portItem) {
        this.f31871a = tPTwoLineItemView;
        this.f31872b = eVar;
        this.f31873c = portItem;
    }

    public final void onClick(View view) {
        e.i(this.f31871a, this.f31872b, this.f31873c, view);
    }
}
