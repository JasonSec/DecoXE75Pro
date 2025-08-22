package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.view.View;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EcoModeDeviceItem f30292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DevicePowerModeConfigureAdapter f30293b;

    public /* synthetic */ c(EcoModeDeviceItem ecoModeDeviceItem, DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter) {
        this.f30292a = ecoModeDeviceItem;
        this.f30293b = devicePowerModeConfigureAdapter;
    }

    public final void onClick(View view) {
        DevicePowerModeConfigureAdapter.j(this.f30292a, this.f30293b, view);
    }
}
