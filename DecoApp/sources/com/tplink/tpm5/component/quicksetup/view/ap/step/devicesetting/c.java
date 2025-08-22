package com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDeviceSettingFragment f76775a;

    public /* synthetic */ c(MeshDeviceSettingFragment meshDeviceSettingFragment) {
        this.f76775a = meshDeviceSettingFragment;
    }

    public final void run() {
        this.f76775a.startPostponedEnterTransition();
    }
}
