package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosFrequentlyAppAdapter f38346a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SceneAppMetadata f38347b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DpiQosFrequentlyAppAdapter.ViewHolder f38348c;

    public /* synthetic */ m(DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter, SceneAppMetadata sceneAppMetadata, DpiQosFrequentlyAppAdapter.ViewHolder viewHolder) {
        this.f38346a = dpiQosFrequentlyAppAdapter;
        this.f38347b = sceneAppMetadata;
        this.f38348c = viewHolder;
    }

    public final void onClick(View view) {
        DpiQosFrequentlyAppAdapter.g(this.f38346a, this.f38347b, this.f38348c, view);
    }
}
