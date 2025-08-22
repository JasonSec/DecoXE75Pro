package com.tplink.apps.feature.parentalcontrols.athome.view.profile;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.k;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.e;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientEditActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.layout.AppBarStateChangeListener;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.a1;
import g8.b1;
import g8.g;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import pb.b;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class AtHomeProfileInfoActivity extends d2<g, AtHomeProfileDetailViewModel> {
    protected b1 Z;

    /* renamed from: b1  reason: collision with root package name */
    private a1 f36988b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f36989i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$14", new Object[]{view}))) {
            P3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$15", new Object[]{view}))) {
            P3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$16", new Object[]{view}))) {
            P3(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$17", new Object[]{view}))) {
            d5();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$18", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$2", new Object[]{view}))) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$3", new Object[]{view}))) {
            S3();
        }
    }

    private TPTwoLineItemView H3() {
        return ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47154g : ((AtHomeProfileDetailViewModel) this.M).D0() ? this.f36988b1.f47122m : this.f36988b1.f47116g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$4", new Object[]{view}))) {
            P3(2);
        }
    }

    private TPTwoLineItemView I3() {
        return ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47151d : ((AtHomeProfileDetailViewModel) this.M).D0() ? this.f36988b1.f47123n : this.f36988b1.f47113d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$5", new Object[]{view}))) {
            Q3();
        }
    }

    @NonNull
    private String J3(@NonNull TPTwoLineItemView tPTwoLineItemView) {
        if (tPTwoLineItemView.getEndIcon().getVisibility() != 0) {
            return "";
        }
        return com.tplink.design.util.accessibility.g.s(getString(c.h.mp_hs_parent_control_profile_info_subscription), getString(c.h.mp_hs_parent_control_profile_info_disable_hint));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$6", new Object[]{view}))) {
            P3(8);
        }
    }

    private TPTwoLineItemView K3() {
        return ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47166s : ((AtHomeProfileDetailViewModel) this.M).D0() ? this.f36988b1.f47125p : ((AtHomeProfileDetailViewModel) this.M).W2() ? this.f36988b1.f47130u : this.f36988b1.f47131v;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$7", new Object[]{view}))) {
            L3();
        }
    }

    private void L3() {
        if (((AtHomeProfileDetailViewModel) this.M).l()) {
            g5(getString(c.h.kid_shield_always_allowed_title));
        } else {
            P3(19);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$8", new Object[]{view}))) {
            N3();
        }
    }

    private void M3() {
        if (((AtHomeProfileDetailViewModel) this.M).D0() || !((AtHomeProfileDetailViewModel) this.M).l()) {
            P3(17);
        } else {
            g5(getString(c.h.parent_control_blocked_apps));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$9", new Object[]{view}))) {
            P3(6);
        }
    }

    private void N3() {
        if (((AtHomeProfileDetailViewModel) this.M).l() || (!((AtHomeProfileDetailViewModel) this.M).m() && this.Q.R() != null && this.Q.R().f() != null && !this.Q.R().f().isEmpty())) {
            g5(getString(c.h.parent_control_app_limits));
        } else {
            P3(18);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$19", new Object[]{view}))) {
            M3();
        }
    }

    private void O3() {
        k2(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_MORE_FEATURE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$20", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$21", new Object[]{view}))) {
            P3(2);
        }
    }

    private void Q3() {
        P3(((AtHomeProfileDetailViewModel) this.M).A0() ? 20 : 1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$22", new Object[]{view}))) {
            Q3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$23", new Object[]{view}))) {
            P3(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$24", new Object[]{view}))) {
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$25", new Object[]{view}))) {
            N3();
        }
    }

    private void U3() {
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47113d).h(new d0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47117h).h(new l0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47112c).h(new m0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47114e).h(new n0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47128s).h(new o0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47132w).h(new p0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47130u).h(new q0(this));
        com.tplink.design.util.accessibility.g.g(this.f36988b1.f47126q).h(new r0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47151d).h(new s0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47155h).h(new t0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47150c).h(new e0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47152e).h(new f0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47162o).h(new g0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47167t).h(new h0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47166s).h(new i0(this));
        com.tplink.design.util.accessibility.g.g(this.Z.f47160m).h(new j0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$26", new Object[]{view}))) {
            P3(6);
        }
    }

    private void V3() {
        if (((AtHomeProfileDetailViewModel) this.M).T2()) {
            ((g) this.J).f47272d.setLayoutResource(c.e.layout_parent_control_info_pro);
            this.Z = b1.a(((g) this.J).f47272d.inflate());
        } else {
            ((g) this.J).f47272d.setLayoutResource(c.e.layout_parent_control_info_free);
            this.f36988b1 = a1.a(((g) this.J).f47272d.inflate());
        }
        if (this.Z == null) {
            this.Z = b1.c(getLayoutInflater());
        }
        if (this.f36988b1 == null) {
            this.f36988b1 = a1.c(getLayoutInflater());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$27", new Object[]{view}))) {
            P3(7);
        }
    }

    private void W3() {
        ((g) this.J).f47270b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, @NonNull AppBarStateChangeListener.State state, int i10) {
                float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
                ((g) AtHomeProfileInfoActivity.this.J).f47273e.setAlpha(abs);
                ((g) AtHomeProfileInfoActivity.this.J).f47275g.setAlpha(1.0f - abs);
                com.tplink.design.util.accessibility.g.g(((g) AtHomeProfileInfoActivity.this.J).f47275g).g();
                if (i10 > 0) {
                    float f10 = 1.0f + abs;
                    ((g) AtHomeProfileInfoActivity.this.J).f47276h.setScaleX(f10);
                    ((g) AtHomeProfileInfoActivity.this.J).f47276h.setScaleY(f10);
                    ((g) AtHomeProfileInfoActivity.this.J).f47277i.setTranslationY(20.0f * abs);
                    ((g) AtHomeProfileInfoActivity.this.J).f47277i.setTextSize((abs * 3.0f) + 17.0f);
                } else if (i10 < 0) {
                    float f11 = 1.0f - (0.26f * abs);
                    ((g) AtHomeProfileInfoActivity.this.J).f47276h.setScaleX(f11);
                    ((g) AtHomeProfileInfoActivity.this.J).f47276h.setScaleY(f11);
                    ((g) AtHomeProfileInfoActivity.this.J).f47277i.setTranslationY(-20.0f * abs);
                    ((g) AtHomeProfileInfoActivity.this.J).f47277i.setTextSize(20.0f - (abs * 3.0f));
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$28", new Object[]{view}))) {
            P3(3);
        }
    }

    private void X3() {
        a c02 = ((AtHomeProfileDetailViewModel) this.M).c0(this.P);
        this.Q = c02;
        if (c02 == null) {
            finish();
            return;
        }
        if (((AtHomeProfileDetailViewModel) this.M).a3(c02)) {
            TPTwoLineItemView tPTwoLineItemView = this.Z.f47158k;
            int i10 = c.f.mp_shape_circle_color_error;
            tPTwoLineItemView.setEndIcon(i10);
            this.f36988b1.f47120k.setEndIcon(i10);
        } else {
            this.Z.f47158k.setEndIcon((Drawable) null);
            this.f36988b1.f47120k.setEndIcon((Drawable) null);
        }
        l5();
        if (((AtHomeProfileDetailViewModel) this.M).T2()) {
            t5();
        }
        s5();
        i5();
        U3();
        this.Z.f47153f.setVisibility(((AtHomeProfileDetailViewModel) this.M).z0() ? 0 : 8);
        ((g) this.J).f47275g.setOnClickListener(new b1(this));
        if (!((AtHomeProfileDetailViewModel) this.M).T2() && !((AtHomeProfileDetailViewModel) this.M).I0() && !((AtHomeProfileDetailViewModel) this.M).K0() && !((AtHomeProfileDetailViewModel) this.M).z0() && !((AtHomeProfileDetailViewModel) this.M).w0()) {
            this.f36988b1.f47115f.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$29", new Object[]{view}))) {
            P3(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(String str) {
        this.Q.T0(str);
        l5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$30", new Object[]{view}))) {
            P3(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z3() {
        return J3(this.f36988b1.f47113d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$31", new Object[]{view}))) {
            d5();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a4() {
        return J3(this.f36988b1.f47117h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a5(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoViewPro$32", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b4() {
        return J3(this.f36988b1.f47112c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c4() {
        return J3(this.f36988b1.f47114e);
    }

    private void c5() {
        int i10 = 0;
        this.f36988b1.f47124o.setVisibility(((AtHomeProfileDetailViewModel) this.M).D0() ? 0 : 8);
        this.f36988b1.f47123n.setVisibility(((AtHomeProfileDetailViewModel) this.M).D0() ? 0 : 8);
        this.f36988b1.f47113d.setVisibility((((AtHomeProfileDetailViewModel) this.M).D0() || !((AtHomeProfileDetailViewModel) this.M).z0()) ? 8 : 0);
        this.f36988b1.f47116g.setVisibility((((AtHomeProfileDetailViewModel) this.M).D0() || !((AtHomeProfileDetailViewModel) this.M).R2()) ? 8 : 0);
        this.f36988b1.f47130u.setVisibility((((AtHomeProfileDetailViewModel) this.M).D0() || !((AtHomeProfileDetailViewModel) this.M).e3() || !((AtHomeProfileDetailViewModel) this.M).W2()) ? 8 : 0);
        TPTwoLineItemView tPTwoLineItemView = this.f36988b1.f47131v;
        if (((AtHomeProfileDetailViewModel) this.M).D0() || !((AtHomeProfileDetailViewModel) this.M).e3() || ((AtHomeProfileDetailViewModel) this.M).W2()) {
            i10 = 8;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d4() {
        return J3(this.f36988b1.f47128s);
    }

    private void d5() {
        new b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).d(true).K(getString(c.h.family_care_delete_title, new Object[]{this.Q.getName()})).n(getString(c.h.family_care_delete_tip, new Object[]{this.Q.getName()})).B(c.k.common_delete, new a1(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e4() {
        return J3(this.f36988b1.f47132w);
    }

    private void e5() {
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47159l : this.f36988b1.f47121l).setTitleText(c.h.kid_shield_web_filter_title);
        this.Z.f47159l.getItemViewHelper().R(((AtHomeProfileDetailViewModel) this.M).w0() || ((AtHomeProfileDetailViewModel) this.M).I0() || ((AtHomeProfileDetailViewModel) this.M).K0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f4() {
        return J3(this.f36988b1.f47130u);
    }

    private void f5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47152e : this.f36988b1.f47114e;
        int i10 = 0;
        tPTwoLineItemView.setVisibility(((AtHomeProfileDetailViewModel) this.M).z0() ? 0 : 8);
        ImageView endIcon = tPTwoLineItemView.getEndIcon();
        if (((AtHomeProfileDetailViewModel) this.M).m()) {
            i10 = 8;
        }
        endIcon.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g4() {
        return J3(this.f36988b1.f47126q);
    }

    private void g5(String str) {
        new x2.b(this).J(c.h.parent_control_dpi_subscription_expired).n(getString(c.h.parent_control_dpi_subscription_feature, new Object[]{str, G1(((AtHomeProfileDetailViewModel) this.M).Z())})).B(c.k.common_subscribe, new y0(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h4() {
        return J3(this.Z.f47151d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i4() {
        return J3(this.Z.f47155h);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x011f, code lost:
        if (((com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r4.M).V2() != false) goto L_0x019c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0198, code lost:
        if (((com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r4.M).V2() != false) goto L_0x019c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i5() {
        /*
            r4 = this;
            com.tplink.design.list.TPTwoLineItemView r0 = r4.H3()
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r4.Q
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r1.L()
            if (r1 == 0) goto L_0x001b
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r4.Q
            boolean r1 = r1.D0()
            com.tplink.apps.data.parentalcontrols.athome.model.a r2 = r4.Q
            java.lang.String r2 = r2.N()
            r4.x5(r0, r1, r2)
        L_0x001b:
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r4.Q
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r1.i0()
            if (r1 == 0) goto L_0x0051
            com.tplink.design.list.TPTwoLineItemView r1 = r4.K3()
            R r2 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            boolean r2 = r2.m()
            if (r2 != 0) goto L_0x0042
            R r2 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            boolean r2 = r2.W2()
            if (r2 != 0) goto L_0x003c
            goto L_0x0042
        L_0x003c:
            int r2 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_info_time_limit_note
            r1.setContentText((int) r2)
            goto L_0x0051
        L_0x0042:
            com.tplink.apps.data.parentalcontrols.athome.model.a r2 = r4.Q
            boolean r2 = r2.H0()
            com.tplink.apps.data.parentalcontrols.athome.model.a r3 = r4.Q
            java.lang.String r3 = r3.n0()
            r4.x5(r1, r2, r3)
        L_0x0051:
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r4.Q
            com.tplink.apps.data.parentalcontrols.athome.model.i r1 = r1.V()
            if (r1 == 0) goto L_0x0096
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.T2()
            if (r1 == 0) goto L_0x0068
            g8.b1 r1 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47160m
            goto L_0x006c
        L_0x0068:
            g8.a1 r1 = r4.f36988b1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47126q
        L_0x006c:
            R r2 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            boolean r2 = r2.m()
            if (r2 != 0) goto L_0x0087
            R r2 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            boolean r2 = r2.V2()
            if (r2 != 0) goto L_0x0081
            goto L_0x0087
        L_0x0081:
            int r2 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_info_off_time_note
            r1.setContentText((int) r2)
            goto L_0x0096
        L_0x0087:
            com.tplink.apps.data.parentalcontrols.athome.model.a r2 = r4.Q
            boolean r2 = r2.F0()
            com.tplink.apps.data.parentalcontrols.athome.model.a r3 = r4.Q
            java.lang.String r3 = r3.a0()
            r4.x5(r1, r2, r3)
        L_0x0096:
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.T2()
            r2 = 0
            r3 = 8
            if (r1 == 0) goto L_0x0123
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47154g
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.R2()
            if (r1 == 0) goto L_0x00b3
            r1 = r2
            goto L_0x00b4
        L_0x00b3:
            r1 = r3
        L_0x00b4:
            r0.setVisibility(r1)
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47166s
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.e3()
            if (r1 == 0) goto L_0x00c7
            r1 = r2
            goto L_0x00c8
        L_0x00c7:
            r1 = r3
        L_0x00c8:
            r0.setVisibility(r1)
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47160m
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.Z2()
            if (r1 == 0) goto L_0x00db
            r1 = r2
            goto L_0x00dc
        L_0x00db:
            r1 = r3
        L_0x00dc:
            r0.setVisibility(r1)
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47154g
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.U2()
            if (r1 == 0) goto L_0x00f3
            r1 = r2
            goto L_0x00f4
        L_0x00f3:
            r1 = r3
        L_0x00f4:
            r0.setVisibility(r1)
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47166s
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.W2()
            if (r1 == 0) goto L_0x010b
            r1 = r2
            goto L_0x010c
        L_0x010b:
            r1 = r3
        L_0x010c:
            r0.setVisibility(r1)
            g8.b1 r0 = r4.Z
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47160m
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.V2()
            if (r1 == 0) goto L_0x019b
            goto L_0x019c
        L_0x0123:
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.W2()
            r1 = r1 ^ 1
            r0.K(r1)
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.U2()
            if (r1 == 0) goto L_0x0140
            r1 = r2
            goto L_0x0141
        L_0x0140:
            r1 = r3
        L_0x0141:
            r0.setVisibility(r1)
            g8.a1 r0 = r4.f36988b1
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47130u
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.W2()
            if (r1 == 0) goto L_0x0158
            r1 = r2
            goto L_0x0159
        L_0x0158:
            r1 = r3
        L_0x0159:
            r0.setVisibility(r1)
            g8.a1 r0 = r4.f36988b1
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47131v
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.W2()
            if (r1 == 0) goto L_0x0170
            r1 = r2
            goto L_0x0171
        L_0x0170:
            r1 = r3
        L_0x0171:
            r0.setVisibility(r1)
            g8.a1 r0 = r4.f36988b1
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47126q
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.Z2()
            if (r1 == 0) goto L_0x0184
            r1 = r2
            goto L_0x0185
        L_0x0184:
            r1 = r3
        L_0x0185:
            r0.setVisibility(r1)
            g8.a1 r0 = r4.f36988b1
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47126q
            android.widget.ImageView r0 = r0.getEndIcon()
            R r1 = r4.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.V2()
            if (r1 == 0) goto L_0x019b
            goto L_0x019c
        L_0x019b:
            r2 = r3
        L_0x019c:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileInfoActivity.i5():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j4() {
        return J3(this.Z.f47150c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k4() {
        return J3(this.Z.f47152e);
    }

    private void k5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47155h : this.f36988b1.f47117h;
        tPTwoLineItemView.setVisibility(((AtHomeProfileDetailViewModel) this.M).w0() ? 0 : 8);
        if (((AtHomeProfileDetailViewModel) this.M).m()) {
            tPTwoLineItemView.setLabelText((String) null);
            int g22 = ((AtHomeProfileDetailViewModel) this.M).g2(this.Q.I());
            if (g22 == 0) {
                tPTwoLineItemView.setContentText(c.k.m6_iot_space_detail_display_none);
            } else {
                tPTwoLineItemView.setContentText(g22 == 1 ? getString(c.h.parent_control_1_app_blocked, new Object[]{1}) : getString(c.h.parent_control_apps_blocked, new Object[]{Integer.valueOf(g22)}));
            }
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            return;
        }
        tPTwoLineItemView.getEndIcon().setVisibility(0);
        tPTwoLineItemView.setContentText(c.k.m6_iot_space_detail_display_none);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l4() {
        return J3(this.Z.f47162o);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m4() {
        return J3(this.Z.f47167t);
    }

    private void m5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47156i : this.f36988b1.f47118i;
        if (this.Q.x0() == null || this.Q.x0().isEmpty()) {
            tPTwoLineItemView.setContentText(c.k.m6_iot_space_detail_display_none);
        } else {
            tPTwoLineItemView.setContentText(b5(this.Q.x0().size()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n4() {
        return J3(this.Z.f47166s);
    }

    private void n5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47150c : this.f36988b1.f47112c;
        int i10 = 8;
        tPTwoLineItemView.getEndIcon().setVisibility(((AtHomeProfileDetailViewModel) this.M).m() ? 8 : 0);
        if (((AtHomeProfileDetailViewModel) this.M).z0()) {
            i10 = 0;
        }
        tPTwoLineItemView.setVisibility(i10);
        if (((AtHomeProfileDetailViewModel) this.M).m()) {
            if (this.Q.Q() == null) {
                tPTwoLineItemView.setContentText(c.h.kid_shield_setting_always_allowed_note);
                return;
            }
            int o22 = ((AtHomeProfileDetailViewModel) this.M).o2(this.Q.Q());
            if (o22 != 0) {
                tPTwoLineItemView.setContentText(o22 == 1 ? getString(c.h.parent_control_dpi_allowed_app_note, new Object[]{1}) : getString(c.h.parent_control_dpi_allowed_apps_note, new Object[]{Integer.valueOf(o22)}));
                return;
            }
        }
        tPTwoLineItemView.setContentText(c.h.kid_shield_setting_always_allowed_note);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o4() {
        return J3(this.Z.f47160m);
    }

    private void o5() {
        TPTwoLineItemView I3 = I3();
        I3.setVisibility(((AtHomeProfileDetailViewModel) this.M).z0() ? 0 : 8);
        if (((AtHomeProfileDetailViewModel) this.M).m() || ((AtHomeProfileDetailViewModel) this.M).D0()) {
            I3.setLabelText((String) null);
            int q22 = ((AtHomeProfileDetailViewModel) this.M).q2(this.Q.S());
            if (q22 == 0) {
                I3.setContentText(c.h.kid_shield_setting_app_block_note);
            } else {
                I3.setContentText(q22 == 1 ? getString(c.h.parent_control_1_app_blocked, new Object[]{1}) : getString(c.h.parent_control_apps_blocked, new Object[]{Integer.valueOf(q22)}));
            }
            I3.getEndIcon().setVisibility(8);
            return;
        }
        I3.getEndIcon().setVisibility(0);
        I3.setContentText(c.h.kid_shield_setting_app_block_note);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$initView$0", new Object[]{view}))) {
            R3();
        }
    }

    private void p5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47159l : this.f36988b1.f47121l;
        if (this.Q.w0() == null || this.Q.w0().d() == null || this.Q.w0().d().isEmpty()) {
            tPTwoLineItemView.setContentText(c.k.m6_iot_space_detail_display_none);
            return;
        }
        Collections.sort(this.Q.w0().d(), new z0());
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.Q.w0().d().iterator();
        if (it2.hasNext()) {
            while (true) {
                sb2.append(e.h(this, it2.next()));
                if (!it2.hasNext()) {
                    break;
                }
                sb2.append(", ");
            }
        }
        tPTwoLineItemView.setContentText((CharSequence) sb2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                a aVar = (a) it2.next();
                if (Objects.equals(aVar.g0(), this.P)) {
                    this.Q = aVar;
                    l5();
                    return;
                }
            }
        }
    }

    private void q5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47152e : this.f36988b1.f47114e;
        com.tplink.apps.data.parentalcontrols.athome.model.e R = this.Q.R();
        tPTwoLineItemView.setContentText(!((AtHomeProfileDetailViewModel) this.M).m() ? c.h.kid_shield_setting_app_limit_note : (R == null || !R.g() || R.f() == null || R.f().isEmpty()) ? c.k.common_off : c.k.common_on);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        ((AtHomeProfileDetailViewModel) this.M).p(this.Q);
    }

    private void r5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47159l : this.f36988b1.f47121l;
        if (this.Q.O() == null || this.Q.O().isEmpty()) {
            tPTwoLineItemView.setContentText(c.k.m6_iot_space_detail_display_none);
            return;
        }
        Collections.sort(this.Q.O(), new x0());
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.Q.O().iterator();
        if (it2.hasNext()) {
            while (true) {
                sb2.append(e.n(this, it2.next()));
                if (!it2.hasNext()) {
                    break;
                }
                sb2.append(", ");
            }
        }
        tPTwoLineItemView.setContentText((CharSequence) sb2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DialogInterface dialogInterface, int i10) {
        O3();
    }

    private void s5() {
        u5();
        this.f36988b1.f47113d.setOnClickListener(new j(this));
        this.f36988b1.f47123n.setOnClickListener(new t(this));
        this.f36988b1.f47120k.setOnClickListener(new u(this));
        this.f36988b1.f47118i.setOnClickListener(new v(this));
        this.f36988b1.f47121l.setOnClickListener(new w(this));
        this.f36988b1.f47117h.setOnClickListener(new x(this));
        this.f36988b1.f47112c.setOnClickListener(new y(this));
        this.f36988b1.f47114e.setOnClickListener(new a0(this));
        this.f36988b1.f47128s.setOnClickListener(new b0(this));
        this.f36988b1.f47132w.setOnClickListener(new c0(this));
        this.f36988b1.f47116g.setOnClickListener(new k(this));
        this.f36988b1.f47122m.setOnClickListener(new l(this));
        this.f36988b1.f47130u.setOnClickListener(new m(this));
        this.f36988b1.f47131v.setOnClickListener(new n(this));
        this.f36988b1.f47125p.setOnClickListener(new p(this));
        this.f36988b1.f47126q.setOnClickListener(new q(this));
        this.f36988b1.f47127r.setOnClickListener(new r(this));
        this.f36988b1.f47129t.setOnClickListener(new s(this));
        c5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$1", new Object[]{view}))) {
            M3();
        }
    }

    private void v5(boolean z10) {
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47162o : this.f36988b1.f47128s).setContentText(z10 ? c.k.common_on : ((AtHomeProfileDetailViewModel) this.M).m() ? c.k.common_off : c.h.parent_control_info_safe_search_note);
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47155h : this.f36988b1.f47117h).getItemViewHelper().R(((AtHomeProfileDetailViewModel) this.M).I0() || ((AtHomeProfileDetailViewModel) this.M).K0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$10", new Object[]{view}))) {
            P3(7);
        }
    }

    private void w5() {
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47163p : this.f36988b1.f47129t).setVisibility(((AtHomeProfileDetailViewModel) this.M).b3() ? 0 : 8);
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47160m : this.f36988b1.f47126q).getItemViewHelper().R(((AtHomeProfileDetailViewModel) this.M).b3());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$11", new Object[]{view}))) {
            P3(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$12", new Object[]{view}))) {
            P3(3);
        }
    }

    private void y5(boolean z10) {
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47167t : this.f36988b1.f47132w).setContentText(z10 ? c.k.common_on : ((AtHomeProfileDetailViewModel) this.M).m() ? c.k.common_off : c.h.parent_control_info_youtube_note);
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47155h : this.f36988b1.f47117h).getItemViewHelper().R(((AtHomeProfileDetailViewModel) this.M).I0() || ((AtHomeProfileDetailViewModel) this.M).K0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view) {
        if (this.f36989i1 == null) {
            this.f36989i1 = new sb.c();
        }
        if (!this.f36989i1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileInfoActivity", "lambda$updateInfoView$13", new Object[]{view}))) {
            P3(4);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G3 */
    public g t1(@Nullable Bundle bundle) {
        return g.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void P3(int i10) {
        Intent intent = new Intent(this, AtHomeContainerActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.Q.g0());
        intent.putExtra("page_state", i10);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void R3() {
        AtHomeProfileSettingFragment A4 = AtHomeProfileSettingFragment.A4(this.Q.g0());
        A4.H4(new d(this));
        A4.show(B0(), AtHomeProfileSettingFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void S3() {
        ((AtHomeProfileDetailViewModel) this.M).P3(this.Q);
        Intent intent = new Intent(this, AtHomeClientEditActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.Q.g0());
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void T3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            Intent intent = new Intent();
            intent.putExtra("remove_owner", true);
            setResult(-1, intent);
            finish();
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed), ((g) this.J).getRoot());
    }

    /* access modifiers changed from: protected */
    public String b5(int i10) {
        if (i10 <= 1) {
            return getString(c.h.parent_control_website_block_num_single, new Object[]{Integer.valueOf(i10)});
        }
        return getString(c.h.parent_control_website_block_num_multi, new Object[]{Integer.valueOf(i10)});
    }

    /* access modifiers changed from: protected */
    public void h5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47162o : this.f36988b1.f47128s;
        int i10 = 0;
        tPTwoLineItemView.setVisibility(((AtHomeProfileDetailViewModel) this.M).I0() ? 0 : 8);
        ImageView endIcon = tPTwoLineItemView.getEndIcon();
        if (((AtHomeProfileDetailViewModel) this.M).m()) {
            i10 = 8;
        }
        endIcon.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.P = extras.getString(AtHomeBaseActivity.S);
            if (extras.containsKey(AtHomeClientListFragment.f36500pc)) {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(extras.getString(AtHomeClientListFragment.f36500pc), ((g) this.J).getRoot());
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> j2() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void j5() {
        TPTwoLineItemView tPTwoLineItemView = ((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47167t : this.f36988b1.f47132w;
        int i10 = 0;
        tPTwoLineItemView.setVisibility(((AtHomeProfileDetailViewModel) this.M).K0() ? 0 : 8);
        ImageView endIcon = tPTwoLineItemView.getEndIcon();
        if (((AtHomeProfileDetailViewModel) this.M).m()) {
            i10 = 8;
        }
        endIcon.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void l2() {
        W3();
        V3();
        X3();
    }

    /* access modifiers changed from: protected */
    public void l5() {
        k<Drawable> K;
        String Q = ((AtHomeProfileDetailViewModel) this.M).Q(this.P);
        if (Q != null) {
            if ("custom".equals(Q) || "default".equals(Q)) {
                String W = ((AtHomeProfileDetailViewModel) this.M).W(this.P);
                String X = ((AtHomeProfileDetailViewModel) this.M).X(this.P);
                Bitmap e10 = !TextUtils.isEmpty(W) ? f7.a.e(W) : !TextUtils.isEmpty(X) ? f7.a.c(this, new File(X)) : null;
                K = e10 != null ? (k) ((k) ((k) com.bumptech.glide.c.H(this).l(e10).C0(((g) this.J).f47276h.getDrawable())).M0(false)).u() : com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
            } else {
                K = com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(Q)));
            }
            ((k) ((k) K.z0(com.tplink.libtputility.platform.a.b(this, 76.0f))).k()).u1(((g) this.J).f47276h);
        }
        ((g) this.J).f47277i.setText(this.Q.getName());
        int size = this.Q.P() == null ? 0 : ((AtHomeProfileDetailViewModel) this.M).D2(this.Q.P()).size();
        (((AtHomeProfileDetailViewModel) this.M).T2() ? this.Z.f47158k : this.f36988b1.f47120k).getTitle().setText(size == 1 ? getString(c.k.qos_device_connt_unit, new Object[]{Integer.valueOf(size)}) : getString(c.k.qos_devices_connt_unit, new Object[]{Integer.valueOf(size)}));
        u5();
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((AtHomeProfileDetailViewModel) this.M).j0().j(this, new u0(this));
        ((AtHomeProfileDetailViewModel) this.M).d0().j(this, new w0(this));
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        X3();
    }

    /* access modifiers changed from: protected */
    public void t5() {
        u5();
        this.Z.f47151d.setOnClickListener(new o(this));
        this.Z.f47158k.setOnClickListener(new d1(this));
        this.Z.f47156i.setOnClickListener(new e1(this));
        this.Z.f47159l.setOnClickListener(new f1(this));
        this.Z.f47155h.setOnClickListener(new g1(this));
        this.Z.f47150c.setOnClickListener(new e(this));
        this.Z.f47152e.setOnClickListener(new f(this));
        this.Z.f47162o.setOnClickListener(new g(this));
        this.Z.f47167t.setOnClickListener(new h(this));
        this.Z.f47154g.setOnClickListener(new i(this));
        this.Z.f47166s.setOnClickListener(new z(this));
        this.Z.f47160m.setOnClickListener(new k0(this));
        this.Z.f47161n.setOnClickListener(new v0(this));
        this.Z.f47163p.setOnClickListener(new c1(this));
    }

    /* access modifiers changed from: protected */
    public void u5() {
        if (((AtHomeProfileDetailViewModel) this.M).A0()) {
            p5();
        } else {
            r5();
        }
        k5();
        o5();
        m5();
        w5();
        v5(this.Q.G0());
        y5(this.Q.I0());
        q5();
        n5();
        h5();
        j5();
        e5();
        f5();
    }

    /* access modifiers changed from: protected */
    public void x5(TPTwoLineItemView tPTwoLineItemView, boolean z10, String str) {
        int i10;
        if (!z10) {
            i10 = c.k.common_off;
        } else if ("daily".equals(str)) {
            i10 = c.h.family_care_time_mode_daily;
        } else if ("workday".equals(str)) {
            i10 = c.h.family_care_time_mode_workday;
        } else if ("custom".equals(str)) {
            i10 = c.h.family_care_time_mode_custom;
        } else {
            return;
        }
        tPTwoLineItemView.setContentText(i10);
    }
}
