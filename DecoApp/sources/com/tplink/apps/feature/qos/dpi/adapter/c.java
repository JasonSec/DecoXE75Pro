package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f38327a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSelectAdapter f38328b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f38329c;

    public /* synthetic */ c(TPTwoLineItemView tPTwoLineItemView, ClientSelectAdapter clientSelectAdapter, ClientSampleModel clientSampleModel) {
        this.f38327a = tPTwoLineItemView;
        this.f38328b = clientSelectAdapter;
        this.f38329c = clientSampleModel;
    }

    public final void onClick(View view) {
        ClientSelectAdapter.g(this.f38327a, this.f38328b, this.f38329c, view);
    }
}
