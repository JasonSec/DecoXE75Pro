package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Bundle;
import android.util.Size;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.base.util.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraManualDetectViewModel;
import ec.a;
import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/camera/Second")
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0014J\b\u0010\u001b\u001a\u00020\u0003H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0014R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/b;", "Lkotlin/d1;", "f3", "k3", "d3", "m3", "e3", "c3", "b3", "j3", "l3", "a3", "g3", "Landroid/os/Bundle;", "savedInstanceState", "Y2", "e2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onResume", "onPause", "onDestroy", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "W", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "mCameraDeviceStateCallback", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "X", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "mCameraCaptureSessionStateCallback", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "Y", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "mCameraCaptureSessionCaptureCallback", "Landroid/view/Surface;", "Z", "Landroid/view/Surface;", "mSurface", "Landroid/hardware/camera2/CameraCaptureSession;", "b1", "Landroid/hardware/camera2/CameraCaptureSession;", "mCameraCaptureSession", "i1", "Lic/b;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraManualDetectViewModel;", "v1", "Lkotlin/p;", "Z2", "()Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraManualDetectViewModel;", "mViewModel", "<init>", "()V", "x1", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CameraManualDetectActivity extends BaseActivity<ic.b> {
    private static sb.c V1 = null;
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final a f54264x1 = new a((u) null);
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final String f54265y1 = "is_not_first_access";
    /* access modifiers changed from: private */
    @Nullable
    public CameraDevice.StateCallback W;
    /* access modifiers changed from: private */
    @Nullable
    public CameraCaptureSession.StateCallback X;
    @Nullable
    private CameraCaptureSession.CaptureCallback Y;
    /* access modifiers changed from: private */
    @Nullable
    public Surface Z;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    public CameraCaptureSession f54266b1;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public ic.b f54267i1;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final p f54268v1 = r.a(new CameraManualDetectActivity$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity$a;", "", "", "IS_NOT_FIRST", "Ljava/lang/String;", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity$b", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity$c", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "session", "Lkotlin/d1;", "onConfigured", "onConfigureFailed", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends CameraCaptureSession.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CameraManualDetectActivity f54269a;

        c(CameraManualDetectActivity cameraManualDetectActivity) {
            this.f54269a = cameraManualDetectActivity;
        }

        public void onConfigureFailed(@NotNull CameraCaptureSession cameraCaptureSession) {
            f0.p(cameraCaptureSession, "session");
            this.f54269a.finish();
        }

        public void onConfigured(@NotNull CameraCaptureSession cameraCaptureSession) {
            f0.p(cameraCaptureSession, "session");
            this.f54269a.f54266b1 = cameraCaptureSession;
            this.f54269a.j3();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity$d", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "Landroid/hardware/camera2/CameraDevice;", "camera", "Lkotlin/d1;", "onOpened", "onDisconnected", "", "error", "onError", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CameraManualDetectActivity f54270a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextureView f54271b;

        d(CameraManualDetectActivity cameraManualDetectActivity, TextureView textureView) {
            this.f54270a = cameraManualDetectActivity;
            this.f54271b = textureView;
        }

        public void onDisconnected(@NotNull CameraDevice cameraDevice) {
            f0.p(cameraDevice, ModuleType.MODULE_TYPE.CAMERA);
        }

        public void onError(@NotNull CameraDevice cameraDevice, int i10) {
            f0.p(cameraDevice, ModuleType.MODULE_TYPE.CAMERA);
            this.f54270a.finish();
        }

        public void onOpened(@NotNull CameraDevice cameraDevice) {
            CaptureRequest.Builder mCaptureRequest;
            f0.p(cameraDevice, ModuleType.MODULE_TYPE.CAMERA);
            this.f54270a.Z2().setMCameraDevice(cameraDevice);
            try {
                SurfaceTexture surfaceTexture = this.f54271b.getSurfaceTexture();
                Size mCurrentSelectSize = this.f54270a.Z2().getMCurrentSelectSize();
                if (!(mCurrentSelectSize == null || surfaceTexture == null)) {
                    surfaceTexture.setDefaultBufferSize(mCurrentSelectSize.getWidth(), mCurrentSelectSize.getHeight());
                }
                this.f54270a.Z2().setMViewWidth(((double) this.f54271b.getWidth()) * 1.0d);
                this.f54270a.Z2().setMViewHeight(((double) this.f54271b.getHeight()) * 1.0d);
                this.f54270a.Z = new Surface(surfaceTexture);
                this.f54270a.Z2().setMCaptureRequest(this.f54270a.Z2().getMCameraDevice().createCaptureRequest(1));
                CaptureRequest.Builder mCaptureRequest2 = this.f54270a.Z2().getMCaptureRequest();
                if (mCaptureRequest2 != null) {
                    mCaptureRequest2.set(CaptureRequest.CONTROL_AF_MODE, 4);
                }
                CaptureRequest.Builder mCaptureRequest3 = this.f54270a.Z2().getMCaptureRequest();
                if (mCaptureRequest3 != null) {
                    mCaptureRequest3.set(CaptureRequest.CONTROL_AE_MODE, 2);
                }
                Surface T2 = this.f54270a.Z;
                if (!(T2 == null || (mCaptureRequest = this.f54270a.Z2().getMCaptureRequest()) == null)) {
                    mCaptureRequest.addTarget(T2);
                }
                CaptureRequest.Builder mCaptureRequest4 = this.f54270a.Z2().getMCaptureRequest();
                if (mCaptureRequest4 != null) {
                    mCaptureRequest4.addTarget(this.f54270a.Z2().getMImageReader().getSurface());
                }
                CameraCaptureSession.StateCallback R2 = this.f54270a.X;
                if (R2 != null) {
                    CameraManualDetectActivity cameraManualDetectActivity = this.f54270a;
                    Surface T22 = cameraManualDetectActivity.Z;
                    if (T22 != null && T22.isValid()) {
                        Surface surface = cameraManualDetectActivity.Z2().getMImageReader().getSurface();
                        if (surface != null && surface.isValid()) {
                            cameraManualDetectActivity.Z2().getMCameraDevice().createCaptureSession(Arrays.asList(new Surface[]{cameraManualDetectActivity.Z, cameraManualDetectActivity.Z2().getMImageReader().getSurface()}), R2, cameraManualDetectActivity.Z2().getMChildHandler());
                        }
                    }
                }
            } catch (CameraAccessException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\r"}, d2 = {"com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity$e", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/graphics/SurfaceTexture;", "surface", "", "width", "height", "Lkotlin/d1;", "onSurfaceTextureAvailable", "onSurfaceTextureSizeChanged", "", "onSurfaceTextureDestroyed", "onSurfaceTextureUpdated", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextureView.SurfaceTextureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CameraManualDetectActivity f54272a;

        e(CameraManualDetectActivity cameraManualDetectActivity) {
            this.f54272a = cameraManualDetectActivity;
        }

        public void onSurfaceTextureAvailable(@NotNull SurfaceTexture surfaceTexture, int i10, int i11) {
            f0.p(surfaceTexture, "surface");
            CameraDevice.StateCallback S2 = this.f54272a.W;
            if (S2 != null) {
                this.f54272a.Z2().openCamera(S2);
            }
        }

        public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture surfaceTexture) {
            f0.p(surfaceTexture, "surface");
            return false;
        }

        public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surfaceTexture, int i10, int i11) {
            f0.p(surfaceTexture, "surface");
        }

        public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surfaceTexture) {
            f0.p(surfaceTexture, "surface");
        }
    }

    /* access modifiers changed from: private */
    public final CameraManualDetectViewModel Z2() {
        return (CameraManualDetectViewModel) this.f54268v1.getValue();
    }

    private final void a3() {
        this.Y = new b();
    }

    private final void b3() {
        this.X = new c(this);
    }

    private final void c3() {
        ic.b bVar = this.f54267i1;
        if (bVar == null) {
            f0.S("mBinding");
            bVar = null;
        }
        TextureView textureView = bVar.f66251d;
        f0.o(textureView, "mBinding.infraredCameraTextureView");
        this.W = new d(this, textureView);
    }

    private final void d3() {
        Z2().initChildThread();
        Z2().initSelectCamera();
        if (Z2().isCameraIDValid()) {
            Z2().initHandlerMatchingSize();
            if (Z2().getMCurrentSelectSize() != null) {
                Z2().initImageReader();
                e3();
                b3();
                a3();
                c3();
                Z2().setMStartTime(System.currentTimeMillis());
                sk.c.k().w(a.b.f66003i, a.C0487a.H, a.c.P, 0L);
            }
        }
        finish();
        Z2().setMStartTime(System.currentTimeMillis());
        sk.c.k().w(a.b.f66003i, a.C0487a.H, a.c.P, 0L);
    }

    private final void e3() {
        ic.b bVar = this.f54267i1;
        if (bVar == null) {
            f0.S("mBinding");
            bVar = null;
        }
        bVar.f66251d.setSurfaceTextureListener(new e(this));
    }

    private final void f3() {
        ic.b bVar = this.f54267i1;
        if (bVar == null) {
            f0.S("mBinding");
            bVar = null;
        }
        f1(bVar.f66253f);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
        getWindow().getDecorView().setSystemUiVisibility(1280);
        if (!z.x(new bb.e(this), f54265y1)) {
            g3();
            z.I(new bb.e(this), f54265y1, true);
        }
        TextureView textureView = ((ic.b) J1()).f66251d;
        f0.o(textureView, "viewBinding.infraredCameraTextureView");
        com.tplink.design.util.accessibility.d g10 = g.g(textureView);
        String name = ImageView.class.getName();
        f0.o(name, "ImageView::class.java.name");
        g10.n(name).r(new CameraManualDetectActivity$initView$2(this)).h(new CameraManualDetectActivity$initView$3(this));
        k3();
    }

    private final void g3() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().M(false).f(c.l.tools_fragment_detect_camera_manually_tip).g(new u(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "CameraTipDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void h3(CameraManualDetectActivity cameraManualDetectActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(cameraManualDetectActivity, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        View findViewById = view.findViewById(c.i.tv_tips1);
        f0.o(findViewById, "view.findViewById<TextView>(R.id.tv_tips1)");
        g.g(findViewById).r(new CameraManualDetectActivity$showManuallyTipFragment$1$1(cameraManualDetectActivity));
        View findViewById2 = view.findViewById(c.i.tv_tips2);
        f0.o(findViewById2, "view.findViewById<TextView>(R.id.tv_tips2)");
        g.g(findViewById2).r(new CameraManualDetectActivity$showManuallyTipFragment$1$2(cameraManualDetectActivity));
        ((Button) view.findViewById(c.i.btn_got_it)).setOnClickListener(new s(tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public static final void i3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraManualDetectActivity", "showManuallyTipFragment$lambda$5$lambda$4", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final void j3() {
        try {
            CameraCaptureSession cameraCaptureSession = this.f54266b1;
            f0.m(cameraCaptureSession);
            CaptureRequest.Builder mCaptureRequest = Z2().getMCaptureRequest();
            f0.m(mCaptureRequest);
            cameraCaptureSession.setRepeatingRequest(mCaptureRequest.build(), this.Y, Z2().getMChildHandler());
        } catch (CameraAccessException | IllegalStateException e10) {
            e10.printStackTrace();
        }
    }

    private final void k3() {
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 2, 0.96f);
        translateAnimation.setDuration(CoroutineLiveDataKt.f11872a);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(2);
        animationSet.addAnimation(translateAnimation);
        ic.b bVar = this.f54267i1;
        if (bVar == null) {
            f0.S("mBinding");
            bVar = null;
        }
        bVar.f66250c.setAnimation(animationSet);
    }

    private final void l3() {
        try {
            CameraCaptureSession cameraCaptureSession = this.f54266b1;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
            }
        } catch (CameraAccessException | IllegalStateException e10) {
            e10.printStackTrace();
        }
    }

    private final void m3() {
        Z2().getWarnIvVisible().j(this, new t(new CameraManualDetectActivity$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void n3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Y2 */
    public ic.b t1(@Nullable Bundle bundle) {
        ic.b c10 = ic.b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        this.f54267i1 = c10;
        if (c10 != null) {
            return c10;
        }
        f0.S("mBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f3();
        d3();
        m3();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.m.tools_common_help, menu);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        CameraCaptureSession cameraCaptureSession = this.f54266b1;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.abortCaptures();
            } catch (CameraAccessException | IllegalStateException e10) {
                e10.printStackTrace();
            }
            cameraCaptureSession.close();
        }
        Surface surface = this.Z;
        ic.b bVar = null;
        if (surface != null) {
            CaptureRequest.Builder mCaptureRequest = Z2().getMCaptureRequest();
            if (mCaptureRequest != null) {
                mCaptureRequest.removeTarget(surface);
            }
            Z2().setMCaptureRequest((CaptureRequest.Builder) null);
            surface.release();
        }
        this.Z = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        ic.b bVar2 = this.f54267i1;
        if (bVar2 != null) {
            if (bVar2 == null) {
                f0.S("mBinding");
            } else {
                bVar = bVar2;
            }
            bVar.f66250c.clearAnimation();
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.i.menu_help) {
            g3();
        } else {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        if (this.f54266b1 != null) {
            l3();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.f54266b1 != null) {
            j3();
        }
    }
}
