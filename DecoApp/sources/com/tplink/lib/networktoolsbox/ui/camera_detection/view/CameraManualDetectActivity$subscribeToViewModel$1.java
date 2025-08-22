package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.tplink.lib.networktoolsbox.c;
import gm.l;
import ic.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class CameraManualDetectActivity$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ CameraManualDetectActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectActivity$subscribeToViewModel$1(CameraManualDetectActivity cameraManualDetectActivity) {
        super(1);
        this.this$0 = cameraManualDetectActivity;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        int i10 = bool.booleanValue() ? 0 : 8;
        b Q2 = this.this$0.f54267i1;
        b bVar = null;
        if (Q2 == null) {
            f0.S("mBinding");
            Q2 = null;
        }
        Q2.f66254g.setVisibility(i10);
        b Q22 = this.this$0.f54267i1;
        if (Q22 == null) {
            f0.S("mBinding");
            Q22 = null;
        }
        Q22.f66252e.setVisibility(i10);
        b Q23 = this.this$0.f54267i1;
        if (Q23 == null) {
            f0.S("mBinding");
        } else {
            bVar = Q23;
        }
        bVar.f66251d.announceForAccessibility(this.this$0.getString(c.r.tools_camera_detected));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
