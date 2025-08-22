package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.design.list.e;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f42498a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f42499b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SelectTriggerActionClientBean f42500c;

    public /* synthetic */ g(h hVar, e eVar, SelectTriggerActionClientBean selectTriggerActionClientBean) {
        this.f42498a = hVar;
        this.f42499b = eVar;
        this.f42500c = selectTriggerActionClientBean;
    }

    public final void onClick(View view) {
        this.f42498a.l(this.f42499b, this.f42500c, view);
    }
}
