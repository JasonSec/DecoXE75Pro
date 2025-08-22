package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f42489a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnableCategoryBean f42490b;

    public /* synthetic */ c(d dVar, EnableCategoryBean enableCategoryBean) {
        this.f42489a = dVar;
        this.f42490b = enableCategoryBean;
    }

    public final void onClick(View view) {
        this.f42489a.f(this.f42490b, view);
    }
}
