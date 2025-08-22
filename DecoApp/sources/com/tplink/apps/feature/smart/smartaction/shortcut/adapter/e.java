package com.tplink.apps.feature.smart.smartaction.shortcut.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.smartaction.shortcut.adapter.j;
import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f42715a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorSceneBean f42716b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j.a f42717c;

    public /* synthetic */ e(j jVar, AnimatorSceneBean animatorSceneBean, j.a aVar) {
        this.f42715a = jVar;
        this.f42716b = animatorSceneBean;
        this.f42717c = aVar;
    }

    public final void onClick(View view) {
        this.f42715a.l(this.f42716b, this.f42717c, view);
    }
}
