package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class CameraManualDetectActivity$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ CameraManualDetectActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraManualDetectActivity$initView$3(CameraManualDetectActivity cameraManualDetectActivity) {
        super(0);
        this.this$0 = cameraManualDetectActivity;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.r.tools_phone_will_vibrate_tip);
        f0.o(string, "getString(R.string.tools_phone_will_vibrate_tip)");
        return string;
    }
}
