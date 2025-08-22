package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.data.security.norton.model.NetworkPsw;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NortonRiskPswIndicatorAdapter f39674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkPsw f39675b;

    public /* synthetic */ d(NortonRiskPswIndicatorAdapter nortonRiskPswIndicatorAdapter, NetworkPsw networkPsw) {
        this.f39674a = nortonRiskPswIndicatorAdapter;
        this.f39675b = networkPsw;
    }

    public final void onClick(View view) {
        NortonRiskPswIndicatorAdapter.h(this.f39674a, this.f39675b, view);
    }
}
