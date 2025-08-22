package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f54287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDetectionActivity f54288b;

    public /* synthetic */ k(AppBarLayout appBarLayout, CameraDetectionActivity cameraDetectionActivity) {
        this.f54287a = appBarLayout;
        this.f54288b = cameraDetectionActivity;
    }

    public final void run() {
        CameraDetectionActivity.T3(this.f54287a, this.f54288b);
    }
}
