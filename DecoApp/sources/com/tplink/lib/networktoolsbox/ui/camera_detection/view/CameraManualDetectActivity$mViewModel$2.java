package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraManualDetectViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraManualDetectViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraManualDetectViewModel;"}, k = 3, mv = {1, 7, 1})
final class CameraManualDetectActivity$mViewModel$2 extends Lambda implements a<CameraManualDetectViewModel> {
    final /* synthetic */ CameraManualDetectActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectActivity$mViewModel$2(CameraManualDetectActivity cameraManualDetectActivity) {
        super(0);
        this.this$0 = cameraManualDetectActivity;
    }

    @NotNull
    /* renamed from: a */
    public final CameraManualDetectViewModel invoke() {
        return (CameraManualDetectViewModel) new w0(this.this$0).a(CameraManualDetectViewModel.class);
    }
}
