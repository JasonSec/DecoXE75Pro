package com.tplink.apps.feature.ecomode.advanced.view;

import android.view.View;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeChooseFragment;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f30686a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EcoGuidePowerModeChooseFragment f30687b;

    public /* synthetic */ s0(View view, EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
        this.f30686a = view;
        this.f30687b = ecoGuidePowerModeChooseFragment;
    }

    public final void run() {
        EcoGuidePowerModeChooseFragment.d.b(this.f30686a, this.f30687b);
    }
}
