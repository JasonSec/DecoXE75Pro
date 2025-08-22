package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosFrequentlyAppAdapter f38349a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SceneAppMetadata f38350b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DpiQosFrequentlyAppAdapter.ViewHolder f38351c;

    public /* synthetic */ n(DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter, SceneAppMetadata sceneAppMetadata, DpiQosFrequentlyAppAdapter.ViewHolder viewHolder) {
        this.f38349a = dpiQosFrequentlyAppAdapter;
        this.f38350b = sceneAppMetadata;
        this.f38351c = viewHolder;
    }

    public final void onClick(View view) {
        DpiQosFrequentlyAppAdapter.h(this.f38349a, this.f38350b, this.f38351c, view);
    }
}
