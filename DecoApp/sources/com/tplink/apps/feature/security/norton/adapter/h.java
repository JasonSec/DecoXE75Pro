package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.data.security.norton.model.WirelessType;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NortonSecurityAdapter f39679a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessType f39680b;

    public /* synthetic */ h(NortonSecurityAdapter nortonSecurityAdapter, WirelessType wirelessType) {
        this.f39679a = nortonSecurityAdapter;
        this.f39680b = wirelessType;
    }

    public final void onClick(View view) {
        NortonSecurityAdapter.F(this.f39679a, this.f39680b, view);
    }
}
