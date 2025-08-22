package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.client.adapter.y0;
import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;

public final /* synthetic */ class r0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0 f72356a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientCategoryBean f72357b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ y0.f f72358c;

    public /* synthetic */ r0(y0 y0Var, ClientCategoryBean clientCategoryBean, y0.f fVar) {
        this.f72356a = y0Var;
        this.f72357b = clientCategoryBean;
        this.f72358c = fVar;
    }

    public final void onClick(View view) {
        this.f72356a.D(this.f72357b, this.f72358c, view);
    }
}
