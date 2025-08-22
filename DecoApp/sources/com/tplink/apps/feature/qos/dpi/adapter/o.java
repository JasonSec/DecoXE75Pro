package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosSceneModifyAdapter f38352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SceneModeAdapterInfo f38353b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f38354c;

    public /* synthetic */ o(DpiQosSceneModifyAdapter dpiQosSceneModifyAdapter, SceneModeAdapterInfo sceneModeAdapterInfo, int i10) {
        this.f38352a = dpiQosSceneModifyAdapter;
        this.f38353b = sceneModeAdapterInfo;
        this.f38354c = i10;
    }

    public final void onClick(View view) {
        DpiQosSceneModifyAdapter.j(this.f38352a, this.f38353b, this.f38354c, view);
    }
}
