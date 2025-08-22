package com.tplink.apps.feature.account.accessibility.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel;
import com.tplink.design.switchmaterial.TPSwitch;
import dagger.hilt.android.AndroidEntryPoint;
import h7.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;
import td.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\n\u001a\u00020\u0003H\u0014R\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/view/AccessibilitySettingsActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lh7/c;", "Lkotlin/d1;", "o2", "r2", "Landroid/os/Bundle;", "bundle", "m2", "e2", "onResume", "", "kotlin.jvm.PlatformType", "S", "Ljava/lang/String;", "TAG", "Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "W", "Lkotlin/p;", "n2", "()Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "mViewModel", "<init>", "()V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class AccessibilitySettingsActivity extends Hilt_AccessibilitySettingsActivity<c> {
    private static sb.c X;
    private final String S = AccessibilitySettingsActivity.class.getName();
    @NotNull
    private final p W = r.a(new AccessibilitySettingsActivity$mViewModel$2(this));

    private final AccessibilitySettingsViewModel n2() {
        return (AccessibilitySettingsViewModel) this.W.getValue();
    }

    private final void o2() {
        ((c) J1()).f33189f.f22378b.setTitle(c.C0289c.mp_ac_accessibility_title);
        ((h7.c) J1()).f33186c.setOnClickListener(new a(this));
        ((h7.c) J1()).f33188e.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void p2(AccessibilitySettingsActivity accessibilitySettingsActivity, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(d.b("com/tplink/apps/feature/account/accessibility/view/AccessibilitySettingsActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(accessibilitySettingsActivity, "this$0");
            accessibilitySettingsActivity.K1(AppDynamicFontSizeSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(AccessibilitySettingsActivity accessibilitySettingsActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(accessibilitySettingsActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        a.l(accessibilitySettingsActivity.S, z10 ? "highContrast theme change true" : "highContrast theme change false");
        if (z11) {
            TPSwitch actionSwitch = ((h7.c) accessibilitySettingsActivity.J1()).f33188e.getActionSwitch();
            actionSwitch.setLoadingEnable(true);
            actionSwitch.setStateLoading(true);
            accessibilitySettingsActivity.n2().g(z10);
        }
    }

    private final void r2() {
        TPSwitch actionSwitch = ((h7.c) J1()).f33188e.getActionSwitch();
        boolean z10 = true;
        if (!n2().l()) {
            z10 = false;
        }
        actionSwitch.setChecked(z10);
        actionSwitch.setLoadingEnable(false);
        actionSwitch.setStateLoading(false);
        actionSwitch.setClickable(false);
        ((h7.c) J1()).f33186c.getContent().setText(getString(n2().k() ? c.C0289c.mp_ac_appearance_setting_custum : c.C0289c.mp_ac_appearance_setting_follow_sys));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: m2 */
    public h7.c t1(@Nullable Bundle bundle) {
        return h7.c.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        r2();
    }
}
