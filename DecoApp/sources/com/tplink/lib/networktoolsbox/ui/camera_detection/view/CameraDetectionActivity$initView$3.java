package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class CameraDetectionActivity$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ CameraDetectionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionActivity$initView$3(CameraDetectionActivity cameraDetectionActivity) {
        super(0);
        this.this$0 = cameraDetectionActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        TextView textView = CameraDetectionActivity.k3(this.this$0).f66303x;
        f0.o(textView, "viewBinding.tvProgressHeader");
        if (!(textView.getVisibility() == 0)) {
            return u.k2(CameraDetectionActivity.k3(this.this$0).f66295p.getText().toString(), "...", "", false, 4, (Object) null);
        }
        String[] strArr = new String[2];
        strArr[0] = u.k2(CameraDetectionActivity.k3(this.this$0).f66295p.getText().toString(), "...", "", false, 4, (Object) null);
        CameraDetectionActivity cameraDetectionActivity = this.this$0;
        int i10 = c.r.tools_progress_percent;
        Object[] objArr = new Object[1];
        Integer X0 = t.X0(CameraDetectionActivity.k3(cameraDetectionActivity).f66303x.getText().toString());
        objArr[0] = Integer.valueOf(X0 != null ? X0.intValue() : 0);
        String string = cameraDetectionActivity.getString(i10, objArr);
        f0.o(string, "getString(\n             …: 0\n                    )");
        strArr[1] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
