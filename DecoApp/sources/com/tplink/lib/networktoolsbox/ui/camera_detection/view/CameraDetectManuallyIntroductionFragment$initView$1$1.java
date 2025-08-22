package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import com.alibaba.android.arouter.launcher.a;
import com.github.florent37.runtimepermission.c;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 7, 1})
final class CameraDetectManuallyIntroductionFragment$initView$1$1 extends Lambda implements l<c, d1> {
    final /* synthetic */ CameraDetectManuallyIntroductionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectManuallyIntroductionFragment$initView$1$1(CameraDetectManuallyIntroductionFragment cameraDetectManuallyIntroductionFragment) {
        super(1);
        this.this$0 = cameraDetectManuallyIntroductionFragment;
    }

    public final void a(@NotNull c cVar) {
        f0.p(cVar, "it");
        this.this$0.dismiss();
        a.j().d(RouterActivityPath.CameraDevice.PAGER_SECOND).navigation();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
