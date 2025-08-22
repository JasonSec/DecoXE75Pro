package com.tplink.apps.feature.account.accessibility.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.slider.Slider;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Map;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u001b\u0010 \u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lh7/a;", "Lkotlin/d1;", "z2", "E2", "A2", "w2", "C2", "F2", "G2", "H2", "Landroid/os/Bundle;", "savedInstanceState", "u2", "e2", "", "S", "Z", "mIsCustomFontSizeOnOriginal", "", "W", "F", "mCustomFontSizeOriginal", "X", "mIsCustomFontSizeOnCurrent", "Y", "mCustomFontSizeCurrent", "Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "Lkotlin/p;", "v2", "()Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "mViewModel", "<init>", "()V", "b1", "a", "accessibility_release"}, k = 1, mv = {1, 7, 1})
public final class AppDynamicFontSizeSettingActivity extends Hilt_AppDynamicFontSizeSettingActivity<h7.a> {
    @NotNull
    private static final String V1 = "100%";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final a f29836b1 = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final Map<Float, String> f29837b2 = u0.W(j0.a(Float.valueOf(0.8f), "80%"), j0.a(Float.valueOf(1.0f), V1), j0.a(Float.valueOf(1.2f), "120%"), j0.a(Float.valueOf(1.4f), "140%"), j0.a(Float.valueOf(1.6f), "160%"), j0.a(Float.valueOf(1.8f), "180%"), j0.a(Float.valueOf(2.0f), "200%"));

    /* renamed from: i1  reason: collision with root package name */
    private static final float f29838i1 = 0.2f;

    /* renamed from: i2  reason: collision with root package name */
    private static c f29839i2 = null;

    /* renamed from: v1  reason: collision with root package name */
    private static final float f29840v1 = 0.8f;

    /* renamed from: x1  reason: collision with root package name */
    private static final float f29841x1 = 2.0f;

    /* renamed from: y1  reason: collision with root package name */
    private static final float f29842y1 = 0.1f;
    private boolean S;
    private float W = 1.0f;
    /* access modifiers changed from: private */
    public boolean X;
    /* access modifiers changed from: private */
    public float Y = 1.0f;
    @NotNull
    private final p Z = r.a(new AppDynamicFontSizeSettingActivity$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity$a;", "", "", "DEFAULT_FONT_SIZE", "Ljava/lang/String;", "", "", "FONT_SIZE_MAP", "Ljava/util/Map;", "FONT_SIZE_STEP", "F", "MAX_FONT_SIZE", "MIN_DIFF", "MIN_FONT_SIZE", "<init>", "()V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity$b", "Lcom/google/android/material/slider/Slider$b;", "Lcom/google/android/material/slider/Slider;", "slider", "Lkotlin/d1;", "w", "a0", "accessibility_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Slider.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AppDynamicFontSizeSettingActivity f29843a;

        b(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity) {
            this.f29843a = appDynamicFontSizeSettingActivity;
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: a0 */
        public void c(@NotNull Slider slider) {
            f0.p(slider, v6.a.f35147o);
            this.f29843a.Y = ((float) d.L0(slider.getValue() * ((float) 10))) / 10.0f;
            this.f29843a.G2();
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: w */
        public void b(@NotNull Slider slider) {
            f0.p(slider, v6.a.f35147o);
        }
    }

    private final void A2() {
        ((h7.a) J1()).f33173m.setOnClickListener(new f(this));
        TPUnderlineButton tPUnderlineButton = ((h7.a) J1()).f33173m;
        f0.o(tPUnderlineButton, "viewBinding.tvTip");
        g.g(tPUnderlineButton).g();
    }

    /* access modifiers changed from: private */
    public static final void B2(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity, View view) {
        if (f29839i2 == null) {
            f29839i2 = new c();
        }
        if (!f29839i2.b(d.b("com/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity", "initLink$lambda$0", new Object[]{view}))) {
            f0.p(appDynamicFontSizeSettingActivity, "this$0");
            FontZoomGuideFragment a10 = FontZoomGuideFragment.f29844b2.a();
            FragmentManager B0 = appDynamicFontSizeSettingActivity.B0();
            f0.o(B0, "supportFragmentManager");
            a10.show(B0, FontZoomGuideFragment.class.getName());
        }
    }

    private final void C2() {
        ((h7.a) J1()).f33168h.setLabelFormatter(new g(this));
        ((h7.a) J1()).f33168h.h(new b(this));
        Slider slider = ((h7.a) J1()).f33168h;
        f0.o(slider, "viewBinding.slider");
        g.g(slider).j(new AppDynamicFontSizeSettingActivity$initSlider$3(this)).c(new AppDynamicFontSizeSettingActivity$initSlider$4(this)).r(new AppDynamicFontSizeSettingActivity$initSlider$5(this));
    }

    /* access modifiers changed from: private */
    public static final String D2(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity, float f10) {
        f0.p(appDynamicFontSizeSettingActivity, "this$0");
        if (f10 == 1.0f) {
            return ((int) (f10 * ((float) 100))) + "% " + appDynamicFontSizeSettingActivity.getString(c.C0289c.mp_ac_alert_sound_default);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) (f10 * ((float) 100)));
        sb2.append('%');
        return sb2.toString();
    }

    private final void E2() {
        ((h7.a) J1()).f33169i.f22378b.setTitle(c.C0289c.mp_ac_me_dynamic_font_size_title);
        A2();
        w2();
        C2();
        F2();
    }

    private final void F2() {
        int i10 = 0;
        ((h7.a) J1()).f33166f.setEndIcon(this.X ? 0 : c.f.mp_svg_hook);
        ((h7.a) J1()).f33162b.setEndIcon(this.X ? c.f.mp_svg_hook : 0);
        TPConstraintCardView tPConstraintCardView = ((h7.a) J1()).f33164d;
        if (!this.X) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        ((h7.a) J1()).f33168h.setValue(this.Y);
    }

    /* access modifiers changed from: private */
    public final void G2() {
        boolean z10 = this.S;
        if (z10 == this.X) {
            if (z10) {
                if (this.W == this.Y) {
                    return;
                }
            } else {
                return;
            }
        }
        H2();
    }

    private final void H2() {
        v2().n(this.X);
        v2().m(this.Y);
    }

    public static final /* synthetic */ h7.a r2(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity) {
        return (h7.a) appDynamicFontSizeSettingActivity.J1();
    }

    private final AccessibilitySettingsViewModel v2() {
        return (AccessibilitySettingsViewModel) this.Z.getValue();
    }

    private final void w2() {
        ((h7.a) J1()).f33166f.setContentText(getString(c.C0289c.mp_ac_me_dynamic_font_size_follow_system_hint, new Object[]{e7.c.b(this)}));
        ((h7.a) J1()).f33166f.setOnClickListener(new d(this));
        TPTwoLineItemView tPTwoLineItemView = ((h7.a) J1()).f33166f;
        f0.o(tPTwoLineItemView, "viewBinding.followSystemTliv");
        g.g(tPTwoLineItemView).f(new AppDynamicFontSizeSettingActivity$initCheck$2(this));
        ((h7.a) J1()).f33162b.setOnClickListener(new e(this));
        TPSingleLineItemView tPSingleLineItemView = ((h7.a) J1()).f33162b;
        f0.o(tPSingleLineItemView, "viewBinding.customSliv");
        g.g(tPSingleLineItemView).f(new AppDynamicFontSizeSettingActivity$initCheck$4(this));
    }

    /* access modifiers changed from: private */
    public static final void x2(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity, View view) {
        if (f29839i2 == null) {
            f29839i2 = new sb.c();
        }
        if (!f29839i2.b(d.b("com/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity", "initCheck$lambda$1", new Object[]{view}))) {
            f0.p(appDynamicFontSizeSettingActivity, "this$0");
            appDynamicFontSizeSettingActivity.X = false;
            appDynamicFontSizeSettingActivity.F2();
            appDynamicFontSizeSettingActivity.G2();
        }
    }

    /* access modifiers changed from: private */
    public static final void y2(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity, View view) {
        if (f29839i2 == null) {
            f29839i2 = new sb.c();
        }
        if (!f29839i2.b(d.b("com/tplink/apps/feature/account/accessibility/view/AppDynamicFontSizeSettingActivity", "initCheck$lambda$2", new Object[]{view}))) {
            f0.p(appDynamicFontSizeSettingActivity, "this$0");
            appDynamicFontSizeSettingActivity.X = true;
            appDynamicFontSizeSettingActivity.F2();
            appDynamicFontSizeSettingActivity.G2();
        }
    }

    private final void z2() {
        this.X = v2().k();
        this.Y = v2().h();
        this.S = v2().k();
        this.W = v2().h();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        z2();
        E2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: u2 */
    public h7.a t1(@Nullable Bundle bundle) {
        return h7.a.c(getLayoutInflater());
    }
}
