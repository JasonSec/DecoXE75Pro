package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraDevicesItem f54280a;

    public /* synthetic */ e(CameraDevicesItem cameraDevicesItem) {
        this.f54280a = cameraDevicesItem;
    }

    public final void onClick(View view) {
        CameraDetectionActivity.c4(this.f54280a, view);
    }
}
