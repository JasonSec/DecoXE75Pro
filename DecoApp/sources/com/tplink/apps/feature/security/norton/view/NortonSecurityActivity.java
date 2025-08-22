package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.data.security.norton.model.WirelessType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter;
import com.tplink.apps.feature.security.norton.analysis.NortonAnalysis;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.NortonSecurityViewModel;
import com.tplink.apps.feature.subscription.view.BillingPage;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pb.b;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0012\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u001e\u0010#\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fR\u001b\u0010*\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00101¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/NortonSecurityActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lq8/c;", "Lkotlin/d1;", "I2", "K2", "F2", "", "isScan", "S2", "P2", "H2", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "bean", "W2", "", "tipsNum", "V2", "risksNum", "U2", "T2", "G2", "J2", "E2", "Landroid/os/Bundle;", "savedInstanceState", "B2", "e2", "onBackPressed", "", "fileName", "Lorg/libpag/PAGView;", "pagView", "Landroid/content/Context;", "context", "O2", "C2", "Lcom/tplink/apps/feature/security/norton/viewmodel/NortonSecurityViewModel;", "S", "Lkotlin/p;", "D2", "()Lcom/tplink/apps/feature/security/norton/viewmodel/NortonSecurityViewModel;", "viewModel", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter;", "W", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter;", "nortonSecurityAdapter", "Landroid/view/animation/AnimationSet;", "X", "Landroid/view/animation/AnimationSet;", "alphaToTransparentAnimationSet", "Y", "alphaToOpaqueAnimationSet", "Z", "translateAnimationSet", "b1", "translateAlphaToOpaqueAnimationSet", "<init>", "()V", "i1", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonSecurityActivity extends Hilt_NortonSecurityActivity<q8.c> {
    public static final long V1 = 1000;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final String f39775b2 = "pag/norton/norton_security_scanning.pag";
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final a f39776i1 = new a((u) null);

    /* renamed from: i2  reason: collision with root package name */
    private static sb.c f39777i2 = null;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f39778v1 = "NORTON_SECURITY_SCAN_RESULT";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f39779x1 = "NORTON_SECURITY_SCAN_START";

    /* renamed from: y1  reason: collision with root package name */
    public static final float f39780y1 = 0.5f;
    @NotNull
    private final p S = new ViewModelLazy(n0.d(NortonSecurityViewModel.class), new NortonSecurityActivity$special$$inlined$viewModels$default$2(this), new NortonSecurityActivity$special$$inlined$viewModels$default$1(this), new NortonSecurityActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @Nullable
    private NortonSecurityAdapter W;
    @Nullable
    private AnimationSet X;
    /* access modifiers changed from: private */
    @Nullable
    public AnimationSet Y;
    /* access modifiers changed from: private */
    @Nullable
    public AnimationSet Z;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    public AnimationSet f39781b1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/NortonSecurityActivity$a;", "", "", "ANIMATION_DURATION", "J", "", "FROM_Y_VALUE", "F", "", "NORTON_SECURITY_SCAN_RESULT", "Ljava/lang/String;", "NORTON_SECURITY_SCAN_START", "PAG_NORTON_SCANNING_FILE_PATH", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0010"}, d2 = {"com/tplink/apps/feature/security/norton/view/NortonSecurityActivity$b", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$i;", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "a", "b", "e", "d", "g", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "", "tipsNum", "f", "c", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements NortonSecurityAdapter.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NortonSecurityActivity f39782a;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f39783a;

            static {
                int[] iArr = new int[WirelessType.values().length];
                try {
                    iArr[WirelessType._GUEST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f39783a = iArr;
            }
        }

        b(NortonSecurityActivity nortonSecurityActivity) {
            this.f39782a = nortonSecurityActivity;
        }

        public void a(@NotNull WirelessType wirelessType) {
            String str;
            NortonSecurityActivity nortonSecurityActivity;
            f0.p(wirelessType, "wirelessType");
            if (a.f39783a[wirelessType.ordinal()] == 1) {
                new Bundle().putString("wirelessType", wirelessType.toString());
                nortonSecurityActivity = this.f39782a;
                str = nortonSecurityActivity.D2().s();
            } else {
                new Bundle().putString("wirelessType", wirelessType.toString());
                nortonSecurityActivity = this.f39782a;
                str = "tplink://modular.platform/feature/more/wireless_home";
            }
            BaseMvvmActivity.T1(nortonSecurityActivity, str, (Bundle) null, (Integer) null, 6, (Object) null);
        }

        public void b(@NotNull WirelessType wirelessType) {
            String str;
            NortonSecurityActivity nortonSecurityActivity;
            f0.p(wirelessType, "wirelessType");
            if (a.f39783a[wirelessType.ordinal()] == 1) {
                new Bundle().putString("wirelessType", wirelessType.toString());
                nortonSecurityActivity = this.f39782a;
                str = nortonSecurityActivity.D2().s();
            } else {
                new Bundle().putString("wirelessType", wirelessType.toString());
                nortonSecurityActivity = this.f39782a;
                str = "tplink://modular.platform/feature/more/wireless_home";
            }
            BaseMvvmActivity.T1(nortonSecurityActivity, str, (Bundle) null, (Integer) null, 6, (Object) null);
        }

        public void c(@Nullable NortonSecurityTip nortonSecurityTip) {
            this.f39782a.W1("N360", NortonAnalysis.ACTION_SHOW_CLICK_TIPS, this.f39782a.D2().t(nortonSecurityTip).toString());
            this.f39782a.E2();
            NortonSecurityActivity nortonSecurityActivity = this.f39782a;
            nortonSecurityActivity.W1("N360", NortonAnalysis.ACTION_CLICK_PURCHASE_WEB, nortonSecurityActivity.D2().k());
        }

        public void d() {
            BaseMvvmActivity.T1(this.f39782a, "tplink://modular.platform/feature/account/login", (Bundle) null, (Integer) null, 6, (Object) null);
        }

        public void e() {
            BaseMvvmActivity.T1(this.f39782a, "tplink://modular.platform/feature/more/tplinkid", (Bundle) null, (Integer) null, 6, (Object) null);
        }

        public void f(@NotNull NortonSecurityTip nortonSecurityTip, int i10) {
            f0.p(nortonSecurityTip, "type");
            this.f39782a.V2(i10);
            this.f39782a.D2().z(nortonSecurityTip);
        }

        public void g() {
            BaseMvvmActivity.T1(this.f39782a, "tplink://modular.platform/feature/account/2fa", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/security/norton/view/NortonSecurityActivity$c", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NortonSecurityActivity f39784a;

        c(NortonSecurityActivity nortonSecurityActivity) {
            this.f39784a = nortonSecurityActivity;
        }

        public void onAnimationEnd(@Nullable Animation animation) {
            NortonSecurityActivity.u2(this.f39784a).f51634n.setVisibility(0);
            NortonSecurityActivity.u2(this.f39784a).f51635o.setVisibility(0);
            NortonSecurityActivity.u2(this.f39784a).f51640t.setVisibility(0);
            NortonSecurityActivity.u2(this.f39784a).f51627g.setVisibility(8);
            AnimationSet t22 = this.f39784a.Z;
            if (t22 != null) {
                NortonSecurityActivity.u2(this.f39784a).f51635o.startAnimation(t22);
            }
            AnimationSet p22 = this.f39784a.Y;
            if (p22 != null) {
                NortonSecurityActivity.u2(this.f39784a).f51635o.startAnimation(p22);
            }
            AnimationSet s22 = this.f39784a.f39781b1;
            if (s22 != null) {
                NortonSecurityActivity.u2(this.f39784a).f51640t.startAnimation(s22);
            }
        }

        public void onAnimationRepeat(@Nullable Animation animation) {
        }

        public void onAnimationStart(@Nullable Animation animation) {
        }
    }

    /* access modifiers changed from: private */
    public final NortonSecurityViewModel D2() {
        return (NortonSecurityViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void E2() {
        String str = D2().C() ? BillingPage.HOME_PAGE_NORTON : BillingPage.NORTON;
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        BaseMvvmActivity.T1(this, "tplink://modular.platform/feature/account/subscription/billing", bundle, (Integer) null, 4, (Object) null);
    }

    private final void F2() {
        TextView textView = ((q8.c) J1()).f51633m;
        f0.o(textView, "viewBinding.loadingTv");
        g.g(textView).t();
        TextView textView2 = ((q8.c) J1()).f51639s;
        f0.o(textView2, "viewBinding.scanSubscriptionTipTv");
        g.g(textView2).t();
    }

    private final void G2() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 0, 0.0f, 2, 0.5f, 0, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        AnimationSet animationSet = new AnimationSet(true);
        this.X = animationSet;
        animationSet.addAnimation(alphaAnimation2);
        AnimationSet animationSet2 = this.X;
        if (animationSet2 != null) {
            animationSet2.setDuration(1000);
        }
        AnimationSet animationSet3 = this.X;
        if (animationSet3 != null) {
            animationSet3.setRepeatCount(1);
        }
        AnimationSet animationSet4 = this.X;
        if (animationSet4 != null) {
            animationSet4.setRepeatMode(1);
        }
        AnimationSet animationSet5 = this.X;
        if (animationSet5 != null) {
            animationSet5.setInterpolator(new AccelerateInterpolator());
        }
        AnimationSet animationSet6 = new AnimationSet(true);
        this.Y = animationSet6;
        animationSet6.addAnimation(alphaAnimation);
        AnimationSet animationSet7 = this.Y;
        if (animationSet7 != null) {
            animationSet7.setDuration(1000);
        }
        AnimationSet animationSet8 = this.Y;
        if (animationSet8 != null) {
            animationSet8.setRepeatCount(1);
        }
        AnimationSet animationSet9 = this.Y;
        if (animationSet9 != null) {
            animationSet9.setRepeatMode(1);
        }
        AnimationSet animationSet10 = this.Y;
        if (animationSet10 != null) {
            animationSet10.setInterpolator(new AccelerateInterpolator());
        }
        AnimationSet animationSet11 = new AnimationSet(true);
        this.Z = animationSet11;
        animationSet11.addAnimation(translateAnimation);
        AnimationSet animationSet12 = this.Z;
        if (animationSet12 != null) {
            animationSet12.setDuration(1000);
        }
        AnimationSet animationSet13 = this.Z;
        if (animationSet13 != null) {
            animationSet13.setRepeatCount(1);
        }
        AnimationSet animationSet14 = this.Z;
        if (animationSet14 != null) {
            animationSet14.setRepeatMode(1);
        }
        AnimationSet animationSet15 = this.Z;
        if (animationSet15 != null) {
            animationSet15.setInterpolator(new AccelerateInterpolator());
        }
        AnimationSet animationSet16 = new AnimationSet(true);
        this.f39781b1 = animationSet16;
        animationSet16.addAnimation(alphaAnimation);
        AnimationSet animationSet17 = this.f39781b1;
        if (animationSet17 != null) {
            animationSet17.addAnimation(translateAnimation);
        }
        AnimationSet animationSet18 = this.f39781b1;
        if (animationSet18 != null) {
            animationSet18.setDuration(1000);
        }
        AnimationSet animationSet19 = this.f39781b1;
        if (animationSet19 != null) {
            animationSet19.setRepeatCount(1);
        }
        AnimationSet animationSet20 = this.f39781b1;
        if (animationSet20 != null) {
            animationSet20.setRepeatMode(1);
        }
        AnimationSet animationSet21 = this.f39781b1;
        if (animationSet21 != null) {
            animationSet21.setInterpolator(new AccelerateInterpolator());
        }
    }

    private final void H2() {
        ((q8.c) J1()).f51622b.d(new NortonSecurityActivity$initAppBarStateListener$listener$1(this));
    }

    private final void I2() {
        NortonSecurityViewModel D2 = D2();
        Intent intent = getIntent();
        f0.o(intent, "intent");
        D2.A(intent);
    }

    private final void J2() {
        ((q8.c) J1()).f51632l.setVisibility(D2().H() ? 0 : 8);
    }

    private final void K2() {
        f1(((q8.c) J1()).f51641u);
        H2();
        G2();
        J2();
        F2();
        ((q8.c) J1()).f51636p.setOnClickListener(new o(this));
        this.W = new NortonSecurityAdapter(this, new b(this));
        ((q8.c) J1()).f51640t.setNestedScrollingEnabled(false);
        ((q8.c) J1()).f51640t.setAdapter(this.W);
        if (D2().D()) {
            D2().I();
        }
    }

    /* access modifiers changed from: private */
    public static final void L2(NortonSecurityActivity nortonSecurityActivity, View view) {
        if (f39777i2 == null) {
            f39777i2 = new sb.c();
        }
        if (!f39777i2.b(d.b("com/tplink/apps/feature/security/norton/view/NortonSecurityActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(nortonSecurityActivity, "this$0");
            nortonSecurityActivity.D2().I();
            BaseMvvmActivity.X1(nortonSecurityActivity, "N360", NortonAnalysis.ACTION_CLICK_RE_SCAN, (String) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void M2(DialogInterface dialogInterface, int i10) {
        f0.p(dialogInterface, "dialog");
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void N2(NortonSecurityActivity nortonSecurityActivity, DialogInterface dialogInterface, int i10) {
        f0.p(nortonSecurityActivity, "this$0");
        f0.p(dialogInterface, "dialog");
        dialogInterface.dismiss();
        BaseMvvmActivity.X1(nortonSecurityActivity, "N360", NortonAnalysis.ACTION_NORTON_SCAN, (String) null, 4, (Object) null);
        super.onBackPressed();
    }

    private final void P2() {
        D2().w().j(this, new p(new NortonSecurityActivity$setViewModel$1(this)));
        D2().F().j(this, new q(new NortonSecurityActivity$setViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void Q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void S2(boolean z10) {
        if (z10) {
            ((q8.c) J1()).f51627g.setVisibility(0);
            ((q8.c) J1()).f51640t.setVisibility(8);
            ((q8.c) J1()).f51634n.setVisibility(8);
            ((q8.c) J1()).f51635o.setVisibility(8);
            ((q8.c) J1()).f51641u.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
            PAGView pAGView = ((q8.c) J1()).f51630j;
            f0.o(pAGView, "viewBinding.loadingPag");
            O2(f39775b2, pAGView, this);
            ((q8.c) J1()).f51627g.clearAnimation();
            ((q8.c) J1()).f51640t.clearAnimation();
            ((q8.c) J1()).f51635o.clearAnimation();
            return;
        }
        PAGView pAGView2 = ((q8.c) J1()).f51630j;
        f0.o(pAGView2, "viewBinding.loadingPag");
        C2(pAGView2);
        ((q8.c) J1()).f51641u.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        AnimationSet animationSet = this.X;
        if (animationSet != null) {
            animationSet.setAnimationListener(new c(this));
            ((q8.c) J1()).f51627g.startAnimation(animationSet);
        }
    }

    private final void T2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        List<p8.b> u10 = D2().u(this);
        NortonSecurityAdapter nortonSecurityAdapter = this.W;
        if (nortonSecurityAdapter != null) {
            nortonSecurityAdapter.N(u10);
        }
        W1("N360", NortonAnalysis.ACTION_SHOW_SECURITY_TIPS, D2().l(u10));
        W1("N360", NortonAnalysis.ACTION_SCAN_RISK, D2().m(nortonSecurityScanInfo).toString());
    }

    private final void U2(int i10, int i11) {
        String str;
        String str2;
        if (i10 == 1) {
            str = getString(c.g.mp_hs_security_norton_security_scan_result_risk, new Object[]{1});
        } else {
            str = getString(c.g.mp_hs_security_norton_security_scan_result_risks, new Object[]{Integer.valueOf(i10)});
        }
        f0.o(str, "if (risksNum == 1) {\n   …          )\n            }");
        if (i11 == 1) {
            str2 = getString(c.g.mp_hs_security_norton_security_scan_result_tip, new Object[]{1});
        } else {
            str2 = getString(c.g.mp_hs_security_norton_security_scan_result_tips, new Object[]{Integer.valueOf(i11)});
        }
        f0.o(str2, "if (tipsNum == 1) {\n    …          )\n            }");
        if (i10 != 0 && i11 != 0) {
            ((q8.c) J1()).f51634n.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_risk_bg);
            ((q8.c) J1()).f51637q.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_scan_result_risks);
            ((q8.c) J1()).f51639s.setText(str + 10 + str2);
        } else if (i10 != 0) {
            ((q8.c) J1()).f51634n.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_risk_bg);
            ((q8.c) J1()).f51637q.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_scan_result_risks);
            ((q8.c) J1()).f51639s.setText(str);
        } else {
            View view = ((q8.c) J1()).f51634n;
            if (i11 != 0) {
                view.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_no_risk_bg);
                ((q8.c) J1()).f51637q.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_scan_result_tips);
                ((q8.c) J1()).f51639s.setText(str2);
            } else {
                view.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_no_risk_bg);
                ((q8.c) J1()).f51637q.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_scan_result);
                ((q8.c) J1()).f51639s.setText(getString(c.g.mp_hs_security_norton_security_scan_result_good));
            }
        }
        ((q8.c) J1()).f51636p.setTextColor(D1(C1(b.c.colorPrimaryVariant)));
    }

    /* access modifiers changed from: private */
    public final void V2(int i10) {
        NortonSecurityScanInfo f10 = D2().w().f();
        if (f10 != null) {
            U2(f10.H(), i10);
        }
    }

    /* access modifiers changed from: private */
    public final void W2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        U2(nortonSecurityScanInfo.H(), D2().y());
        T2(nortonSecurityScanInfo);
    }

    public static final /* synthetic */ q8.c u2(NortonSecurityActivity nortonSecurityActivity) {
        return (q8.c) nortonSecurityActivity.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B2 */
    public q8.c t1(@Nullable Bundle bundle) {
        q8.c c10 = q8.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public final void C2(@NotNull PAGView pAGView) {
        f0.p(pAGView, "pagView");
        pAGView.stop();
        pAGView.freeCache();
    }

    public final void O2(@NotNull String str, @NotNull PAGView pAGView, @NotNull Context context) {
        f0.p(str, "fileName");
        f0.p(pAGView, "pagView");
        f0.p(context, "context");
        PAGFile Load = PAGFile.Load(context.getAssets(), str);
        pAGView.setRepeatCount(Integer.MAX_VALUE);
        pAGView.setComposition(Load);
        pAGView.play();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        I2();
        K2();
        P2();
    }

    public void onBackPressed() {
        if (D2().B()) {
            new x2.b(this).n(getString(c.g.mp_hs_security_norton_security_scanning_exit)).s(getString(c.g.mp_hs_security_norton_security_scanning_cancel), new r()).C(getString(c.g.mp_hs_security_norton_security_scanning_exit_now), new s(this)).d(false).a().show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(f39778v1, D2().w().f());
        setResult(-1, intent);
        BaseMvvmActivity.X1(this, "N360", NortonAnalysis.ACTION_NORTON_SCAN, (String) null, 4, (Object) null);
        super.onBackPressed();
    }
}
