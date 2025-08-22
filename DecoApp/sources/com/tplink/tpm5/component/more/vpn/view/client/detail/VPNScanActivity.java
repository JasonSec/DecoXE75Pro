package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.c2;
import androidx.camera.core.i0;
import androidx.camera.view.CameraController;
import androidx.camera.view.PreviewView;
import androidx.camera.view.h;
import androidx.core.content.ContextCompat;
import androidx.core.view.p0;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.media.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel;
import gk.h7;
import gm.l;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\"\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0012\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u0003H\u0014J\u0012\u0010#\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010=\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/VPNScanActivity;", "Lcom/tplink/tpm5/base/BaseActivity;", "Lgk/h7;", "Lkotlin/d1;", "K2", "X2", "R2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "serverSettingBean", "Q2", "F2", "V2", "W2", "", "x", "y", "", "showTap", "B2", "", "T2", "b3", "N2", "enable", "a3", "Landroid/os/Bundle;", "savedInstanceState", "E2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onStop", "e2", "Ljava/util/concurrent/Executor;", "Q", "Ljava/util/concurrent/Executor;", "analysisExecutor", "Landroidx/camera/view/h;", "S", "Lkotlin/p;", "H2", "()Landroidx/camera/view/h;", "cameraController", "Landroid/view/GestureDetector;", "W", "I2", "()Landroid/view/GestureDetector;", "singleTapDetector", "X", "Z", "analyzing", "Landroid/os/Vibrator;", "Y", "Landroid/os/Vibrator;", "vibrate", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "J2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "viewModel", "<init>", "()V", "b1", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNScanActivity extends BaseActivity<h7> {
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final a f69636b1 = new a((u) null);
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final String f69637i1 = "WireGuardScanResult";

    /* renamed from: v1  reason: collision with root package name */
    private static c f69638v1;
    @NotNull
    @SuppressLint({"RestrictedApi"})
    private final Executor Q;
    @NotNull
    private final p S = r.a(new VPNScanActivity$cameraController$2(this));
    @NotNull
    private final p W = r.a(new VPNScanActivity$singleTapDetector$2(this));
    /* access modifiers changed from: private */
    public boolean X;
    @Nullable
    private Vibrator Y;
    @NotNull
    private final p Z = r.a(new VPNScanActivity$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/VPNScanActivity$a;", "", "", "SCAN_RESULT", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public VPNScanActivity() {
        Executor c10 = androidx.camera.core.impl.utils.executor.a.c();
        f0.o(c10, "ioExecutor()");
        this.Q = c10;
    }

    /* access modifiers changed from: private */
    public final void B2(float f10, float f11, boolean z10) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        if (((h7) J1()).f82351c.getScanRect().contains(i10, i11)) {
            c2 b10 = ((h7) J1()).f82350b.getMeteringPointFactory().b(f10, f11);
            f0.o(b10, "viewBinding.previewView.…Factory.createPoint(x, y)");
            FocusMeteringAction c10 = new FocusMeteringAction.a(b10).e(3, TimeUnit.SECONDS).c();
            f0.o(c10, "Builder(meteringPoint) /…NDS)\n            .build()");
            if (z10) {
                T2(i10, i11);
            }
            CameraControl k10 = H2().k();
            e3.a<i0> l10 = k10 != null ? k10.l(c10) : null;
            if (l10 != null) {
                l10.addListener(new u(), ContextCompat.getMainExecutor(this));
            }
        }
    }

    static /* synthetic */ void C2(VPNScanActivity vPNScanActivity, float f10, float f11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        vPNScanActivity.B2(f10, f11, z10);
    }

    /* access modifiers changed from: private */
    public static final void D2() {
    }

    private final void F2() {
        H2().F0();
        H2().D0(this);
        ((h7) J1()).f82350b.setController(H2());
        this.M.post(new z(this));
    }

    /* access modifiers changed from: private */
    public static final void G2(VPNScanActivity vPNScanActivity) {
        f0.p(vPNScanActivity, "this$0");
        vPNScanActivity.V2();
    }

    private final h H2() {
        return (h) this.S.getValue();
    }

    private final GestureDetector I2() {
        return (GestureDetector) this.W.getValue();
    }

    private final WireGuardVPNClientViewModel J2() {
        return (WireGuardVPNClientViewModel) this.Z.getValue();
    }

    private final void K2() {
        l2(R.string.kid_shield_create_profile_scan_title);
        i2(R.drawable.mp_svg_nav_arrow_start_surface);
        k2(R.string.talkback_back);
        ((h7) J1()).f82352d.f22378b.setTitleTextColor(ContextCompat.getColor(this, R.color.tpds_color_on_primary));
        a3(false);
        ((h7) J1()).f82353e.setOnClickListener(new c0(this));
        ((h7) J1()).f82350b.setOnTouchListener(new d0(this));
        ((h7) J1()).f82351c.setViewFinderHint(R.string.ada_vpn_viewfinder_hint);
    }

    /* access modifiers changed from: private */
    public static final void L2(VPNScanActivity vPNScanActivity, View view) {
        if (f69638v1 == null) {
            f69638v1 = new c();
        }
        boolean z10 = true;
        if (!f69638v1.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/detail/VPNScanActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(vPNScanActivity, "this$0");
            Integer f10 = vPNScanActivity.H2().y().f();
            if (f10 == null || f10.intValue() != 0) {
                z10 = false;
            }
            vPNScanActivity.H2().i(z10);
            vPNScanActivity.a3(z10);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean M2(VPNScanActivity vPNScanActivity, View view, MotionEvent motionEvent) {
        f0.p(vPNScanActivity, "this$0");
        view.performClick();
        vPNScanActivity.I2().onTouchEvent(motionEvent);
        return true;
    }

    private final void N2() {
        new c.a(this).f(new v(this)).e(new w(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void O2(VPNScanActivity vPNScanActivity) {
        f0.p(vPNScanActivity, "this$0");
        vPNScanActivity.J2().W0();
    }

    /* access modifiers changed from: private */
    public static final void P2(VPNScanActivity vPNScanActivity, Uri uri) {
        f0.p(vPNScanActivity, "this$0");
        if (uri != null) {
            vPNScanActivity.J2().s1(vPNScanActivity, uri);
        }
    }

    /* access modifiers changed from: private */
    public final void Q2(ServerSettingBean serverSettingBean) {
        b3();
        W2();
        Intent intent = new Intent();
        f0.n(serverSettingBean, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra(f69637i1, serverSettingBean);
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: private */
    public final void R2() {
        W2();
        a3(false);
        new b(this).d(false).m(R.string.ocr_invalid_qr_code).B(R.string.common_ok, new b0(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void S2(VPNScanActivity vPNScanActivity, DialogInterface dialogInterface, int i10) {
        f0.p(vPNScanActivity, "this$0");
        dialogInterface.dismiss();
        vPNScanActivity.V2();
    }

    private final void T2(int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(-2, -2);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.shape_ocr_focus_view);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_48);
        popupWindow.setContentView(imageView);
        int i12 = dimensionPixelSize / 2;
        popupWindow.showAsDropDown(((h7) J1()).f82350b, i10 - i12, i11 - i12);
        ((h7) J1()).f82350b.postDelayed(new a0(popupWindow), 600);
    }

    /* access modifiers changed from: private */
    public static final void U2(PopupWindow popupWindow) {
        f0.p(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private final void V2() {
        if (this.X) {
            CameraController controller = ((h7) J1()).f82350b.getController();
            if (controller != null) {
                controller.f();
            }
        } else {
            Rect scanRect = ((h7) J1()).f82351c.getScanRect();
            int width = scanRect.width();
            int height = scanRect.height();
            if (width > 0 && height > 0) {
                C2(this, ((float) scanRect.left) + ((float) (width / 2)), ((float) scanRect.top) + ((float) (height / 2)), false, 4, (Object) null);
            }
            CameraController controller2 = ((h7) J1()).f82350b.getController();
            if (controller2 != null) {
                Executor executor = this.Q;
                WireGuardVPNClientViewModel J2 = J2();
                Rect scanRect2 = ((h7) J1()).f82351c.getScanRect();
                PreviewView previewView = ((h7) J1()).f82350b;
                f0.o(previewView, "viewBinding.previewView");
                controller2.X(executor, J2.K1(scanRect2, previewView));
            }
        }
        this.X = !this.X;
    }

    private final void W2() {
        this.X = false;
        CameraController controller = ((h7) J1()).f82350b.getController();
        if (controller != null) {
            controller.f();
        }
        CameraController controller2 = ((h7) J1()).f82350b.getController();
        if (controller2 != null) {
            controller2.i(false);
        }
        ((h7) J1()).f82350b.playSoundEffect(0);
    }

    private final void X2() {
        J2().G1().j(this, new x(new VPNScanActivity$subscribeToViewModel$1(this)));
        J2().F1().j(this, new y(new VPNScanActivity$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void Y2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void a3(boolean z10) {
        ShapeableImageView shapeableImageView;
        String str;
        if (z10) {
            ((h7) J1()).f82353e.setImageResource(R.drawable.mp_iot_svg_torch_on);
            shapeableImageView = ((h7) J1()).f82353e;
            String string = getString(R.string.talkback_flashlight);
            f0.o(string, "getString(R.string.talkback_flashlight)");
            String string2 = getString(R.string.common_on);
            f0.o(string2, "getString(R.string.common_on)");
            str = g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        } else {
            ((h7) J1()).f82353e.setImageResource(R.drawable.mp_iot_svg_torch_off);
            shapeableImageView = ((h7) J1()).f82353e;
            String string3 = getString(R.string.talkback_flashlight);
            f0.o(string3, "getString(R.string.talkback_flashlight)");
            String string4 = getString(R.string.common_off);
            f0.o(string4, "getString(R.string.common_off)");
            str = g.u(new String[]{string3, string4}, (Boolean) null, 2, (Object) null);
        }
        shapeableImageView.setContentDescription(str);
    }

    private final void b3() {
        Vibrator vibrator;
        Object systemService = getSystemService("vibrator");
        f0.n(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator2 = (Vibrator) systemService;
        this.Y = vibrator2;
        boolean z10 = false;
        if (vibrator2 != null && vibrator2.hasVibrator()) {
            z10 = true;
        }
        if (z10 && (vibrator = this.Y) != null) {
            vibrator.vibrate(300);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E2 */
    public h7 t1(@Nullable Bundle bundle) {
        h7 c10 = h7.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        K2();
        X2();
        F2();
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(R.id.common_add);
        findItem.setIcon(R.drawable.svg_select_image);
        findItem.setTitle((CharSequence) null);
        p0.p(findItem, getString(R.string.ada_vpn_photo_library));
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        N2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        Vibrator vibrator = this.Y;
        if (vibrator != null) {
            vibrator.cancel();
        }
        a3(false);
        H2().i(false);
    }
}
