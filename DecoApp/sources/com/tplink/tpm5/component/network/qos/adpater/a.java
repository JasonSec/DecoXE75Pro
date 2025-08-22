package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f74270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSelectAdapter f74271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f74272c;

    public /* synthetic */ a(TPTwoLineItemView tPTwoLineItemView, ClientSelectAdapter clientSelectAdapter, ClientSampleModel clientSampleModel) {
        this.f74270a = tPTwoLineItemView;
        this.f74271b = clientSelectAdapter;
        this.f74272c = clientSampleModel;
    }

    public final void onClick(View view) {
        ClientSelectAdapter.g(this.f74270a, this.f74271b, this.f74272c, view);
    }
}
