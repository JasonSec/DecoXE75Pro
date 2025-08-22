package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class CameraManualDetectActivity$showManuallyTipFragment$1$2 extends Lambda implements a<String> {
    final /* synthetic */ CameraManualDetectActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectActivity$showManuallyTipFragment$1$2(CameraManualDetectActivity cameraManualDetectActivity) {
        super(0);
        this.this$0 = cameraManualDetectActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.r.tools_step_num_of_two, new Object[]{2});
        f0.o(string, "getString(R.string.tools_step_num_of_two, 2)");
        String string2 = this.this$0.getString(c.r.tools_cmaera_detection_how_to_detect_manually_tip2);
        f0.o(string2, "getString(R.string.tools…_to_detect_manually_tip2)");
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
