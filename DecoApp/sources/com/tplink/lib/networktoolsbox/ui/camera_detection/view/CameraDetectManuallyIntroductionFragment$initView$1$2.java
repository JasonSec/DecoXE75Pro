package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import androidx.fragment.app.FragmentActivity;
import com.github.florent37.runtimepermission.c;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 7, 1})
final class CameraDetectManuallyIntroductionFragment$initView$1$2 extends Lambda implements l<c, d1> {
    final /* synthetic */ boolean $shouldShowDialog;
    final /* synthetic */ CameraDetectManuallyIntroductionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectManuallyIntroductionFragment$initView$1$2(CameraDetectManuallyIntroductionFragment cameraDetectManuallyIntroductionFragment, boolean z10) {
        super(1);
        this.this$0 = cameraDetectManuallyIntroductionFragment;
        this.$shouldShowDialog = z10;
    }

    public final void a(@Nullable c cVar) {
        boolean shouldShowRequestPermissionRationale = this.this$0.shouldShowRequestPermissionRationale("android.permission.CAMERA");
        if (!this.$shouldShowDialog && !shouldShowRequestPermissionRationale) {
            q qVar = q.f54007a;
            FragmentActivity requireActivity = this.this$0.requireActivity();
            CameraDetectManuallyIntroductionFragment cameraDetectManuallyIntroductionFragment = this.this$0;
            String string = cameraDetectManuallyIntroductionFragment.getString(c.r.tools_camera_permission_required1, cameraDetectManuallyIntroductionFragment.getString(c.r.tools_app_name));
            String string2 = this.this$0.getString(c.r.tools_camera_permission_required_tip);
            String string3 = this.this$0.getString(c.r.tools_permission_open_settings);
            String string4 = this.this$0.getString(c.r.tools_common_cancel);
            final CameraDetectManuallyIntroductionFragment cameraDetectManuallyIntroductionFragment2 = this.this$0;
            q.x(qVar, requireActivity, string, string2, string3, string4, new a<d1>() {
                public final void invoke() {
                    cameraDetectManuallyIntroductionFragment2.v3();
                }
            }, (a) null, 64, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((com.github.florent37.runtimepermission.c) obj);
        return d1.f92397a;
    }
}
