package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraDetectionActivity f54289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f54290b;

    public /* synthetic */ l(CameraDetectionActivity cameraDetectionActivity, boolean z10) {
        this.f54289a = cameraDetectionActivity;
        this.f54290b = z10;
    }

    public final void run() {
        CameraDetectionActivity.J3(this.f54289a, this.f54290b);
    }
}
