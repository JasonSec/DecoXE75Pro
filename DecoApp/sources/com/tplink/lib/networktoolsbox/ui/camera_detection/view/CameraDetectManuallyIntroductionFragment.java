package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import ic.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u0016\u0010\u000f\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lic/a0;", "Lkotlin/d1;", "w3", "v3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "u3", "q3", "V1", "Lic/a0;", "mBinding", "<init>", "()V", "b2", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CameraDetectManuallyIntroductionFragment extends BaseMvvmModalSheet<a0> {
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final a f54246b2 = new a((u) null);

    /* renamed from: i2  reason: collision with root package name */
    private static c f54247i2;
    private a0 V1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final CameraDetectManuallyIntroductionFragment a() {
            return new CameraDetectManuallyIntroductionFragment();
        }
    }

    /* access modifiers changed from: private */
    public final void v3() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireContext().getPackageName(), (String) null));
        startActivity(intent);
    }

    private final void w3() {
        a0 a0Var = this.V1;
        if (a0Var == null) {
            f0.S("mBinding");
            a0Var = null;
        }
        a0Var.f66228b.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void x3(CameraDetectManuallyIntroductionFragment cameraDetectManuallyIntroductionFragment, View view) {
        if (f54247i2 == null) {
            f54247i2 = new c();
        }
        if (!f54247i2.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(cameraDetectManuallyIntroductionFragment, "this$0");
            ExtensionKt.i(cameraDetectManuallyIntroductionFragment, new String[]{"android.permission.CAMERA"}, new CameraDetectManuallyIntroductionFragment$initView$1$1(cameraDetectManuallyIntroductionFragment)).c(new CameraDetectManuallyIntroductionFragment$initView$1$2(cameraDetectManuallyIntroductionFragment, cameraDetectManuallyIntroductionFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")));
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        S1(Integer.valueOf(c.l.tools_fragment_camera_detect_manually_introduction));
        C2(Integer.valueOf(c.r.tools_cmaera_detection_manually));
        k2(Integer.valueOf(c.h.tools_close_black_normal));
        f2(getString(c.r.tools_common_close));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u3 */
    public a0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        a0 a10 = a0.a(view);
        f0.o(a10, "bind(container)");
        this.V1 = a10;
        if (a10 != null) {
            return a10;
        }
        f0.S("mBinding");
        return null;
    }
}
