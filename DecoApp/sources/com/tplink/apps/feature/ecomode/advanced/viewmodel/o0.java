package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import ol.o;

public final /* synthetic */ class o0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PowerModeBean f30924a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EcoModeViewModel f30925b;

    public /* synthetic */ o0(PowerModeBean powerModeBean, EcoModeViewModel ecoModeViewModel) {
        this.f30924a = powerModeBean;
        this.f30925b = ecoModeViewModel;
    }

    public final Object apply(Object obj) {
        return EcoModeViewModel.v4(this.f30924a, this.f30925b, obj);
    }
}
