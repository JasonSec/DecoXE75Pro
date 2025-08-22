package com.tplink.apps.feature.ecomode.advanced.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideFeatureFragment;

public final /* synthetic */ class u4 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EcoGuideFeatureFragment.b f30785a;

    public /* synthetic */ u4(EcoGuideFeatureFragment.b bVar) {
        this.f30785a = bVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        EcoModeFeatureSheet.c4(this.f30785a, adapterView, view, i10, j10);
    }
}
