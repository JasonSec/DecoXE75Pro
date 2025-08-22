package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import android.media.ImageReader;

public final /* synthetic */ class c implements ImageReader.OnImageAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraManualDetectViewModel f54300a;

    public /* synthetic */ c(CameraManualDetectViewModel cameraManualDetectViewModel) {
        this.f54300a = cameraManualDetectViewModel;
    }

    public final void onImageAvailable(ImageReader imageReader) {
        CameraManualDetectViewModel.initImageReader$lambda$1(this.f54300a, imageReader);
    }
}
