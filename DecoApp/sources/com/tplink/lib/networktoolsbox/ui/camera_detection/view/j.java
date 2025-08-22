package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;

public final /* synthetic */ class j implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraDetectionActivity f54285a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevicesItem f54286b;

    public /* synthetic */ j(CameraDetectionActivity cameraDetectionActivity, CameraDevicesItem cameraDevicesItem) {
        this.f54285a = cameraDetectionActivity;
        this.f54286b = cameraDevicesItem;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        CameraDetectionActivity.b4(this.f54285a, this.f54286b, tPModalBottomSheet, view);
    }
}
