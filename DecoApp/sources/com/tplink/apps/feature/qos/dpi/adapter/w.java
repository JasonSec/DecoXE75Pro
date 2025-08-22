package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.design.list.c;

public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f38370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f38371b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SceneModeAdapterInfo f38372c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f38373d;

    public /* synthetic */ w(y yVar, int i10, SceneModeAdapterInfo sceneModeAdapterInfo, c cVar) {
        this.f38370a = yVar;
        this.f38371b = i10;
        this.f38372c = sceneModeAdapterInfo;
        this.f38373d = cVar;
    }

    public final void onClick(View view) {
        y.l(this.f38370a, this.f38371b, this.f38372c, this.f38373d, view);
    }
}
