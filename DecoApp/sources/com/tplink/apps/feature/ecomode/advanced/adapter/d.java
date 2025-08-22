package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.view.View;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EcoDeviceStatusAdapter f30294a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EcoModeDeviceItem f30295b;

    public /* synthetic */ d(EcoDeviceStatusAdapter ecoDeviceStatusAdapter, EcoModeDeviceItem ecoModeDeviceItem) {
        this.f30294a = ecoDeviceStatusAdapter;
        this.f30295b = ecoModeDeviceItem;
    }

    public final void onClick(View view) {
        EcoDeviceStatusAdapter.g(this.f30294a, this.f30295b, view);
    }
}
