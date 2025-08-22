package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.animation.ValueAnimator;
import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel;
import gm.l;
import ic.c;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Route(path = "/camera/Main")
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001aB\u0007¢\u0006\u0004\b_\u0010`J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\nH\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002J\u0012\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\u0012\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010'\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\b\u0010(\u001a\u00020\nH\u0014J\b\u0010)\u001a\u00020\u0004H\u0014R\u001b\u0010/\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00101R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010=\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0016\u0010?\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00106R\u0016\u0010C\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00106R\u0016\u0010E\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u00106R\u0016\u0010G\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u00106R\u0016\u0010I\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u00106R\u0016\u0010K\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u00106R\u0016\u0010M\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u00106R\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u00101R\u0016\u0010U\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u00101R\u001b\u0010Z\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010,\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/c;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "R3", "Q3", "O3", "W3", "i4", "", "connected", "", "ssid", "t4", "V3", "str", "q4", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceListData;", "deviceListData", "s4", "", "progress", "r4", "boolean", "f4", "enable", "I3", "S3", "N3", "g4", "Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "item", "a4", "e4", "M3", "Landroid/os/Bundle;", "savedInstanceState", "H3", "e2", "O1", "Z1", "Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment;", "X", "Lkotlin/p;", "L3", "()Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectManuallyIntroductionFragment;", "manuallyDetectIntroductionFragment", "Y", "Z", "needPlayScaleAnim", "playScaleAnimFinish", "", "b1", "F", "ssidTvStartX", "i1", "ssidTvStartY", "v1", "ssidTvEndX", "x1", "ssidTvEndY", "y1", "progressTvStartX", "V1", "progressTvStartY", "b2", "progressTvEndX", "i2", "progressTvEndY", "v2", "percentTvStartX", "w2", "percentTvStartY", "x2", "percentTvEndX", "y2", "percentTvEndY", "Lac/b;", "O2", "Lac/b;", "adapter", "V2", "initWifiObserve", "w3", "hasResetView", "Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraDetectionViewModel;", "E3", "K3", "()Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraDetectionViewModel;", "mViewModel", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CameraDetectionActivity extends BaseActivity<c> implements CoroutineScope {
    @NotNull
    private static final String E4 = "lottie_files/camera_detect.json";
    @NotNull
    public static final a M3 = new a((u) null);
    @NotNull
    private static final String M4 = "lottie_files/camera_detect_night.json";
    private static sb.c S4;
    @NotNull
    private final p E3 = r.a(new CameraDetectionActivity$mViewModel$2(this));
    /* access modifiers changed from: private */
    public ac.b O2;
    /* access modifiers changed from: private */
    public float V1;
    /* access modifiers changed from: private */
    public boolean V2;
    private final /* synthetic */ CoroutineScope W = CoroutineScopeKt.MainScope();
    @NotNull
    private final p X = r.a(CameraDetectionActivity$manuallyDetectIntroductionFragment$2.f54261a);
    /* access modifiers changed from: private */
    public boolean Y = true;
    /* access modifiers changed from: private */
    public boolean Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public float f54248b1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public float f54249b2;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public float f54250i1;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public float f54251i2;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public float f54252v1;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public float f54253v2;
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public float f54254w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f54255w3;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public float f54256x1;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public float f54257x2;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public float f54258y1;
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public float f54259y2;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity$a;", "", "", "CAMERA_DETECT_ANIM_LIGHT", "Ljava/lang/String;", "CAMERA_DETECT_ANIM_NIGHT", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity$b", "Lcom/google/android/material/appbar/AppBarLayout$Behavior$a;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AppBarLayout.Behavior.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f54260a;

        b(boolean z10) {
            this.f54260a = z10;
        }

        public boolean a(@NotNull AppBarLayout appBarLayout) {
            f0.p(appBarLayout, "appBarLayout");
            return this.f54260a;
        }
    }

    /* access modifiers changed from: private */
    public final void I3(boolean z10) {
        ((c) J1()).f66283d.setNestedScrollingEnabled(z10);
        ViewGroup.LayoutParams layoutParams = ((c) J1()).f66281b.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
        if (eVar.f() == null) {
            ((c) J1()).f66283d.postDelayed(new l(this, z10), 500);
            return;
        }
        CoordinatorLayout.c f10 = eVar.f();
        f0.n(f10, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.Behavior");
        ((AppBarLayout.Behavior) f10).L0(new b(z10));
    }

    /* access modifiers changed from: private */
    public static final void J3(CameraDetectionActivity cameraDetectionActivity, boolean z10) {
        f0.p(cameraDetectionActivity, "this$0");
        cameraDetectionActivity.I3(z10);
    }

    /* access modifiers changed from: private */
    public final CameraDetectionViewModel K3() {
        return (CameraDetectionViewModel) this.E3.getValue();
    }

    private final CameraDetectManuallyIntroductionFragment L3() {
        return (CameraDetectManuallyIntroductionFragment) this.X.getValue();
    }

    /* access modifiers changed from: private */
    public final int M3() {
        return getResources().getDimensionPixelSize(getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID));
    }

    /* access modifiers changed from: private */
    public final void N3() {
        if (this.Y || this.Z) {
            K3().stopDetect();
            ((c) J1()).f66281b.setExpanded(false);
            ((c) J1()).f66291l.setVisibility(0);
            ImageView imageView = ((c) J1()).f66290k;
            ArrayList<CameraDevicesItem> f10 = K3().getCameraDeviceList().f();
            f0.m(f10);
            imageView.setVisibility(f10.isEmpty() ? 0 : 8);
            I3(false);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y.a(this), (CoroutineContext) null, (CoroutineStart) null, new CameraDetectionActivity$handleDetectFinish$1(this, (kotlin.coroutines.c<? super CameraDetectionActivity$handleDetectFinish$1>) null), 3, (Object) null);
    }

    private final void O3() {
        ((c) J1()).f66281b.e(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void P3(CameraDetectionActivity cameraDetectionActivity, AppBarLayout appBarLayout, int i10) {
        f0.p(cameraDetectionActivity, "this$0");
        float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
        int i11 = (abs > 1.0f ? 1 : (abs == 1.0f ? 0 : -1));
        if (!(i11 == 0) || !cameraDetectionActivity.f54255w3) {
            ((c) cameraDetectionActivity.J1()).f66286g.setVisibility(4);
            if (abs == 0.0f) {
                cameraDetectionActivity.f54255w3 = true;
            }
        } else {
            ((c) cameraDetectionActivity.J1()).f66286g.setVisibility(0);
        }
        ((c) cameraDetectionActivity.J1()).f66287h.setAlpha(((float) 1) - abs);
        TPTextView tPTextView = ((c) cameraDetectionActivity.J1()).f66305z;
        f0.o(tPTextView, "viewBinding.tvSsidAnim");
        float f10 = cameraDetectionActivity.f54248b1;
        tPTextView.setX(f10 + ((cameraDetectionActivity.f54252v1 - f10) * abs));
        float f11 = cameraDetectionActivity.f54250i1;
        float f12 = (float) i10;
        tPTextView.setY((f11 + ((cameraDetectionActivity.f54256x1 - f11) * abs)) - f12);
        TextView textView = ((c) cameraDetectionActivity.J1()).f66304y;
        f0.o(textView, "viewBinding.tvProgressRadar");
        TextView textView2 = ((c) cameraDetectionActivity.J1()).f66301v;
        f0.o(textView2, "viewBinding.tvPercentRadar");
        TextView textView3 = ((c) cameraDetectionActivity.J1()).f66298s;
        f0.o(textView3, "viewBinding.tvPercentAnim");
        textView3.setX(textView2.getX() + ((cameraDetectionActivity.f54257x2 - textView2.getX()) * abs));
        float f13 = cameraDetectionActivity.f54254w2;
        textView3.setY((f13 + ((cameraDetectionActivity.f54259y2 - f13) * abs)) - f12);
        TextView textView4 = ((c) cameraDetectionActivity.J1()).f66302w;
        f0.o(textView4, "viewBinding.tvProgressAnim");
        textView4.setX(com.tplink.libtputility.platform.a.o(cameraDetectionActivity) ? textView3.getX() + ((float) textView2.getWidth()) + ((float) 10) : (textView3.getX() - ((float) textView.getWidth())) - ((float) 10));
        float f14 = cameraDetectionActivity.V1;
        textView4.setY((f14 + ((cameraDetectionActivity.f54251i2 - f14) * abs)) - f12);
        if (i11 == 0) {
            Boolean f15 = cameraDetectionActivity.K3().isScanning().f();
            f0.m(f15);
            if (!f15.booleanValue()) {
                cameraDetectionActivity.f4(false);
                return;
            }
        }
        if (cameraDetectionActivity.Z) {
            cameraDetectionActivity.f4(true);
        }
    }

    private final void Q3() {
        f1(((c) J1()).f66294o);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
        ((c) J1()).f66292m.setAnimation(ExtensionKt.I(this) ? M4 : E4);
        O3();
        this.O2 = new ac.b(new CameraDetectionActivity$initView$1(this));
        RecyclerView recyclerView = ((c) J1()).f66283d;
        ac.b bVar = this.O2;
        if (bVar == null) {
            f0.S("adapter");
            bVar = null;
        }
        recyclerView.setAdapter(bVar);
        Layer layer = ((c) J1()).f66300u;
        f0.o(layer, "viewBinding.tvPercentLy");
        g.g(layer).r(new CameraDetectionActivity$initView$2(this));
        Layer layer2 = ((c) J1()).f66297r;
        f0.o(layer2, "viewBinding.tvHeaderPercentLy");
        g.g(layer2).r(new CameraDetectionActivity$initView$3(this));
    }

    private final void R3() {
        super.y2(CameraDetectionActivity$observeWiFiChange$1.f54262a, new CameraDetectionActivity$observeWiFiChange$2(this), new CameraDetectionActivity$observeWiFiChange$3(this), new CameraDetectionActivity$observeWiFiChange$4(this));
    }

    /* access modifiers changed from: private */
    public final void S3() {
        this.Y = false;
        AppBarLayout appBarLayout = ((c) J1()).f66281b;
        f0.o(appBarLayout, "viewBinding.appbarLayout");
        appBarLayout.post(new k(appBarLayout, this));
    }

    /* access modifiers changed from: private */
    public static final void T3(AppBarLayout appBarLayout, CameraDetectionActivity cameraDetectionActivity) {
        f0.p(appBarLayout, "$appBarLayout");
        f0.p(cameraDetectionActivity, "this$0");
        int height = appBarLayout.getHeight();
        ViewGroup.LayoutParams layoutParams = ((c) cameraDetectionActivity.J1()).f66292m.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int i10 = ((ConstraintLayout.b) layoutParams).bottomMargin;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.5f});
        ofFloat.setDuration(500);
        ofFloat.addUpdateListener(new b(appBarLayout, height, cameraDetectionActivity, i10));
        ofFloat.start();
    }

    /* access modifiers changed from: private */
    public static final void U3(AppBarLayout appBarLayout, int i10, CameraDetectionActivity cameraDetectionActivity, int i11, ValueAnimator valueAnimator) {
        f0.p(appBarLayout, "$appBarLayout");
        f0.p(cameraDetectionActivity, "this$0");
        f0.p(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) (((float) i10) * floatValue);
        }
        appBarLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = ((c) cameraDetectionActivity.J1()).f66296q.getLayoutParams();
        f0.n(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams2;
        bVar.H = (((1.0f - floatValue) * 0.29000002f) / 0.5f) + 0.71f;
        ((c) cameraDetectionActivity.J1()).f66296q.setLayoutParams(bVar);
        ViewGroup.LayoutParams layoutParams3 = ((c) cameraDetectionActivity.J1()).f66292m.getLayoutParams();
        f0.n(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams3;
        float f10 = (float) i11;
        bVar2.bottomMargin = (int) (f10 + (((floatValue - 1.0f) * (0.0f - f10)) / -0.5f));
        ((c) cameraDetectionActivity.J1()).f66292m.setLayoutParams(bVar2);
        if (floatValue == 1.0f) {
            CoroutineLaunchExtensionKt.g(cameraDetectionActivity, 500, (CoroutineContext) null, (CoroutineStart) null, new CameraDetectionActivity$playScaleAnim$1$1$1(cameraDetectionActivity, (kotlin.coroutines.c<? super CameraDetectionActivity$playScaleAnim$1$1$1>) null), 6, (Object) null);
        }
    }

    private final void V3(boolean z10) {
        this.f54255w3 = false;
        ((c) J1()).f66291l.setVisibility(8);
        ((c) J1()).f66290k.setVisibility(8);
        ((c) J1()).f66293n.setProgress(0);
        if (!this.Z) {
            ((c) J1()).B.setVisibility(0);
            ((c) J1()).f66301v.setVisibility(0);
            ((c) J1()).f66304y.setVisibility(0);
            ((c) J1()).f66299t.setVisibility(0);
            ((c) J1()).f66303x.setVisibility(0);
        }
        if (!K3().isWiFiConnected(z10)) {
            ((c) J1()).f66284e.setVisibility(0);
            String string = getString(c.r.tools_network_scanner_no_wifi_connected);
            f0.o(string, "getString(R.string.tools…canner_no_wifi_connected)");
            t4(false, string);
        } else {
            ((ic.c) J1()).f66284e.setVisibility(8);
        }
        K3().getSsid(z10);
    }

    private final void W3() {
        ((ic.c) J1()).f66291l.setOnClickListener(new g(this));
        ((ic.c) J1()).f66282c.setOnClickListener(new h(this));
        ((ic.c) J1()).f66289j.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void X3(CameraDetectionActivity cameraDetectionActivity, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity", "setOnClickListener$lambda$2", new Object[]{view}))) {
            f0.p(cameraDetectionActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                h4(cameraDetectionActivity, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Y3(CameraDetectionActivity cameraDetectionActivity, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity", "setOnClickListener$lambda$4", new Object[]{view}))) {
            f0.p(cameraDetectionActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                cameraDetectionActivity.e4();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Z3(CameraDetectionActivity cameraDetectionActivity, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity", "setOnClickListener$lambda$6", new Object[]{view}))) {
            f0.p(cameraDetectionActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                cameraDetectionActivity.onBackPressed();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void a4(CameraDevicesItem cameraDevicesItem) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(c.r.tools_network_scanner_device_info).p(c.r.tools_common_done).f(c.l.tools_layout_camera_device_modal_fragment).g(new j(this, cameraDevicesItem));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void b4(CameraDetectionActivity cameraDetectionActivity, CameraDevicesItem cameraDevicesItem, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(cameraDetectionActivity, "this$0");
        f0.p(cameraDevicesItem, "$item");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        String string = cameraDetectionActivity.getString(c.r.tools_unknown);
        f0.o(string, "getString(R.string.tools_unknown)");
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view.findViewById(c.i.device_name);
        tPSingleLineItemView.setStartIcon(cameraDevicesItem.getType());
        String name = cameraDevicesItem.getName();
        boolean z10 = true;
        tPSingleLineItemView.setTitleText(name == null || name.length() == 0 ? cameraDetectionActivity.getString(c.r.tools_network_scanner_name_generic) : cameraDevicesItem.getName());
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view.findViewById(c.i.device_brand);
        String brand = cameraDevicesItem.getBrand();
        tPTwoLineItemView.setContentText(brand == null || brand.length() == 0 ? string : cameraDevicesItem.getBrand());
        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) view.findViewById(c.i.device_ip);
        String ip2 = cameraDevicesItem.getIp();
        if (!(ip2.length() == 0)) {
            string = ip2;
        }
        tPTwoLineItemView2.setContentText(string);
        String upperCase = cameraDevicesItem.getMac().toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (upperCase.length() != 0) {
            z10 = false;
        }
        if (!z10 && !u.u2(upperCase, "FF", false, 2, (Object) null)) {
            ((TPTwoLineItemView) view.findViewById(c.i.device_mac)).setContentText(u.k2(upperCase, ":", "-", false, 4, (Object) null));
        }
        ((TPSingleLineItemView) view.findViewById(c.i.click_item_ping_test)).setOnClickListener(new e(cameraDevicesItem));
        ((TPSingleLineItemView) view.findViewById(c.i.click_item_open_porter_check)).setOnClickListener(new f(cameraDevicesItem));
    }

    /* access modifiers changed from: private */
    public static final void c4(CameraDevicesItem cameraDevicesItem, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity", "showCameraDetailModalSheet$lambda$21$lambda$19", new Object[]{view}))) {
            f0.p(cameraDevicesItem, "$item");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PingTest.PAGER_SITUATION).withString("targetHost", cameraDevicesItem.getIp()).withString("from", "camera detect").navigation();
        }
    }

    /* access modifiers changed from: private */
    public static final void d4(CameraDevicesItem cameraDevicesItem, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/lib/networktoolsbox/ui/camera_detection/view/CameraDetectionActivity", "showCameraDetailModalSheet$lambda$21$lambda$20", new Object[]{view}))) {
            f0.p(cameraDevicesItem, "$item");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PortChecker.PAGER_MAIN).withString(ModuleType.MODULE_TYPE.IP_LOOK_UP, cameraDevicesItem.getIp()).withString("from", "camera detect").navigation();
        }
    }

    /* access modifiers changed from: private */
    public final void e4() {
        if (!L3().isAdded()) {
            CameraDetectManuallyIntroductionFragment L3 = L3();
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            L3.show(B0, "CameraDetectManuallyIntroductionFragment");
        }
    }

    private final void f4(boolean z10) {
        int i10 = z10 ? 0 : 4;
        ((ic.c) J1()).f66305z.setVisibility(i10);
        ((ic.c) J1()).f66302w.setVisibility(i10);
        ((ic.c) J1()).f66298s.setVisibility(i10);
        ((ic.c) J1()).B.setVisibility(4);
        ((ic.c) J1()).f66304y.setVisibility(4);
        ((ic.c) J1()).f66301v.setVisibility(4);
        ((ic.c) J1()).f66299t.setVisibility(4);
        ((ic.c) J1()).f66303x.setVisibility(4);
    }

    /* access modifiers changed from: private */
    public final void g4(boolean z10) {
        Boolean f10 = K3().isScanning().f();
        f0.m(f10);
        if (!f10.booleanValue()) {
            V3(z10);
            if (!K3().isWiFiConnected(z10)) {
                N3();
                return;
            }
            ((ic.c) J1()).f66281b.setExpanded(true);
            I3(this.Z);
            K3().startDetect(z10);
        }
    }

    static /* synthetic */ void h4(CameraDetectionActivity cameraDetectionActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        cameraDetectionActivity.g4(z10);
    }

    private final void i4() {
        W3();
        K3().isScanning().j(this, new m(new CameraDetectionActivity$subscribeToViewModel$1(this)));
        K3().getCameraDeviceListLiveData().j(this, new n(new CameraDetectionActivity$subscribeToViewModel$2(this)));
        K3().getErrorCodeLiveData().j(this, new o(CameraDetectionActivity$subscribeToViewModel$3.f54263a));
        K3().getCameraDeviceList().j(this, new p(new CameraDetectionActivity$subscribeToViewModel$4(this)));
        K3().getWifiConnectStatus().j(this, new q(new CameraDetectionActivity$subscribeToViewModel$5(this)));
        K3().getDeviceFoundStr().j(this, new r(new CameraDetectionActivity$subscribeToViewModel$6(this)));
        K3().getPlayScaleAnim().j(this, new c(new CameraDetectionActivity$subscribeToViewModel$7(this)));
    }

    /* access modifiers changed from: private */
    public static final void j4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ ic.c k3(CameraDetectionActivity cameraDetectionActivity) {
        return (ic.c) cameraDetectionActivity.J1();
    }

    /* access modifiers changed from: private */
    public static final void k4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void q4(String str) {
        ((ic.c) J1()).f66296q.setText(str);
        ((ic.c) J1()).f66295p.setText(str);
    }

    private final void r4(int i10) {
        ((ic.c) J1()).f66293n.setProgress(i10);
        ((ic.c) J1()).f66304y.setText(String.valueOf(i10));
        ((ic.c) J1()).f66303x.setText(String.valueOf(i10));
        ((ic.c) J1()).f66302w.setText(String.valueOf(i10));
        if (i10 == 100) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public final void s4(DeviceListData deviceListData) {
        K3().handleGetCameraList(deviceListData);
        r4(deviceListData.progress);
    }

    /* access modifiers changed from: private */
    public final void t4(boolean z10, String str) {
        int i10;
        Application application;
        ((ic.c) J1()).B.setText(str);
        ((ic.c) J1()).A.setText(str);
        ((ic.c) J1()).f66305z.setText(str);
        if (z10) {
            application = getApplication();
            i10 = c.h.tools_connected;
        } else {
            application = getApplication();
            i10 = c.h.tools_not_connected;
        }
        Drawable b10 = e.a.b(application, i10);
        if (b10 != null) {
            b10.setBounds(0, 0, b10.getMinimumWidth(), b10.getMinimumHeight());
        }
        ((ic.c) J1()).B.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
        ((ic.c) J1()).A.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
        ((ic.c) J1()).f66305z.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H3 */
    public ic.c t1(@Nullable Bundle bundle) {
        ic.c c10 = ic.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        Boolean f10 = K3().isScanning().f();
        if (f10 == null) {
            return false;
        }
        return f10.booleanValue();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_CAMERA_DETECT_QUIT, new CameraDetectionActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Q3();
        i4();
        h4(this, false, 1, (Object) null);
        R3();
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.W.getCoroutineContext();
    }
}
