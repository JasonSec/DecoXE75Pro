package com.tplink.apps.feature.smart.smartaction.shortcut.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f42718a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorSceneBean f42719b;

    public /* synthetic */ f(j jVar, AnimatorSceneBean animatorSceneBean) {
        this.f42718a = jVar;
        this.f42719b = animatorSceneBean;
    }

    public final void onClick(View view) {
        this.f42718a.m(this.f42719b, view);
    }
}
