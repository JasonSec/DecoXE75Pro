package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import android.hardware.camera2.CameraManager;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/hardware/camera2/CameraManager;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class CameraManualDetectViewModel$mCameraManager$2 extends Lambda implements a<CameraManager> {
    final /* synthetic */ CameraManualDetectViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectViewModel$mCameraManager$2(CameraManualDetectViewModel cameraManualDetectViewModel) {
        super(0);
        this.this$0 = cameraManualDetectViewModel;
    }

    @NotNull
    public final CameraManager invoke() {
        Object systemService = this.this$0.getApp().getSystemService(ModuleType.MODULE_TYPE.CAMERA);
        f0.n(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        return (CameraManager) systemService;
    }
}
