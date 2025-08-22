package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.View;
import com.tplink.apps.feature.smart.management.client.bean.AnimatorSceneBean;
import com.tplink.apps.feature.smart.management.scaffold.adapter.f;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f40440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorSceneBean f40441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f.a f40442c;

    public /* synthetic */ b(f fVar, AnimatorSceneBean animatorSceneBean, f.a aVar) {
        this.f40440a = fVar;
        this.f40441b = animatorSceneBean;
        this.f40442c = aVar;
    }

    public final void onClick(View view) {
        this.f40440a.m(this.f40441b, this.f40442c, view);
    }
}
