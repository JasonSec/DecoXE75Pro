package com.tplink.apps.feature.smart.smartaction.shortcut.adapter;

import com.tplink.apps.feature.smart.smartaction.shortcut.adapter.j;
import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f42722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j.a f42723b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AnimatorSceneBean f42724c;

    public /* synthetic */ i(j jVar, j.a aVar, AnimatorSceneBean animatorSceneBean) {
        this.f42722a = jVar;
        this.f42723b = aVar;
        this.f42724c = animatorSceneBean;
    }

    public final void run() {
        this.f42722a.p(this.f42723b, this.f42724c);
    }
}
