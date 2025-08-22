package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.activity.result.g;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.c2;
import androidx.camera.core.i0;
import androidx.camera.view.CameraController;
import androidx.camera.view.PreviewView;
import androidx.camera.view.h;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import b.b;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.OcrAnalyzeResultBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.widget.OnboardingOcrTipSheet;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.MatterPayloadViewModel;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import gm.l;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import y8.o0;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00062\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002YZB\u0007¢\u0006\u0004\bW\u0010XJ\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\b\u0010\u0015\u001a\u00020\tH\u0002J\b\u0010\u0016\u001a\u00020\tH\u0002J\b\u0010\u0017\u001a\u00020\tH\u0002J\b\u0010\u0018\u001a\u00020\tH\u0002J\b\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\tH\u0002J\b\u0010\u001d\u001a\u00020\tH\u0014J\b\u0010\u001e\u001a\u00020\tH\u0014J\b\u0010\u001f\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\tH\u0016J\b\u0010!\u001a\u00020\tH\u0016J$\u0010(\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030)H\u0014J\b\u0010+\u001a\u00020\tH\u0014J\b\u0010,\u001a\u00020\tH\u0014J\b\u0010-\u001a\u00020\u0007H\u0016J\b\u0010.\u001a\u00020\tH\u0014R\u001c\u00102\u001a\n /*\u0004\u0018\u00010\u00130\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u00108R\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010O\u001a\u0004\bT\u0010U¨\u0006["}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/o0;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/MatterPayloadViewModel;", "", "x", "y", "", "showTap", "Lkotlin/d1;", "P1", "", "p2", "r2", "s2", "Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean;", "ocrAnalyzeResultBean", "b2", "Landroidx/activity/result/g;", "", "X1", "j2", "m2", "o2", "t2", "S1", "V1", "g2", "h2", "g1", "f1", "onResume", "onStop", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "U1", "Ljava/lang/Class;", "p1", "v1", "q1", "m", "r1", "kotlin.jvm.PlatformType", "n", "Ljava/lang/String;", "TAG", "Landroid/app/Dialog;", "o", "Landroid/app/Dialog;", "mInvalidDialog", "p", "Z", "mGoToSettings", "q", "analyzing", "", "r", "J", "startScanTime", "Ljava/util/concurrent/Executor;", "s", "Ljava/util/concurrent/Executor;", "analysisExecutor", "t", "ocrResultSkip", "Landroid/os/Vibrator;", "u", "Landroid/os/Vibrator;", "mVibrate", "v", "Landroidx/activity/result/g;", "launcher", "Landroidx/camera/view/h;", "w", "Lkotlin/p;", "W1", "()Landroidx/camera/view/h;", "cameraController", "Landroid/view/GestureDetector;", "a2", "()Landroid/view/GestureDetector;", "singleTapDetector", "<init>", "()V", "a", "b", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterPayloadScanFragment extends IoTBaseFragment<o0, MatterPayloadViewModel> {
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final a f41592y = new a((u) null);

    /* renamed from: z  reason: collision with root package name */
    private static c f41593z;

    /* renamed from: n  reason: collision with root package name */
    private final String f41594n = MatterPayloadScanFragment.class.getSimpleName();
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Dialog f41595o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f41596p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f41597q;

    /* renamed from: r  reason: collision with root package name */
    private long f41598r;
    @NotNull
    @SuppressLint({"RestrictedApi"})

    /* renamed from: s  reason: collision with root package name */
    private final Executor f41599s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f41600t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Vibrator f41601u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private g<String> f41602v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f41603w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final p f41604x;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment;", "a", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterPayloadScanFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
            MatterPayloadScanFragment matterPayloadScanFragment = new MatterPayloadScanFragment();
            matterPayloadScanFragment.setArguments(bundle);
            return matterPayloadScanFragment;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment$b;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapConfirmed", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment;", "a", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "weakContext", "<init>", "(Ljava/lang/ref/WeakReference;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    private static final class b extends GestureDetector.SimpleOnGestureListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<MatterPayloadScanFragment> f41605a;

        public b(@NotNull WeakReference<MatterPayloadScanFragment> weakReference) {
            f0.p(weakReference, "weakContext");
            this.f41605a = weakReference;
        }

        @NotNull
        public final WeakReference<MatterPayloadScanFragment> a() {
            return this.f41605a;
        }

        public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
            f0.p(motionEvent, "e");
            MatterPayloadScanFragment matterPayloadScanFragment = this.f41605a.get();
            if (matterPayloadScanFragment != null) {
                matterPayloadScanFragment.P1(motionEvent.getX(), motionEvent.getY(), true);
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    public MatterPayloadScanFragment() {
        Executor c10 = androidx.camera.core.impl.utils.executor.a.c();
        f0.o(c10, "ioExecutor()");
        this.f41599s = c10;
        this.f41603w = r.a(new MatterPayloadScanFragment$cameraController$2(this));
        this.f41604x = r.a(new MatterPayloadScanFragment$singleTapDetector$2(this));
    }

    /* access modifiers changed from: private */
    public final void P1(float f10, float f11, boolean z10) {
        if (N0() != null) {
            int i10 = (int) f10;
            int i11 = (int) f11;
            if (((o0) N0()).f53111e.getScanRect().contains(i10, i11)) {
                c2 b10 = ((o0) N0()).f53109c.getMeteringPointFactory().b(f10, f11);
                f0.o(b10, "viewBinding.previewView.…Factory.createPoint(x, y)");
                FocusMeteringAction c10 = new FocusMeteringAction.a(b10).e(3, TimeUnit.SECONDS).c();
                f0.o(c10, "Builder(meteringPoint) /…NDS)\n            .build()");
                if (z10) {
                    p2(i10, i11);
                }
                CameraControl k10 = W1().k();
                e3.a<i0> l10 = k10 != null ? k10.l(c10) : null;
                if (l10 != null) {
                    l10.addListener(new i(), ContextCompat.getMainExecutor(requireContext()));
                }
            }
        }
    }

    static /* synthetic */ void Q1(MatterPayloadScanFragment matterPayloadScanFragment, float f10, float f11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        matterPayloadScanFragment.P1(f10, f11, z10);
    }

    /* access modifiers changed from: private */
    public static final void R1() {
    }

    private final void S1() {
        W1().F0();
        W1().D0(this);
        ((o0) N0()).f53109c.setController(W1());
        J0().post(new s(this));
    }

    /* access modifiers changed from: private */
    public static final void T1(MatterPayloadScanFragment matterPayloadScanFragment) {
        f0.p(matterPayloadScanFragment, "this$0");
        matterPayloadScanFragment.r2();
    }

    /* access modifiers changed from: private */
    public final boolean V1(OcrAnalyzeResultBean ocrAnalyzeResultBean) {
        try {
            IotMatterInfoBean s10 = ((MatterPayloadViewModel) this.f41092j).s(ocrAnalyzeResultBean.getRawText());
            return s10 != null && s10.getDiscriminator() > 0 && s10.getSetupPinCode() > 0;
        } catch (Throwable th2) {
            String str = this.f41594n;
            td.a.g(str, "canParsePayload: " + th2);
            return false;
        }
    }

    private final h W1() {
        return (h) this.f41603w.getValue();
    }

    private final g<String> X1() {
        g<String> registerForActivityResult = registerForActivityResult(new b.m(), new j(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void Y1(MatterPayloadScanFragment matterPayloadScanFragment, Boolean bool) {
        f0.p(matterPayloadScanFragment, "this$0");
        if (f0.g(Boolean.TRUE, bool)) {
            matterPayloadScanFragment.S1();
            ((o0) matterPayloadScanFragment.N0()).f53109c.setOnTouchListener(new h(matterPayloadScanFragment));
            return;
        }
        matterPayloadScanFragment.j2();
    }

    /* access modifiers changed from: private */
    public static final boolean Z1(MatterPayloadScanFragment matterPayloadScanFragment, View view, MotionEvent motionEvent) {
        f0.p(matterPayloadScanFragment, "this$0");
        view.performClick();
        matterPayloadScanFragment.a2().onTouchEvent(motionEvent);
        return true;
    }

    private final GestureDetector a2() {
        return (GestureDetector) this.f41604x.getValue();
    }

    /* access modifiers changed from: private */
    public final void b2(OcrAnalyzeResultBean ocrAnalyzeResultBean) {
        try {
            this.f41094l.b().getMatterOnboardingBean().f(((MatterPayloadViewModel) this.f41092j).s(ocrAnalyzeResultBean.getRawText()));
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.V(this.f41094l);
                eVar.l();
            }
        } catch (Throwable th2) {
            String str = this.f41594n;
            td.a.g(str, "Unrecognized QR Code " + th2);
            m2();
        }
    }

    /* access modifiers changed from: private */
    public static final void c2(MatterPayloadScanFragment matterPayloadScanFragment, View view) {
        if (f41593z == null) {
            f41593z = new c();
        }
        if (!f41593z.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment", "initView$lambda$12", new Object[]{view}))) {
            f0.p(matterPayloadScanFragment, "this$0");
            matterPayloadScanFragment.m();
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(MatterPayloadScanFragment matterPayloadScanFragment, View view) {
        if (f41593z == null) {
            f41593z = new c();
        }
        if (!f41593z.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment", "initView$lambda$13", new Object[]{view}))) {
            f0.p(matterPayloadScanFragment, "this$0");
            MatterPayloadInputFragment a10 = MatterPayloadInputFragment.f41586n.a(matterPayloadScanFragment.f41094l);
            e<IoTOnboardingCriteria, OnboardingStep> eVar = matterPayloadScanFragment.f41095m;
            if (eVar != null) {
                eVar.g(a10, MatterPayloadInputFragment.class.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e2(MatterPayloadScanFragment matterPayloadScanFragment, View view) {
        ShapeableImageView shapeableImageView;
        String str;
        if (f41593z == null) {
            f41593z = new c();
        }
        if (!f41593z.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/special/MatterPayloadScanFragment", "initView$lambda$14", new Object[]{view}))) {
            f0.p(matterPayloadScanFragment, "this$0");
            Integer f10 = matterPayloadScanFragment.W1().y().f();
            boolean z10 = f10 != null && f10.intValue() == 0;
            ShapeableImageView shapeableImageView2 = ((o0) matterPayloadScanFragment.N0()).f53113g;
            if (z10) {
                shapeableImageView2.setImageResource(c.C0348c.mp_iot_svg_torch_on);
                shapeableImageView = ((o0) matterPayloadScanFragment.N0()).f53113g;
                s0 s0Var = s0.f92571a;
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{matterPayloadScanFragment.getString(c.i.mp_iot_talkback_flashlight), matterPayloadScanFragment.getString(c.k.common_on)}, 2));
            } else {
                shapeableImageView2.setImageResource(c.C0348c.mp_iot_svg_torch_off);
                shapeableImageView = ((o0) matterPayloadScanFragment.N0()).f53113g;
                s0 s0Var2 = s0.f92571a;
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{matterPayloadScanFragment.getString(c.i.mp_iot_talkback_flashlight), matterPayloadScanFragment.getString(c.k.common_off)}, 2));
            }
            f0.o(str, "format(format, *args)");
            shapeableImageView.setContentDescription(str);
            matterPayloadScanFragment.W1().i(z10);
        }
    }

    @JvmStatic
    @NotNull
    public static final MatterPayloadScanFragment f2(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41592y.a(cVar);
    }

    private final void g2() {
        ViewParent parent = ((o0) N0()).getRoot().getParent();
        String str = this.f41594n;
        td.a.l(str, "removeParentMarginTop:find id : " + c.d.fragment_content_view);
        while (parent instanceof ViewGroup) {
            String str2 = this.f41594n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("removeParentMarginTop:parent id : ");
            ViewGroup viewGroup = (ViewGroup) parent;
            sb2.append(viewGroup.getId());
            td.a.l(str2, sb2.toString());
            if (c.d.fragment_content_view == viewGroup.getId() && (parent instanceof TPImmersiveCoordinatorLayout)) {
                ((TPImmersiveCoordinatorLayout) parent).c0(c.d.toolbar);
            }
            parent = viewGroup.getParent();
        }
    }

    private final void h2() {
        ViewParent b10 = ((o0) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String str = this.f41594n;
        td.a.l(str, "resetParentMarginTop:find id : " + c.d.fragment_content_view);
        ViewParent viewParent = b10;
        while (viewParent instanceof ViewGroup) {
            String str2 = this.f41594n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("resetParentMarginTop:parent id : ");
            ViewGroup viewGroup = (ViewGroup) viewParent;
            sb2.append(viewGroup.getId());
            td.a.l(str2, sb2.toString());
            if (c.d.fragment_content_view == viewGroup.getId() && (viewParent instanceof TPImmersiveCoordinatorLayout)) {
                ((TPImmersiveCoordinatorLayout) viewParent).b0();
            }
            ViewParent parent = viewGroup.getParent();
            f0.o(parent, "parent.parent");
            viewParent = parent;
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void j2() {
        x2.b bVar = new x2.b(requireContext());
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        bVar.n(b7.a.a(requireContext)).B(c.i.mp_iot_common_go_to_settings, new l(this)).d(false).r(c.k.common_cancel, new m(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void k2(MatterPayloadScanFragment matterPayloadScanFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterPayloadScanFragment, "this$0");
        matterPayloadScanFragment.f41596p = true;
        matterPayloadScanFragment.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + matterPayloadScanFragment.requireContext().getPackageName())));
    }

    /* access modifiers changed from: private */
    public static final void l2(MatterPayloadScanFragment matterPayloadScanFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterPayloadScanFragment, "this$0");
        matterPayloadScanFragment.f41095m.t();
    }

    /* access modifiers changed from: private */
    public final void m2() {
        ((o0) N0()).f53113g.setImageResource(c.C0348c.mp_iot_svg_torch_off);
        ShapeableImageView shapeableImageView = ((o0) N0()).f53113g;
        s0 s0Var = s0.f92571a;
        String format = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{getString(c.i.mp_iot_talkback_flashlight), getString(c.k.common_off)}, 2));
        f0.o(format, "format(format, *args)");
        shapeableImageView.setContentDescription(format);
        Dialog dialog = this.f41595o;
        if (dialog == null || !dialog.isShowing()) {
            this.f41595o = new x2.b(requireContext()).m(c.i.mp_iot_ocr_invalid_qr_code).B(c.i.mp_iot_common_try_again, new o(this)).d(false).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(MatterPayloadScanFragment matterPayloadScanFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterPayloadScanFragment, "this$0");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        matterPayloadScanFragment.r2();
    }

    private final void o2() {
        OnboardingOcrTipSheet onboardingOcrTipSheet = new OnboardingOcrTipSheet();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        onboardingOcrTipSheet.show(childFragmentManager, OnboardingOcrTipSheet.class.getName());
    }

    private final void p2(int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(-2, -2);
        ImageView imageView = new ImageView(requireContext());
        imageView.setImageResource(c.C0348c.mp_iot_shape_ocr_focus_view);
        int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_all_dp_48);
        popupWindow.setContentView(imageView);
        int i12 = dimensionPixelSize / 2;
        popupWindow.showAsDropDown(((o0) N0()).f53109c, i10 - i12, i11 - i12);
        ((o0) N0()).f53109c.postDelayed(new n(popupWindow), 600);
    }

    /* access modifiers changed from: private */
    public static final void q2(PopupWindow popupWindow) {
        f0.p(popupWindow, "$popupWindow");
        popupWindow.dismiss();
    }

    private final void r2() {
        if (this.f41597q) {
            CameraController controller = ((o0) N0()).f53109c.getController();
            if (controller != null) {
                controller.f();
            }
        } else {
            int width = ((o0) N0()).f53111e.getScanRect().width();
            int height = ((o0) N0()).f53111e.getScanRect().height();
            if (width > 0 && height > 0) {
                Q1(this, (float) (width / 2), (float) (height / 2), false, 4, (Object) null);
            }
            CameraController controller2 = ((o0) N0()).f53109c.getController();
            if (controller2 != null) {
                Executor executor = this.f41599s;
                Rect scanRect = ((o0) N0()).f53111e.getScanRect();
                PreviewView previewView = ((o0) N0()).f53109c;
                f0.o(previewView, "viewBinding.previewView");
                controller2.X(executor, ((MatterPayloadViewModel) this.f41092j).o(scanRect, previewView));
            }
        }
        this.f41597q = !this.f41597q;
    }

    /* access modifiers changed from: private */
    public final void s2() {
        this.f41597q = false;
        CameraController controller = ((o0) N0()).f53109c.getController();
        if (controller != null) {
            controller.f();
        }
        CameraController controller2 = ((o0) N0()).f53109c.getController();
        if (controller2 != null) {
            controller2.i(false);
        }
        ((o0) N0()).f53109c.playSoundEffect(0);
    }

    /* access modifiers changed from: private */
    public final void t2() {
        Vibrator vibrator;
        Object systemService = requireContext().getSystemService("vibrator");
        f0.n(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator2 = (Vibrator) systemService;
        this.f41601u = vibrator2;
        boolean z10 = false;
        if (vibrator2 != null && vibrator2.hasVibrator()) {
            z10 = true;
        }
        if (z10 && (vibrator = this.f41601u) != null) {
            vibrator.vibrate(300);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U1 */
    public o0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        o0 d10 = o0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        h2();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        g2();
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.e();
        }
        e<IoTOnboardingCriteria, OnboardingStep> eVar2 = this.f41095m;
        if (eVar2 == null) {
            return true;
        }
        eVar2.t();
        return true;
    }

    public void onDestroy() {
        super.onDestroy();
        Vibrator vibrator = this.f41601u;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }

    public void onResume() {
        super.onResume();
        this.f41598r = System.currentTimeMillis();
        if (this.f41596p) {
            this.f41596p = false;
            g<String> gVar = this.f41602v;
            if (gVar != null) {
                gVar.b("android.permission.CAMERA");
            }
        }
    }

    public void onStop() {
        super.onStop();
        W1().i(false);
        ((o0) N0()).f53113g.setImageResource(c.C0348c.mp_iot_svg_torch_off);
        ShapeableImageView shapeableImageView = ((o0) N0()).f53113g;
        s0 s0Var = s0.f92571a;
        String format = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{getString(c.i.mp_iot_talkback_flashlight), getString(c.k.common_off)}, 2));
        f0.o(format, "format(format, *args)");
        shapeableImageView.setContentDescription(format);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<MatterPayloadViewModel> p1() {
        return MatterPayloadViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f41093k = this.f41094l.b().getDeviceModel();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        ((o0) N0()).f53112f.f22378b.setTitle(getString(c.i.mp_iot_scan_a_setup_code));
        ((o0) N0()).f53112f.f22378b.setTitleCentered(true);
        ((o0) N0()).f53112f.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start_surface);
        ((o0) N0()).f53112f.f22378b.setTitleTextColor(ContextCompat.getColor(requireContext(), b.e.tpds_color_on_primary));
        ((o0) N0()).f53112f.f22378b.setNavigationOnClickListener(new p(this));
        ((o0) N0()).f53108b.setVisibility(this.f41600t ? 8 : 0);
        ((o0) N0()).f53108b.setOnClickListener(new q(this));
        ShapeableImageView shapeableImageView = ((o0) N0()).f53113g;
        s0 s0Var = s0.f92571a;
        String format = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, Arrays.copyOf(new Object[]{getString(c.i.mp_iot_talkback_flashlight), getString(c.k.common_off)}, 2));
        f0.o(format, "format(format, *args)");
        shapeableImageView.setContentDescription(format);
        ((o0) N0()).f53113g.setOnClickListener(new r(this));
        g<String> X1 = X1();
        this.f41602v = X1;
        if (X1 != null) {
            X1.b("android.permission.CAMERA");
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((MatterPayloadViewModel) this.f41092j).m().j(this, new k(new MatterPayloadScanFragment$setViewModel$1(this)));
    }
}
