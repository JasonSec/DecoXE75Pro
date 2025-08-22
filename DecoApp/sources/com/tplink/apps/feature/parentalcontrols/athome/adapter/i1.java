package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class i1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlFamilyProfileAdapter f35855a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f35856b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f35857c;

    public /* synthetic */ i1(ParentControlFamilyProfileAdapter parentControlFamilyProfileAdapter, TPTwoLineItemView tPTwoLineItemView, ClientSampleModel clientSampleModel) {
        this.f35855a = parentControlFamilyProfileAdapter;
        this.f35856b = tPTwoLineItemView;
        this.f35857c = clientSampleModel;
    }

    public final void onClick(View view) {
        this.f35855a.k(this.f35856b, this.f35857c, view);
    }
}
