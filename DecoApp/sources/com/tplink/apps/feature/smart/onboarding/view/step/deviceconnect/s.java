package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.content.DialogInterface;

public final /* synthetic */ class s implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MatterBleConnectFragment f41163a;

    public /* synthetic */ s(MatterBleConnectFragment matterBleConnectFragment) {
        this.f41163a = matterBleConnectFragment;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        MatterBleConnectFragment.o2(this.f41163a, dialogInterface);
    }
}
