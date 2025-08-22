package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;)V"}, k = 3, mv = {1, 7, 1})
final class CameraDetectionActivity$initView$1 extends Lambda implements l<CameraDevicesItem, d1> {
    final /* synthetic */ CameraDetectionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionActivity$initView$1(CameraDetectionActivity cameraDetectionActivity) {
        super(1);
        this.this$0 = cameraDetectionActivity;
    }

    public final void a(@NotNull CameraDevicesItem cameraDevicesItem) {
        f0.p(cameraDevicesItem, "it");
        this.this$0.a4(cameraDevicesItem);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((CameraDevicesItem) obj);
        return d1.f92397a;
    }
}
