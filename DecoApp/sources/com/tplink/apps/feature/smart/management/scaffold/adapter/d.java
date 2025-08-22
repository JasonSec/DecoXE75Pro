package com.tplink.apps.feature.smart.management.scaffold.adapter;

import com.tplink.apps.feature.smart.management.client.bean.AnimatorSceneBean;
import com.tplink.apps.feature.smart.management.scaffold.adapter.f;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f40444a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorSceneBean f40445b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f.a f40446c;

    public /* synthetic */ d(f fVar, AnimatorSceneBean animatorSceneBean, f.a aVar) {
        this.f40444a = fVar;
        this.f40445b = animatorSceneBean;
        this.f40446c = aVar;
    }

    public final void run() {
        this.f40444a.o(this.f40445b, this.f40446c);
    }
}
