package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean;

public final /* synthetic */ class d0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j0 f72234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientFingTypeCategoryBean f72235b;

    public /* synthetic */ d0(j0 j0Var, ClientFingTypeCategoryBean clientFingTypeCategoryBean) {
        this.f72234a = j0Var;
        this.f72235b = clientFingTypeCategoryBean;
    }

    public final void onClick(View view) {
        this.f72234a.t(this.f72235b, view);
    }
}
