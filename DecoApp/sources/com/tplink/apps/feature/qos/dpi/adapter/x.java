package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.feature.qos.dpi.adapter.y;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;

public final /* synthetic */ class x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f38374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f38375b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SceneModeAdapterInfo f38376c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ y.c f38377d;

    public /* synthetic */ x(y yVar, int i10, SceneModeAdapterInfo sceneModeAdapterInfo, y.c cVar) {
        this.f38374a = yVar;
        this.f38375b = i10;
        this.f38376c = sceneModeAdapterInfo;
        this.f38377d = cVar;
    }

    public final void onClick(View view) {
        y.m(this.f38374a, this.f38375b, this.f38376c, this.f38377d, view);
    }
}
