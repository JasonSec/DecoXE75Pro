package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CameraDetectionActivity$observeWiFiChange$2 extends Lambda implements a<d1> {
    final /* synthetic */ CameraDetectionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionActivity$observeWiFiChange$2(CameraDetectionActivity cameraDetectionActivity) {
        super(0);
        this.this$0 = cameraDetectionActivity;
    }

    public final void invoke() {
        if (this.this$0.V2) {
            this.this$0.g4(true);
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            CoordinatorLayout b10 = CameraDetectionActivity.k3(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = this.this$0.getString(c.r.tools_wifi_change_rescan);
            f0.o(string, "getString(R.string.tools_wifi_change_rescan)");
            TPSnackBar.Companion.d(companion, b10, string, (l) null, 4, (Object) null);
            return;
        }
        this.this$0.V2 = true;
    }
}
