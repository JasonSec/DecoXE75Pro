package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Size;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.c2;
import androidx.camera.core.i0;
import androidx.camera.core.impl.utils.executor.a;
import androidx.camera.view.CameraController;
import androidx.camera.view.PreviewView;
import androidx.camera.view.h;
import androidx.core.content.ContextCompat;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.viewmodel.OnboardingOcrViewModel;
import gk.x4;
import gm.l;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bL\u0010MJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\"\u0010\u0010\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u0003H\u0014J\b\u0010!\u001a\u00020\u0003H\u0014J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0016J\u0012\u0010*\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(H\u0014J\u0012\u0010+\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010(H\u0014J\b\u0010,\u001a\u00020\u0003H\u0014R\u0016\u0010/\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u001b\u0010A\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b.\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrActivity;", "Lcom/tplink/tpm5/base/BaseActivity;", "Lgk/x4;", "Lkotlin/d1;", "Z2", "V2", "m3", "Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrAnalyzeResult;", "ocrAnalyzeResult", "U2", "M2", "", "x", "y", "", "showTap", "I2", "", "i3", "k3", "b3", "l3", "c3", "S2", "T2", "d3", "f3", "h3", "r3", "G2", "H2", "a3", "onStop", "onDestroy", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/os/Bundle;", "savedInstanceState", "L2", "e2", "onResume", "Q", "Z", "analyzing", "Ljava/util/concurrent/Executor;", "S", "Ljava/util/concurrent/Executor;", "analysisExecutor", "Landroid/os/Vibrator;", "W", "Landroid/os/Vibrator;", "mVibrate", "X", "F", "focusX", "Y", "focusY", "Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;", "Lkotlin/p;", "R2", "()Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;", "viewModel", "Landroidx/camera/view/h;", "b1", "P2", "()Landroidx/camera/view/h;", "cameraController", "Landroid/view/GestureDetector;", "i1", "Q2", "()Landroid/view/GestureDetector;", "singleTapDetector", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OnboardingOcrActivity extends BaseActivity<x4> {

    /* renamed from: v1  reason: collision with root package name */
    private static c f76571v1;
    private boolean Q;
    @NotNull
    @SuppressLint({"RestrictedApi"})
    private final Executor S;
    @Nullable
    private Vibrator W;
    /* access modifiers changed from: private */
    public float X;
    /* access modifiers changed from: private */
    public float Y;
    @NotNull
    private final p Z = r.a(new OnboardingOcrActivity$viewModel$2(this));
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final p f76572b1 = r.a(new OnboardingOcrActivity$cameraController$2(this));
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final p f76573i1 = r.a(new OnboardingOcrActivity$singleTapDetector$2(this));

    public OnboardingOcrActivity() {
        Executor c10 = a.c();
        f0.o(c10, "ioExecutor()");
        this.S = c10;
    }

    public static final /* synthetic */ x4 D2(OnboardingOcrActivity onboardingOcrActivity) {
        return (x4) onboardingOcrActivity.J1();
    }

    private final void G2() {
        Size u10 = R2().u(this, 35);
        if (R2().o(u10) != 0) {
            if (a3()) {
                u10 = new Size(u10.getHeight(), u10.getWidth());
            }
            P2().b0(new CameraController.OutputSize(u10));
        }
    }

    private final void H2() {
        Size u10 = R2().u(this, 34);
        if (R2().o(u10) != 0) {
            P2().i0(new CameraController.OutputSize(new Size(u10.getHeight(), u10.getWidth())));
        }
    }

    /* access modifiers changed from: private */
    public final void I2(float f10, float f11, boolean z10) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        if (((x4) J1()).f86348c.getScanRect().contains(i10, i11)) {
            c2 b10 = ((x4) J1()).f86349d.getMeteringPointFactory().b(f10, f11);
            f0.o(b10, "viewBinding.previewView.…Factory.createPoint(x, y)");
            FocusMeteringAction c10 = new FocusMeteringAction.a(b10).d().c();
            f0.o(c10, "Builder(meteringPoint) /…自动对焦\n            .build()");
            if (z10) {
                i3(i10, i11);
            }
            CameraControl k10 = P2().k();
            e3.a<i0> l10 = k10 != null ? k10.l(c10) : null;
            if (l10 != null) {
                l10.addListener(new b(), ContextCompat.getMainExecutor(this));
            }
        }
    }

    static /* synthetic */ void J2(OnboardingOcrActivity onboardingOcrActivity, float f10, float f11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        onboardingOcrActivity.I2(f10, f11, z10);
    }

    /* access modifiers changed from: private */
    public static final void K2() {
    }

    private final void M2() {
        P2().F0();
        c3();
        H2();
        P2().D0(this);
        ((x4) J1()).f86349d.setController(P2());
        this.M.post(new g(this));
        ((x4) J1()).f86349d.post(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void N2(OnboardingOcrActivity onboardingOcrActivity) {
        f0.p(onboardingOcrActivity, "this$0");
        onboardingOcrActivity.k3();
    }

    /* access modifiers changed from: private */
    public static final void O2(OnboardingOcrActivity onboardingOcrActivity) {
        f0.p(onboardingOcrActivity, "this$0");
        onboardingOcrActivity.G2();
        onboardingOcrActivity.b3();
    }

    private final h P2() {
        return (h) this.f76572b1.getValue();
    }

    private final GestureDetector Q2() {
        return (GestureDetector) this.f76573i1.getValue();
    }

    private final OnboardingOcrViewModel R2() {
        return (OnboardingOcrViewModel) this.Z.getValue();
    }

    private final void S2() {
        setResult(-1, new Intent());
        finish();
        sk.c.k().u(a.b.f59284h0, a.C0470a.K2);
    }

    private final void T2(OcrAnalyzeResult ocrAnalyzeResult) {
        Intent intent = new Intent();
        intent.putExtra("ocr", ocrAnalyzeResult);
        d1 d1Var = d1.f92397a;
        setResult(-1, intent);
        finish();
        com.tplink.tpm5.component.analysis.p.t().e1(a.C0470a.W2, ocrAnalyzeResult.getDeviceModelAbbr(), ocrAnalyzeResult, true);
    }

    /* access modifiers changed from: private */
    public final void U2(OcrAnalyzeResult ocrAnalyzeResult) {
        if (this.Q && ocrAnalyzeResult != null) {
            if (ocrAnalyzeResult.getQrText() != null && (!ocrAnalyzeResult.isQrCodeResultValid() || !ocrAnalyzeResult.isDefaultSsidValid() || !ocrAnalyzeResult.isOnboardingDeviceModelValid())) {
                l3();
                r3();
                d3();
            } else if (ocrAnalyzeResult.isDefaultSsidValid() && ocrAnalyzeResult.isOnboardingDeviceModelValid()) {
                boolean isDefaultSupportGateway = ocrAnalyzeResult.isDefaultSupportGateway();
                l3();
                r3();
                if (!isDefaultSupportGateway) {
                    f3();
                } else {
                    T2(ocrAnalyzeResult);
                }
            }
        }
    }

    private final void V2() {
        l2(R.string.ocr_scan_qr_code);
        i2(R.drawable.mp_svg_nav_arrow_start_surface);
        k2(R.string.talkback_back);
        ((x4) J1()).f86350e.f22378b.setTitleTextColor(ContextCompat.getColor(this, R.color.tpds_color_on_primary));
        ((x4) J1()).f86347b.setOnClickListener(new a(this));
        ((x4) J1()).f86348c.setTorchClickListener(new e(this));
        ((x4) J1()).f86349d.setOnTouchListener(new f(this));
    }

    /* access modifiers changed from: private */
    public static final void W2(OnboardingOcrActivity onboardingOcrActivity, View view) {
        if (f76571v1 == null) {
            f76571v1 = new c();
        }
        if (!f76571v1.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(onboardingOcrActivity, "this$0");
            onboardingOcrActivity.S2();
        }
    }

    /* access modifiers changed from: private */
    public static final void X2(OnboardingOcrActivity onboardingOcrActivity, View view) {
        if (f76571v1 == null) {
            f76571v1 = new c();
        }
        boolean z10 = true;
        if (!f76571v1.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(onboardingOcrActivity, "this$0");
            Integer f10 = onboardingOcrActivity.P2().y().f();
            if (f10 == null || f10.intValue() != 0) {
                z10 = false;
            }
            ((x4) onboardingOcrActivity.J1()).f86348c.setTorchViewImage(z10 ? R.drawable.mp_iot_svg_torch_on : R.drawable.mp_iot_svg_torch_off);
            onboardingOcrActivity.P2().i(z10);
            sk.c.k().u(a.b.f59281g0, "ActionClick");
        }
    }

    /* access modifiers changed from: private */
    public static final boolean Y2(OnboardingOcrActivity onboardingOcrActivity, View view, MotionEvent motionEvent) {
        f0.p(onboardingOcrActivity, "this$0");
        view.performClick();
        onboardingOcrActivity.Q2().onTouchEvent(motionEvent);
        return true;
    }

    private final void Z2() {
        R2().D(this);
    }

    private final boolean a3() {
        CameraInfo l10 = P2().l();
        Integer valueOf = l10 != null ? Integer.valueOf(l10.g()) : null;
        return (valueOf != null && valueOf.intValue() == 90) || (valueOf != null && valueOf.intValue() == 270);
    }

    private final void b3() {
        if (R2().E()) {
            P2().m0(1.1f);
        } else {
            P2().g0(0.7f);
        }
    }

    private final void c3() {
        h P2 = P2();
        Executor executor = this.S;
        OnboardingOcrViewModel R2 = R2();
        Rect scanRect = ((x4) J1()).f86348c.getScanRect();
        PreviewView previewView = ((x4) J1()).f86349d;
        f0.o(previewView, "viewBinding.previewView");
        P2.X(executor, R2.w(scanRect, previewView));
    }

    private final void d3() {
        ((x4) J1()).f86348c.setTorchViewImage(R.drawable.mp_iot_svg_torch_off);
        new b(this).m(R.string.ocr_invalid_qr_code).B(R.string.common_ok, new i(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public static final void e3(OnboardingOcrActivity onboardingOcrActivity, DialogInterface dialogInterface, int i10) {
        f0.p(onboardingOcrActivity, "this$0");
        dialogInterface.dismiss();
        onboardingOcrActivity.c3();
        onboardingOcrActivity.k3();
    }

    private final void f3() {
        new b(this).m(R.string.ocr_device_not_support_fap).B(R.string.common_ok, new c(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public static final void g3(OnboardingOcrActivity onboardingOcrActivity, DialogInterface dialogInterface, int i10) {
        f0.p(onboardingOcrActivity, "this$0");
        dialogInterface.dismiss();
        onboardingOcrActivity.c3();
        onboardingOcrActivity.k3();
    }

    /* access modifiers changed from: private */
    public final void h3() {
        OnboardingOcrTipSheet onboardingOcrTipSheet = new OnboardingOcrTipSheet();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        onboardingOcrTipSheet.show(B0, OnboardingOcrTipSheet.class.getName());
    }

    private final void i3(int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(-2, -2);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.shape_ocr_focus_view);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_48);
        popupWindow.setContentView(imageView);
        int i12 = dimensionPixelSize / 2;
        popupWindow.showAsDropDown(((x4) J1()).f86349d, i10 - i12, i11 - i12);
        ((x4) J1()).f86349d.postDelayed(new d(popupWindow), 600);
    }

    /* access modifiers changed from: private */
    public static final void j3(PopupWindow popupWindow) {
        f0.p(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private final void k3() {
        if (this.Q) {
            CameraController controller = ((x4) J1()).f86349d.getController();
            if (controller != null) {
                controller.f();
            }
        } else {
            Rect scanRect = ((x4) J1()).f86348c.getScanRect();
            int width = scanRect.width();
            int height = scanRect.height();
            if (width > 0 && height > 0) {
                float f10 = ((float) scanRect.left) + ((float) (width / 2));
                this.X = f10;
                float f11 = ((float) scanRect.top) + ((float) (height / 2));
                this.Y = f11;
                J2(this, f10, f11, false, 4, (Object) null);
                R2().M();
            }
        }
        this.Q = !this.Q;
    }

    private final void l3() {
        this.Q = false;
        CameraController controller = ((x4) J1()).f86349d.getController();
        if (controller != null) {
            controller.f();
        }
        CameraController controller2 = ((x4) J1()).f86349d.getController();
        if (controller2 != null) {
            controller2.i(false);
        }
        ((x4) J1()).f86349d.playSoundEffect(0);
    }

    private final void m3() {
        R2().t().j(this, new j(new OnboardingOcrActivity$subscribeToViewModel$1(this)));
        R2().r().j(this, new k(new OnboardingOcrActivity$subscribeToViewModel$2(this)));
        R2().n().j(this, new l(new OnboardingOcrActivity$subscribeToViewModel$3(this)));
        R2().z().j(this, new m(new OnboardingOcrActivity$subscribeToViewModel$4(this)));
        R2().k();
    }

    /* access modifiers changed from: private */
    public static final void n3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void r3() {
        Vibrator vibrator;
        Object systemService = getSystemService("vibrator");
        f0.n(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator2 = (Vibrator) systemService;
        this.W = vibrator2;
        boolean z10 = false;
        if (vibrator2 != null && vibrator2.hasVibrator()) {
            z10 = true;
        }
        if (z10 && (vibrator = this.W) != null) {
            vibrator.vibrate(300);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L2 */
    public x4 t1(@Nullable Bundle bundle) {
        x4 c10 = x4.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Z2();
        V2();
        m3();
        M2();
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(R.id.common_add);
        findItem.setIcon(R.drawable.mp_svg_nav_help_surface);
        findItem.setTitle((CharSequence) null);
        p0.p(findItem, getString(R.string.common_help));
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        Vibrator vibrator = this.W;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        h3();
        sk.c.k().u(a.b.f59275e0, a.C0470a.N2);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        b3();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        P2().i(false);
        ((x4) J1()).f86348c.setTorchViewImage(R.drawable.mp_iot_svg_torch_off);
    }
}
