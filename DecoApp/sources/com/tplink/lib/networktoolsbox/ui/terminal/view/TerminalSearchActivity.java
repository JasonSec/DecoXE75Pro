package com.tplink.lib.networktoolsbox.ui.terminal.view;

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
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.terminal.TerminalSearchDeviceAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.f;
import com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel;
import gm.l;
import ic.q;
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
import sb.c;
import sb.d;

@Route(path = "/terminal/Main")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 _2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b]\u0010^J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\rH\u0002J\u0012\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u0012\u0010)\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\b\u0010*\u001a\u00020\rH\u0014J\b\u0010+\u001a\u00020\u0004H\u0014J\b\u0010,\u001a\u00020\u0004H\u0014R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u00103R\u0016\u00106\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00103R\u0016\u0010<\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010B\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010D\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u00103R\u0016\u0010H\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u00103R\u0016\u0010J\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u00103R\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010.R\u0016\u0010R\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010.R\u001b\u0010X\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/q;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "U3", "V3", "", "M3", "Z3", "S3", "P3", "R3", "", "connected", "k4", "N3", "O3", "c4", "m4", "", "ssid", "x4", "str", "u4", "enable", "J3", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceListData;", "deviceListData", "w4", "progress", "v4", "Y3", "Lcom/tplink/lib/networktoolsbox/common/model/terminal/TerminalItem;", "scanDevice", "f4", "boolean", "j4", "Landroid/os/Bundle;", "savedInstanceState", "I3", "e2", "O1", "Z1", "onDestroy", "X", "Z", "playScaleAnimFinish", "Y", "needPlayScaleAnim", "", "F", "ssidTvStartX", "b1", "ssidTvStartY", "i1", "ssidTvEndX", "v1", "ssidTvEndY", "x1", "progressTvStartX", "y1", "progressTvStartY", "V1", "progressTvEndX", "b2", "progressTvEndY", "i2", "percentTvStartX", "v2", "percentTvStartY", "w2", "percentTvEndX", "x2", "percentTvEndY", "Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter;", "y2", "Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter;", "scanRvAdapter", "O2", "initWifiObserve", "V2", "hasResetView", "Lcom/tplink/lib/networktoolsbox/ui/terminal/viewModel/TerminalSearchViewModel;", "w3", "Lkotlin/p;", "L3", "()Lcom/tplink/lib/networktoolsbox/ui/terminal/viewModel/TerminalSearchViewModel;", "mViewModel", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "E3", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TerminalSearchActivity extends BaseActivity<q> implements CoroutineScope {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "lottie_files/device_search_night.json";
    private static final int G5 = 201;
    @NotNull
    private static final String M3 = "lottie_files/device_search.json";
    private static final int M4 = 199;
    private static c M5 = null;
    private static final int S4 = 200;
    /* access modifiers changed from: private */
    public boolean O2;
    /* access modifiers changed from: private */
    public float V1;
    private boolean V2;
    private final /* synthetic */ CoroutineScope W = CoroutineScopeKt.MainScope();
    /* access modifiers changed from: private */
    public boolean X;
    /* access modifiers changed from: private */
    public boolean Y = true;
    /* access modifiers changed from: private */
    public float Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public float f54786b1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public float f54787b2;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public float f54788i1;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public float f54789i2;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public float f54790v1;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public float f54791v2;
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public float f54792w2;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private final p f54793w3 = r.a(new TerminalSearchActivity$mViewModel$2(this));
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public float f54794x1;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public float f54795x2;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public float f54796y1;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    public TerminalSearchDeviceAdapter f54797y2;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity$a;", "", "", "REQUEST_CODE_LOCATION_PERMISSION", "I", "REQUEST_GPS_SETTING", "REQUEST_PERMISSION_SETTING", "", "TERMINAL_SEARCH_ANIM_LIGHT", "Ljava/lang/String;", "TERMINAL_SEARCH_ANIM_NIGHT", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity$b", "Lcom/google/android/material/appbar/AppBarLayout$Behavior$a;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AppBarLayout.Behavior.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f54798a;

        b(boolean z10) {
            this.f54798a = z10;
        }

        public boolean a(@NotNull AppBarLayout appBarLayout) {
            f0.p(appBarLayout, "appBarLayout");
            return this.f54798a;
        }
    }

    /* access modifiers changed from: private */
    public final void J3(boolean z10) {
        ((q) J1()).f66677j.setNestedScrollingEnabled(z10);
        ViewGroup.LayoutParams layoutParams = ((q) J1()).f66678k.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
        if (eVar.f() == null) {
            ((q) J1()).f66677j.postDelayed(new j(this, z10), 500);
            return;
        }
        CoordinatorLayout.c f10 = eVar.f();
        f0.n(f10, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.Behavior");
        ((AppBarLayout.Behavior) f10).L0(new b(z10));
    }

    /* access modifiers changed from: private */
    public static final void K3(TerminalSearchActivity terminalSearchActivity, boolean z10) {
        f0.p(terminalSearchActivity, "this$0");
        terminalSearchActivity.J3(z10);
    }

    /* access modifiers changed from: private */
    public final TerminalSearchViewModel L3() {
        return (TerminalSearchViewModel) this.f54793w3.getValue();
    }

    /* access modifiers changed from: private */
    public final int M3() {
        return getResources().getDimensionPixelSize(getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID));
    }

    private final void N3() {
        J3(this.X);
        ((q) J1()).f66678k.setExpanded(true);
        ((q) J1()).f66673f.A();
        L3().startScanClient();
    }

    /* access modifiers changed from: private */
    public final void O3() {
        if (this.Y || this.X) {
            L3().stopScanClient();
            TerminalSearchDeviceAdapter terminalSearchDeviceAdapter = this.f54797y2;
            if (terminalSearchDeviceAdapter != null) {
                terminalSearchDeviceAdapter.l(false);
            }
            ((q) J1()).f66678k.setExpanded(false);
            ((q) J1()).f66672e.setVisibility(0);
            int i10 = 8;
            ((q) J1()).f66691x.setVisibility(L3().isCameraFound() ? 0 : 8);
            ImageView imageView = ((q) J1()).f66671d;
            TerminalSearchDeviceAdapter terminalSearchDeviceAdapter2 = this.f54797y2;
            if (terminalSearchDeviceAdapter2 != null && terminalSearchDeviceAdapter2.f() == 0) {
                i10 = 0;
            }
            imageView.setVisibility(i10);
            J3(false);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y.a(this), (CoroutineContext) null, (CoroutineStart) null, new TerminalSearchActivity$handleScanFinish$1(this, (kotlin.coroutines.c<? super TerminalSearchActivity$handleScanFinish$1>) null), 3, (Object) null);
    }

    private final void P3() {
        ((q) J1()).f66678k.e(new m(this));
    }

    /* access modifiers changed from: private */
    public static final void Q3(TerminalSearchActivity terminalSearchActivity, AppBarLayout appBarLayout, int i10) {
        f0.p(terminalSearchActivity, "this$0");
        float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
        int i11 = (abs > 1.0f ? 1 : (abs == 1.0f ? 0 : -1));
        if (!(i11 == 0) || !terminalSearchActivity.V2) {
            ((q) terminalSearchActivity.J1()).f66669b.setVisibility(4);
            if (abs == 0.0f) {
                terminalSearchActivity.V2 = true;
            }
        } else {
            ((q) terminalSearchActivity.J1()).f66669b.setVisibility(0);
        }
        ((q) terminalSearchActivity.J1()).f66670c.setAlpha(1.0f - abs);
        TPTextView tPTextView = ((q) terminalSearchActivity.J1()).f66692y;
        f0.o(tPTextView, "viewBinding.tvSsidAnim");
        float f10 = terminalSearchActivity.Z;
        tPTextView.setX(f10 + ((terminalSearchActivity.f54788i1 - f10) * abs));
        float f11 = terminalSearchActivity.f54786b1;
        float f12 = (float) i10;
        tPTextView.setY((f11 + ((terminalSearchActivity.f54790v1 - f11) * abs)) - f12);
        TextView textView = ((q) terminalSearchActivity.J1()).f66690w;
        f0.o(textView, "viewBinding.tvProgressRadar");
        TextView textView2 = ((q) terminalSearchActivity.J1()).f66687t;
        f0.o(textView2, "viewBinding.tvPercentRadar");
        TextView textView3 = ((q) terminalSearchActivity.J1()).f66684q;
        f0.o(textView3, "viewBinding.tvPercentAnim");
        textView3.setX(textView2.getX() + ((terminalSearchActivity.f54792w2 - textView2.getX()) * abs));
        float f13 = terminalSearchActivity.f54791v2;
        textView3.setY((f13 + ((terminalSearchActivity.f54795x2 - f13) * abs)) - f12);
        TextView textView4 = ((q) terminalSearchActivity.J1()).f66688u;
        f0.o(textView4, "viewBinding.tvProgressAnim");
        textView4.setX(com.tplink.libtputility.platform.a.o(terminalSearchActivity) ? textView3.getX() + ((float) textView2.getWidth()) + ((float) 10) : (textView3.getX() - ((float) textView.getWidth())) - ((float) 10));
        float f14 = terminalSearchActivity.f54796y1;
        textView4.setY((f14 + ((terminalSearchActivity.f54787b2 - f14) * abs)) - f12);
        if (i11 == 0) {
            Boolean f15 = terminalSearchActivity.L3().getIsScanningLiveData().f();
            f0.m(f15);
            if (!f15.booleanValue()) {
                terminalSearchActivity.j4(false);
                return;
            }
        }
        if (terminalSearchActivity.X) {
            terminalSearchActivity.j4(true);
        }
    }

    private final void R3() {
        f1(((q) J1()).f66680m);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void S3() {
        R3();
        ((q) J1()).f66673f.setAnimation(ExtensionKt.I(this) ? E4 : M3);
        P3();
        TerminalSearchDeviceAdapter terminalSearchDeviceAdapter = new TerminalSearchDeviceAdapter();
        this.f54797y2 = terminalSearchDeviceAdapter;
        terminalSearchDeviceAdapter.k(new i(this));
        ((q) J1()).f66677j.setAdapter(this.f54797y2);
        Z3();
        Layer layer = ((q) J1()).f66686s;
        f0.o(layer, "viewBinding.tvPercentLy");
        g.g(layer).r(new TerminalSearchActivity$initView$2(this));
        Layer layer2 = ((q) J1()).f66683p;
        f0.o(layer2, "viewBinding.tvHeaderPercentLy");
        g.g(layer2).r(new TerminalSearchActivity$initView$3(this));
    }

    /* access modifiers changed from: private */
    public static final void T3(TerminalSearchActivity terminalSearchActivity, View view) {
        f0.p(terminalSearchActivity, "this$0");
        if (view != null) {
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem");
            terminalSearchActivity.f4((TerminalItem) tag);
        }
    }

    private final void U3() {
        super.y2(TerminalSearchActivity$observeWiFiChange$1.f54799a, new TerminalSearchActivity$observeWiFiChange$2(this), new TerminalSearchActivity$observeWiFiChange$3(this), new TerminalSearchActivity$observeWiFiChange$4(this));
    }

    /* access modifiers changed from: private */
    public final void V3() {
        this.Y = false;
        ((q) J1()).f66678k.post(new k(this));
    }

    /* access modifiers changed from: private */
    public static final void W3(TerminalSearchActivity terminalSearchActivity) {
        f0.p(terminalSearchActivity, "this$0");
        int height = ((q) terminalSearchActivity.J1()).f66678k.getHeight();
        ViewGroup.LayoutParams layoutParams = ((q) terminalSearchActivity.J1()).f66673f.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int i10 = ((ConstraintLayout.b) layoutParams).bottomMargin;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.5f});
        ofFloat.setDuration(500);
        ofFloat.addUpdateListener(new f(terminalSearchActivity, height, i10));
        ofFloat.start();
    }

    /* access modifiers changed from: private */
    public static final void X3(TerminalSearchActivity terminalSearchActivity, int i10, int i11, ValueAnimator valueAnimator) {
        f0.p(terminalSearchActivity, "this$0");
        f0.p(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((q) terminalSearchActivity.J1()).f66678k.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) (((float) i10) * floatValue);
        }
        ((q) terminalSearchActivity.J1()).f66678k.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = ((q) terminalSearchActivity.J1()).f66682o.getLayoutParams();
        f0.n(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams2;
        bVar.H = (((1.0f - floatValue) * 0.29000002f) / 0.5f) + 0.71f;
        ((q) terminalSearchActivity.J1()).f66682o.setLayoutParams(bVar);
        ViewGroup.LayoutParams layoutParams3 = ((q) terminalSearchActivity.J1()).f66673f.getLayoutParams();
        f0.n(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams3;
        float f10 = (float) i11;
        bVar2.bottomMargin = (int) (f10 + (((floatValue - 1.0f) * (0.0f - f10)) / -0.5f));
        ((q) terminalSearchActivity.J1()).f66673f.setLayoutParams(bVar2);
        if (floatValue == 1.0f) {
            CoroutineLaunchExtensionKt.g(terminalSearchActivity, 500, (CoroutineContext) null, (CoroutineStart) null, new TerminalSearchActivity$playScaleAnim$1$1$1(terminalSearchActivity, (kotlin.coroutines.c<? super TerminalSearchActivity$playScaleAnim$1$1$1>) null), 6, (Object) null);
        }
    }

    private final void Y3(boolean z10) {
        this.V2 = false;
        ((q) J1()).f66672e.setVisibility(8);
        ((q) J1()).f66671d.setVisibility(8);
        ((q) J1()).f66675h.setProgress(0);
        ((q) J1()).f66691x.setVisibility(8);
        if (!this.X) {
            ((q) J1()).A.setVisibility(0);
            ((q) J1()).f66687t.setVisibility(0);
            ((q) J1()).f66690w.setVisibility(0);
            ((q) J1()).f66685r.setVisibility(0);
            ((q) J1()).f66689v.setVisibility(0);
        }
        if (!L3().isWiFiConnected(z10)) {
            ((q) J1()).f66674g.setVisibility(0);
            String string = getString(c.r.tools_network_scanner_no_wifi_connected);
            f0.o(string, "getString(R.string.tools…canner_no_wifi_connected)");
            x4(false, string);
        } else {
            ((q) J1()).f66674g.setVisibility(8);
        }
        L3().getSsid(z10);
        TerminalSearchDeviceAdapter terminalSearchDeviceAdapter = this.f54797y2;
        if (terminalSearchDeviceAdapter != null) {
            terminalSearchDeviceAdapter.l(true);
        }
    }

    private final void Z3() {
        ((q) J1()).f66672e.setOnClickListener(new d(this));
        ((q) J1()).f66691x.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void a4(TerminalSearchActivity terminalSearchActivity, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(d.b("com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity", "setOnClickListener$lambda$3", new Object[]{view}))) {
            f0.p(terminalSearchActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                l4(terminalSearchActivity, false, 1, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b4(TerminalSearchActivity terminalSearchActivity, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(d.b("com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity", "setOnClickListener$lambda$5", new Object[]{view}))) {
            f0.p(terminalSearchActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                terminalSearchActivity.c4();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void c4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).G(c.r.tools_network_scanner_camera_found).m(c.h.tools_close_black_normal).F(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog).f(c.l.tools_layout_network_scanner_camera_found).g(new l(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "CameraTipDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void d4(TerminalSearchActivity terminalSearchActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(terminalSearchActivity, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        ((MaterialButton) view.findViewById(c.i.tv_detect)).setOnClickListener(new a(tPModalBottomSheet, terminalSearchActivity));
    }

    /* access modifiers changed from: private */
    public static final void e4(TPModalBottomSheet tPModalBottomSheet, TerminalSearchActivity terminalSearchActivity, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(d.b("com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity", "showCameraFoundModalBottomSheet$lambda$10$lambda$9", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            f0.p(terminalSearchActivity, "this$0");
            tPModalBottomSheet.dismiss();
            ExtensionKt.h(terminalSearchActivity, new String[]{"android.permission.CAMERA"}, TerminalSearchActivity$showCameraFoundModalBottomSheet$1$1$1.f54800a).b(TerminalSearchActivity$showCameraFoundModalBottomSheet$1$1$2.f54801a);
        }
    }

    private final void f4(TerminalItem terminalItem) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().G(c.r.tools_network_scanner_device_info).p(c.r.tools_common_done).f(c.l.tools_layout_scanner_device_modal_fragment).g(new c(this, terminalItem));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void g4(TerminalSearchActivity terminalSearchActivity, TerminalItem terminalItem, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(terminalSearchActivity, "this$0");
        f0.p(terminalItem, "$scanDevice");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        String string = terminalSearchActivity.getString(c.r.tools_unknown);
        f0.o(string, "getString(R.string.tools_unknown)");
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view.findViewById(c.i.device_name);
        tPSingleLineItemView.setStartIcon(terminalItem.getTypeDrawable());
        String name = terminalItem.getName();
        boolean z10 = true;
        tPSingleLineItemView.setTitleText(name == null || name.length() == 0 ? terminalSearchActivity.getString(c.r.tools_network_scanner_name_generic) : terminalItem.getName());
        f.a aVar = f.f54087a;
        Integer valueOf = Integer.valueOf(terminalItem.getType());
        Application application = terminalSearchActivity.getApplication();
        f0.o(application, "application");
        ((TPTwoLineItemView) view.findViewById(c.i.device_type)).setContentText(aVar.a(valueOf, application));
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view.findViewById(c.i.device_brand);
        String brand = terminalItem.getBrand();
        tPTwoLineItemView.setContentText(brand == null || brand.length() == 0 ? string : terminalItem.getBrand());
        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) view.findViewById(c.i.device_ip);
        String ip2 = terminalItem.getIp();
        if (!(ip2.length() == 0)) {
            string = ip2;
        }
        tPTwoLineItemView2.setContentText(string);
        String upperCase = terminalItem.getMac().toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (upperCase.length() != 0) {
            z10 = false;
        }
        if (!z10 && !u.u2(upperCase, "FF", false, 2, (Object) null)) {
            ((TPTwoLineItemView) view.findViewById(c.i.device_mac)).setContentText(u.k2(upperCase, ":", "-", false, 4, (Object) null));
        }
        ((TPSingleLineItemView) view.findViewById(c.i.click_item_ping_test)).setOnClickListener(new g(terminalItem));
        ((TPSingleLineItemView) view.findViewById(c.i.click_item_open_porter_check)).setOnClickListener(new h(terminalItem));
    }

    /* access modifiers changed from: private */
    public static final void h4(TerminalItem terminalItem, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(d.b("com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity", "showDeviceDetailModalBottomSheet$lambda$23$lambda$21", new Object[]{view}))) {
            f0.p(terminalItem, "$scanDevice");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PingTest.PAGER_SITUATION).withString("targetHost", terminalItem.getIp()).withString("from", "device scan").navigation();
        }
    }

    /* access modifiers changed from: private */
    public static final void i4(TerminalItem terminalItem, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(d.b("com/tplink/lib/networktoolsbox/ui/terminal/view/TerminalSearchActivity", "showDeviceDetailModalBottomSheet$lambda$23$lambda$22", new Object[]{view}))) {
            f0.p(terminalItem, "$scanDevice");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PortChecker.PAGER_MAIN).withString(ModuleType.MODULE_TYPE.IP_LOOK_UP, terminalItem.getIp()).withString("from", "device scan").navigation();
        }
    }

    private final void j4(boolean z10) {
        int i10 = z10 ? 0 : 4;
        ((q) J1()).f66692y.setVisibility(i10);
        ((q) J1()).f66688u.setVisibility(i10);
        ((q) J1()).f66684q.setVisibility(i10);
        ((q) J1()).A.setVisibility(4);
        ((q) J1()).f66690w.setVisibility(4);
        ((q) J1()).f66687t.setVisibility(4);
        ((q) J1()).f66685r.setVisibility(4);
        ((q) J1()).f66689v.setVisibility(4);
    }

    /* access modifiers changed from: private */
    public final void k4(boolean z10) {
        Boolean f10 = L3().getIsScanningLiveData().f();
        f0.m(f10);
        if (!f10.booleanValue()) {
            Y3(z10);
            if (L3().isWiFiConnected(z10)) {
                ((q) J1()).f66674g.setVisibility(8);
                N3();
                return;
            }
            ((q) J1()).f66674g.setVisibility(0);
            O3();
        }
    }

    static /* synthetic */ void l4(TerminalSearchActivity terminalSearchActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        terminalSearchActivity.k4(z10);
    }

    public static final /* synthetic */ q m3(TerminalSearchActivity terminalSearchActivity) {
        return (q) terminalSearchActivity.J1();
    }

    private final void m4() {
        L3().getIsScanningLiveData().j(this, new n(new TerminalSearchActivity$subscribeToViewModel$1(this)));
        L3().getScanDeviceLiveData().j(this, new o(new TerminalSearchActivity$subscribeToViewModel$2(this)));
        L3().getDeviceListLiveData().j(this, new p(new TerminalSearchActivity$subscribeToViewModel$3(this)));
        L3().getWifiConnectStatusLiveData().j(this, new q(new TerminalSearchActivity$subscribeToViewModel$4(this)));
        L3().getDeviceFoundStrLiveData().j(this, new r(new TerminalSearchActivity$subscribeToViewModel$5(this)));
        L3().getPlayScaleAnimLiveData().j(this, new s(new TerminalSearchActivity$subscribeToViewModel$6(this)));
        L3().getUiEvent().b().j(this, new b(TerminalSearchActivity$subscribeToViewModel$7.f54802a));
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
    public static final void q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void u4(String str) {
        ((q) J1()).f66682o.setText(str);
        ((q) J1()).f66681n.setText(str);
    }

    private final void v4(int i10) {
        ((q) J1()).f66675h.setProgress(i10);
        ((q) J1()).f66690w.setText(String.valueOf(i10));
        ((q) J1()).f66689v.setText(String.valueOf(i10));
        ((q) J1()).f66688u.setText(String.valueOf(i10));
        if (i10 == 100) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public final void w4(DeviceListData deviceListData) {
        L3().handleGetDeviceList(deviceListData);
        v4(deviceListData.progress);
    }

    /* access modifiers changed from: private */
    public final void x4(boolean z10, String str) {
        int i10;
        Application application;
        ((q) J1()).A.setText(str);
        ((q) J1()).f66693z.setText(str);
        ((q) J1()).f66692y.setText(str);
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
        ((q) J1()).A.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
        ((q) J1()).f66693z.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
        ((q) J1()).f66692y.setCompoundDrawables((Drawable) null, (Drawable) null, b10, (Drawable) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I3 */
    public q t1(@Nullable Bundle bundle) {
        q c10 = q.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        Boolean f10 = L3().getIsScanningLiveData().f();
        if (f10 == null) {
            return false;
        }
        return f10.booleanValue();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_DEVICE_SCAN_QUIT, new TerminalSearchActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        com.tplink.lib.networktoolsbox.common.base.q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        S3();
        m4();
        l4(this, false, 1, (Object) null);
        U3();
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.W.getCoroutineContext();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        L3().stopScanClient();
    }
}
