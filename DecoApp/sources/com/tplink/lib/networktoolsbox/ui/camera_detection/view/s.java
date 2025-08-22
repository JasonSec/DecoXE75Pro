package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f54297a;

    public /* synthetic */ s(TPModalBottomSheet tPModalBottomSheet) {
        this.f54297a = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        CameraManualDetectActivity.i3(this.f54297a, view);
    }
}
