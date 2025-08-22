package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class CameraDetectionActivity$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ CameraDetectionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionActivity$subscribeToViewModel$1(CameraDetectionActivity cameraDetectionActivity) {
        super(1);
        this.this$0 = cameraDetectionActivity;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            CameraDetectionActivity.k3(this.this$0).f66292m.A();
            CameraDetectionActivity.k3(this.this$0).f66293n.setVisibility(0);
            CameraDetectionActivity.k3(this.this$0).A.setVisibility(4);
            return;
        }
        CameraDetectionActivity.k3(this.this$0).f66292m.n();
        CameraDetectionActivity.k3(this.this$0).f66293n.setVisibility(4);
        CameraDetectionActivity.k3(this.this$0).A.setVisibility(0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
