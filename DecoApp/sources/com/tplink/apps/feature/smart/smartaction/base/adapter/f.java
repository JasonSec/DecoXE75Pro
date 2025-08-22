package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.design.list.e;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f42495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f42496b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SelectTriggerActionClientBean f42497c;

    public /* synthetic */ f(h hVar, e eVar, SelectTriggerActionClientBean selectTriggerActionClientBean) {
        this.f42495a = hVar;
        this.f42496b = eVar;
        this.f42497c = selectTriggerActionClientBean;
    }

    public final void onClick(View view) {
        this.f42495a.k(this.f42496b, this.f42497c, view);
    }
}
