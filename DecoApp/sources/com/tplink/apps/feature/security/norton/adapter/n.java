package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.data.security.norton.model.WirelessType;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NortonSecurityAdapter f39686a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessType f39687b;

    public /* synthetic */ n(NortonSecurityAdapter nortonSecurityAdapter, WirelessType wirelessType) {
        this.f39686a = nortonSecurityAdapter;
        this.f39687b = wirelessType;
    }

    public final void onClick(View view) {
        NortonSecurityAdapter.D(this.f39686a, this.f39687b, view);
    }
}
