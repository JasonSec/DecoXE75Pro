package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraDevicesItem f54281a;

    public /* synthetic */ f(CameraDevicesItem cameraDevicesItem) {
        this.f54281a = cameraDevicesItem;
    }

    public final void onClick(View view) {
        CameraDetectionActivity.d4(this.f54281a, view);
    }
}
