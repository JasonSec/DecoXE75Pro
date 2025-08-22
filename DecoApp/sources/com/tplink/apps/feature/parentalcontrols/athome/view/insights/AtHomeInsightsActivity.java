package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bumptech.glide.k;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.layout.AppBarStateChangeListener;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c2;
import g8.i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;
import v2.a;

@AndroidEntryPoint
public class AtHomeInsightsActivity extends z3<i, AtHomeProfileInsightsViewModel> {
    public static final float V1 = 1.0f;

    /* renamed from: b2  reason: collision with root package name */
    public static final float f36708b2 = 2.0f;

    /* renamed from: i1  reason: collision with root package name */
    public static final float f36709i1 = -2.0f;

    /* renamed from: v1  reason: collision with root package name */
    public static final float f36710v1 = -1.0f;

    /* renamed from: x1  reason: collision with root package name */
    public static final float f36711x1 = -0.5f;

    /* renamed from: y1  reason: collision with root package name */
    public static final float f36712y1 = 0.5f;
    protected i Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f36713b1;

    class a extends FragmentStateAdapter {
        a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            AtHomeInsightsActivity atHomeInsightsActivity;
            String str;
            String O2;
            if (i10 == 1) {
                atHomeInsightsActivity = AtHomeInsightsActivity.this;
                str = AtHomeInsightsModeFragment.Y;
                O2 = atHomeInsightsActivity.P;
            } else if (i10 != 2) {
                atHomeInsightsActivity = AtHomeInsightsActivity.this;
                str = AtHomeInsightsModeFragment.X;
                O2 = atHomeInsightsActivity.P;
            } else {
                atHomeInsightsActivity = AtHomeInsightsActivity.this;
                str = AtHomeInsightsModeFragment.Z;
                O2 = atHomeInsightsActivity.P;
            }
            return atHomeInsightsActivity.W2(str, O2);
        }

        public int getItemCount() {
            return 3;
        }
    }

    private void A3() {
        this.Z.f47306f.O();
        FlexibleBlockProfileFragment a10 = FlexibleBlockProfileFragment.f36772i2.a(this.Q.getName());
        a10.A3(new j(this, a10));
        a10.show(B0(), FlexibleBlockProfileFragment.class.getName());
    }

    private void B3() {
        this.Z.f47302b.O();
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.C0330c.svg_parental_ctrl_adjust_time).m(c.f.mp_svg_cross_circle_surface).z(false).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new i(this)).L(B0(), "TPModalBottomSheet");
    }

    private void C3() {
        if (((AtHomeProfileInsightsViewModel) this.M).h5()) {
            D3();
        } else {
            B3();
        }
    }

    private void F3() {
        int i10;
        int i11;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        this.Z.f47306f.setVisibility((!g3() || this.Q.u0() > 0) ? 0 : 8);
        if (this.Q.U()) {
            tPIndeterminateProgressButton = this.Z.f47306f;
            i11 = c.k.common_allow;
            i10 = c.C0330c.svg_allow;
        } else {
            tPIndeterminateProgressButton = this.Z.f47306f;
            i11 = c.k.common_block;
            i10 = c.C0330c.svg_block;
        }
        tPIndeterminateProgressButton.setDefaultText((CharSequence) V2(this, i11, i10));
        this.Z.f47306f.setContentDescription(getString(i11));
        if (g.E(this)) {
            T2();
        }
    }

    /* access modifiers changed from: private */
    public void G3(List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        if (list != null && !list.isEmpty()) {
            for (com.tplink.apps.data.parentalcontrols.athome.model.a aVar : new ArrayList(list)) {
                if (aVar.g0() != null && aVar.g0().equals(this.P)) {
                    this.Q = aVar;
                    E3();
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0199  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H3() {
        /*
            r7 = this;
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            boolean r0 = r0.U()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0015
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            int r0 = r0.u0()
            if (r0 > 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r0 = r2
            goto L_0x0016
        L_0x0015:
            r0 = r1
        L_0x0016:
            r7.x3(r0)
            if (r0 == 0) goto L_0x002e
            g8.i r0 = r7.Z
            android.widget.ImageView r0 = r0.f47322v
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_blocked
            r0.setImageResource(r3)
            g8.i r0 = r7.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_owner_blocked
        L_0x002a:
            r0.setText(r3)
            goto L_0x0095
        L_0x002e:
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            java.util.List r0 = r0.P()
            if (r0 == 0) goto L_0x0085
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            java.util.List r0 = r0.P()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0043
            goto L_0x0085
        L_0x0043:
            R r0 = r7.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            com.tplink.apps.data.parentalcontrols.athome.model.a r3 = r7.Q
            java.util.List r3 = r3.P()
            int r0 = r0.b0(r3)
            if (r0 != 0) goto L_0x0054
            goto L_0x0085
        L_0x0054:
            if (r0 != r1) goto L_0x0066
            g8.i r0 = r7.Z
            android.widget.ImageView r0 = r0.f47322v
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_online
            r0.setImageResource(r3)
            g8.i r0 = r7.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_insight_device_online
            goto L_0x002a
        L_0x0066:
            g8.i r3 = r7.Z
            android.widget.ImageView r3 = r3.f47322v
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_online
            r3.setImageResource(r4)
            g8.i r3 = r7.Z
            com.tplink.design.text.TPTextView r3 = r3.f47323w
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_insight_devices_online
            java.lang.Object[] r5 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r2] = r0
            java.lang.String r0 = r7.getString(r4, r5)
            r3.setText(r0)
            goto L_0x0095
        L_0x0085:
            g8.i r0 = r7.Z
            android.widget.ImageView r0 = r0.f47322v
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_offline
            r0.setImageResource(r3)
            g8.i r0 = r7.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            int r3 = com.tplink.apps.design.c.k.common_offline
            goto L_0x002a
        L_0x0095:
            boolean r0 = com.tplink.design.util.accessibility.g.q(r7)
            if (r0 == 0) goto L_0x00a2
            g8.i r0 = r7.Z
            android.widget.ImageButton r0 = r0.f47308h
            r0.setClickable(r2)
        L_0x00a2:
            g8.i r0 = r7.Z
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f47317q
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.design.util.accessibility.d r0 = r0.g()
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.k r3 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.k
            r3.<init>(r7)
            com.tplink.design.util.accessibility.d r0 = r0.r(r3)
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.l r3 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.l
            r3.<init>(r7)
            r0.h(r3)
            R r0 = r7.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            boolean r0 = r0.m()
            if (r0 != 0) goto L_0x00d3
            R r0 = r7.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            boolean r0 = r0.D0()
            if (r0 == 0) goto L_0x0177
        L_0x00d3:
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            boolean r0 = r0.H0()
            if (r0 == 0) goto L_0x0177
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            java.lang.Integer r0 = r0.s0()
            if (r0 != 0) goto L_0x00e5
            r0 = r2
            goto L_0x00ef
        L_0x00e5:
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.Q
            java.lang.Integer r0 = r0.s0()
            int r0 = r0.intValue()
        L_0x00ef:
            r3 = 100
            if (r0 > 0) goto L_0x00f5
            r0 = r2
            goto L_0x010c
        L_0x00f5:
            com.tplink.apps.data.parentalcontrols.athome.model.a r4 = r7.Q
            java.lang.Integer r4 = r4.t0()
            if (r4 != 0) goto L_0x00ff
            r4 = r2
            goto L_0x0109
        L_0x00ff:
            com.tplink.apps.data.parentalcontrols.athome.model.a r4 = r7.Q
            java.lang.Integer r4 = r4.t0()
            int r4 = r4.intValue()
        L_0x0109:
            int r4 = r4 * r3
            int r3 = r4 / r0
        L_0x010c:
            g8.i r4 = r7.Z
            com.tplink.design.card.TPConstraintCardView r4 = r4.f47325y
            r4.setVisibility(r2)
            g8.i r4 = r7.Z
            android.widget.ProgressBar r4 = r4.A
            r4.setProgress(r3)
            g8.i r3 = r7.Z
            android.widget.TextView r3 = r3.C
            com.tplink.apps.data.parentalcontrols.athome.model.a r4 = r7.Q
            int r4 = r4.v0()
            java.lang.String r4 = b7.b.b0(r7, r4)
            r3.setText(r4)
            com.tplink.apps.data.parentalcontrols.athome.model.a r3 = r7.Q
            int r3 = r3.v0()
            r7.y3(r0, r3)
            g8.i r3 = r7.Z
            com.tplink.design.card.TPConstraintCardView r3 = r3.f47325y
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            com.tplink.apps.data.parentalcontrols.athome.model.a r6 = r7.Q
            int r6 = r6.v0()
            java.lang.String r6 = b7.b.c0(r7, r6)
            r5.append(r6)
            java.lang.String r6 = " "
            r5.append(r6)
            g8.i r6 = r7.Z
            android.widget.TextView r6 = r6.D
            java.lang.CharSequence r6 = r6.getText()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4[r2] = r5
            com.tplink.apps.data.parentalcontrols.athome.model.a r2 = r7.Q
            int r2 = r2.v0()
            java.lang.String r0 = r7.X2(r0, r2)
            r4[r1] = r0
            java.lang.String r0 = com.tplink.design.util.accessibility.g.s(r4)
            r3.setContentDescription(r0)
            goto L_0x0180
        L_0x0177:
            g8.i r0 = r7.Z
            com.tplink.design.card.TPConstraintCardView r0 = r0.f47325y
            r1 = 8
            r0.setVisibility(r1)
        L_0x0180:
            g8.i r0 = r7.Z
            android.view.View r0 = r0.f47316p
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            g8.i r1 = r7.Z
            com.tplink.design.card.TPConstraintCardView r1 = r1.f47325y
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x0199
            android.content.res.Resources r1 = r7.getResources()
            int r2 = pb.b.f.tpds_all_dp_296
            goto L_0x019f
        L_0x0199:
            android.content.res.Resources r1 = r7.getResources()
            int r2 = pb.b.f.tpds_all_dp_180
        L_0x019f:
            float r1 = r1.getDimension(r2)
            int r1 = (int) r1
            r0.height = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity.H3():void");
    }

    private void S2() {
        AtHomeProfileInsightsViewModel atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = this.Q;
        atHomeProfileInsightsViewModel.h(aVar, aVar.T() == null || !this.Q.T().booleanValue());
    }

    private void T2() {
        androidx.constraintlayout.widget.c cVar;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (this.Z.f47306f.getVisibility() == 0 && this.Z.f47302b.getVisibility() == 0) {
            cVar = new androidx.constraintlayout.widget.c();
            cVar.H(this.Z.f47310j);
            int id2 = this.Z.f47306f.getId();
            int id3 = this.Z.f47310j.getId();
            Resources resources = getResources();
            int i10 = b.f.tpds_all_dp_16;
            cVar.L(id2, 6, id3, 6, (int) resources.getDimension(i10));
            cVar.L(this.Z.f47306f.getId(), 4, this.Z.f47302b.getId(), 3, 0);
            cVar.L(this.Z.f47306f.getId(), 7, this.Z.f47310j.getId(), 7, (int) getResources().getDimension(i10));
            cVar.K(this.Z.f47306f.getId(), 3, this.Z.f47325y.getId(), 4);
            cVar.L(this.Z.f47302b.getId(), 6, this.Z.f47306f.getId(), 6, 0);
            cVar.K(this.Z.f47302b.getId(), 3, this.Z.f47306f.getId(), 4);
            cVar.L(this.Z.f47302b.getId(), 7, this.Z.f47306f.getId(), 7, 0);
            cVar.K(this.Z.f47302b.getId(), 4, this.Z.f47324x.getId(), 3);
        } else {
            if (this.Z.f47306f.getVisibility() == 0 && this.Z.f47302b.getVisibility() == 8) {
                cVar = new androidx.constraintlayout.widget.c();
                cVar.H(this.Z.f47310j);
                cVar.K(this.Z.f47306f.getId(), 4, this.Z.f47324x.getId(), 3);
                int id4 = this.Z.f47306f.getId();
                int id5 = this.Z.f47310j.getId();
                Resources resources2 = getResources();
                int i11 = b.f.tpds_all_dp_16;
                androidx.constraintlayout.widget.c cVar2 = cVar;
                cVar2.L(id4, 7, id5, 7, (int) resources2.getDimension(i11));
                cVar2.L(this.Z.f47306f.getId(), 6, this.Z.f47310j.getId(), 6, (int) getResources().getDimension(i11));
                cVar.K(this.Z.f47306f.getId(), 3, this.Z.f47325y.getId(), 4);
                tPIndeterminateProgressButton = this.Z.f47302b;
            } else if (this.Z.f47306f.getVisibility() == 8 && this.Z.f47302b.getVisibility() == 0) {
                cVar = new androidx.constraintlayout.widget.c();
                cVar.H(this.Z.f47310j);
                cVar.K(this.Z.f47302b.getId(), 4, this.Z.f47324x.getId(), 3);
                int id6 = this.Z.f47302b.getId();
                int id7 = this.Z.f47310j.getId();
                Resources resources3 = getResources();
                int i12 = b.f.tpds_all_dp_16;
                cVar.L(id6, 7, id7, 7, (int) resources3.getDimension(i12));
                cVar.L(this.Z.f47302b.getId(), 6, this.Z.f47310j.getId(), 6, (int) getResources().getDimension(i12));
                cVar.K(this.Z.f47302b.getId(), 3, this.Z.f47325y.getId(), 4);
                tPIndeterminateProgressButton = this.Z.f47306f;
            } else {
                return;
            }
            cVar.E(tPIndeterminateProgressButton.getId());
        }
        cVar.r(this.Z.f47310j);
    }

    private int U2(List<String> list) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (String.valueOf(0.5f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10)) || String.valueOf(2.0f).equals(list.get(i10))) {
                return i10;
            }
        }
        return list.size() - 1;
    }

    /* access modifiers changed from: private */
    public void Z2(com.tplink.apps.feature.parentalcontrols.athome.bean.a aVar) {
        this.Z.f47306f.O();
        if (aVar != null) {
            a3(aVar.c());
        }
    }

    private void a3(boolean z10) {
        if (z10) {
            E3();
            com.tplink.design.dialog.b.u(this, Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
            return;
        }
        d.w(getString(c.h.parent_control_dpi_common_failed), this.Z.getRoot());
    }

    /* access modifiers changed from: private */
    public void b3(Boolean bool) {
        this.Z.f47302b.O();
        if (bool != null) {
            a3(bool.booleanValue());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0097, code lost:
        if (r1 != 0) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.String> c3() {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            R r1 = r8.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r1
            boolean r1 = r1.v0()
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == 0) goto L_0x009a
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r8.Q
            int r1 = r1.u0()
            com.tplink.apps.data.parentalcontrols.athome.model.a r5 = r8.Q
            boolean r5 = r5.U()
            if (r5 != 0) goto L_0x002e
            if (r1 <= 0) goto L_0x002e
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_block_for_today
            java.lang.String r5 = r8.getString(r5)
            r0.add(r5)
        L_0x002e:
            float r1 = (float) r1
            r5 = -1073741824(0xffffffffc0000000, float:-2.0)
            float r6 = java.lang.Math.abs(r5)
            r7 = 1114636288(0x42700000, float:60.0)
            float r6 = r6 * r7
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x0043
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.add(r5)
        L_0x0043:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = java.lang.Math.abs(r5)
            float r6 = r6 * r7
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x0055
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.add(r5)
        L_0x0055:
            r5 = -1090519040(0xffffffffbf000000, float:-0.5)
            float r6 = java.lang.Math.abs(r5)
            float r6 = r6 * r7
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 < 0) goto L_0x0067
            java.lang.String r1 = java.lang.String.valueOf(r5)
            r0.add(r1)
        L_0x0067:
            java.util.Calendar r1 = b7.b.K()
            r5 = 11
            int r5 = r1.get(r5)
            r6 = 12
            int r1 = r1.get(r6)
            r6 = 23
            if (r5 < r6) goto L_0x007f
            r7 = 30
            if (r1 > r7) goto L_0x0086
        L_0x007f:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.add(r4)
        L_0x0086:
            if (r5 < r6) goto L_0x008a
            if (r1 != 0) goto L_0x0091
        L_0x008a:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.add(r3)
        L_0x0091:
            r3 = 22
            if (r5 < r3) goto L_0x00a8
            if (r5 != r3) goto L_0x00af
            if (r1 != 0) goto L_0x00af
            goto L_0x00a8
        L_0x009a:
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r0.add(r1)
            java.lang.String r1 = java.lang.String.valueOf(r3)
            r0.add(r1)
        L_0x00a8:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r0.add(r1)
        L_0x00af:
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_no_limit_for_today
            java.lang.String r1 = r8.getString(r1)
            r0.add(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity.c3():java.util.List");
    }

    private void d3() {
        this.Z.f47313m.setVisibility(((AtHomeProfileInsightsViewModel) this.M).d5() ? 0 : 8);
        f3();
        i iVar = this.Z;
        new com.google.android.material.tabs.d(iVar.f47313m, iVar.f47314n, new m()).a();
    }

    private void e3() {
        this.Z.f47320t.setText(this.Q.getName());
        this.Z.f47303c.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, @NonNull AppBarStateChangeListener.State state, int i10) {
                float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
                AtHomeInsightsActivity.this.Z.f47310j.setAlpha(1.0f - abs);
                AtHomeInsightsActivity.this.Z.f47320t.setAlpha(abs);
                if (abs == 0.0f) {
                    AtHomeInsightsActivity atHomeInsightsActivity = AtHomeInsightsActivity.this;
                    atHomeInsightsActivity.Z.f47324x.setVisibility(((AtHomeProfileInsightsViewModel) atHomeInsightsActivity.M).d5() ? 0 : 8);
                } else if (abs >= 1.0f) {
                    AtHomeInsightsActivity atHomeInsightsActivity2 = AtHomeInsightsActivity.this;
                    atHomeInsightsActivity2.Z.f47307g.setBackgroundColor(atHomeInsightsActivity2.D1(atHomeInsightsActivity2.C1(a.c.colorSurface)));
                    ((AtHomeProfileInsightsViewModel) AtHomeInsightsActivity.this.M).C5(Float.valueOf(abs));
                }
                AtHomeInsightsActivity.this.Z.f47307g.setBackgroundColor(0);
                ((AtHomeProfileInsightsViewModel) AtHomeInsightsActivity.this.M).C5(Float.valueOf(abs));
            }
        });
    }

    private void f3() {
        this.Z.f47314n.setAdapter(new a(this));
        this.Z.f47314n.setCurrentItem(0, true);
        this.Z.f47314n.setUserInputEnabled(false);
    }

    private boolean g3() {
        return ((AtHomeProfileInsightsViewModel) this.M).H0() && h3();
    }

    private boolean h3() {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = this.Q;
        if (aVar == null) {
            return false;
        }
        com.tplink.apps.data.parentalcontrols.athome.model.d L = aVar.L();
        l i02 = this.Q.i0();
        com.tplink.apps.data.parentalcontrols.athome.model.i V = this.Q.V();
        return ((L == null || L.l() == null || !L.l().booleanValue()) && (i02 == null || i02.o() == null || !i02.o().booleanValue()) && (V == null || V.o() == null || !V.o().booleanValue())) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f36713b1 == null) {
            this.f36713b1 = new sb.c();
        }
        if (!this.f36713b1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsActivity", "lambda$initContentView$0", new Object[]{view}))) {
            Y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.f36713b1 == null) {
            this.f36713b1 = new sb.c();
        }
        if (!this.f36713b1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsActivity", "lambda$initContentView$1", new Object[]{view}))) {
            Y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.f36713b1 == null) {
            this.f36713b1 = new sb.c();
        }
        if (!this.f36713b1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsActivity", "lambda$initContentView$2", new Object[]{view}))) {
            z3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.f36713b1 == null) {
            this.f36713b1 = new sb.c();
        }
        if (!this.f36713b1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsActivity", "lambda$initContentView$3", new Object[]{view}))) {
            C3();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m3(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? i10 != 2 ? c.h.parent_control_insights_tab_day : c.h.parent_control_insights_tab_month : c.h.parent_control_insights_tab_week);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(DialogInterface dialogInterface, int i10) {
        S2();
        this.Z.f47306f.setInProgress(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(DialogInterface dialogInterface, int i10) {
        this.Z.f47306f.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(DialogInterface dialogInterface) {
        this.Z.f47306f.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(FlexibleBlockProfileFragment flexibleBlockProfileFragment, String str) {
        ((AtHomeProfileInsightsViewModel) this.M).O(this.Q, true, str);
        this.Z.f47306f.setInProgress(true);
        flexibleBlockProfileFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(TPWheelView tPWheelView, boolean z10, List list, TPModalBottomSheet tPModalBottomSheet, View view) {
        int i10;
        String str;
        AtHomeProfileInsightsViewModel atHomeProfileInsightsViewModel;
        if (this.f36713b1 == null) {
            this.f36713b1 = new sb.c();
        }
        if (!this.f36713b1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsActivity", "lambda$showRewardDialog$10", new Object[]{view}))) {
            int selectedPosition = tPWheelView.getSelectedPosition();
            if (((AtHomeProfileInsightsViewModel) this.M).v0()) {
                if (selectedPosition == 0 && z10) {
                    atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                    str = this.P;
                    i10 = -1440;
                } else if (selectedPosition == list.size() - 1) {
                    atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                    str = this.P;
                    i10 = 1440;
                } else {
                    float parseFloat = Float.parseFloat((String) list.get(selectedPosition)) * 60.0f;
                    td.a.g("adjustTime", String.valueOf(parseFloat));
                    ((AtHomeProfileInsightsViewModel) this.M).r(this.P, (int) parseFloat);
                    tPModalBottomSheet.dismiss();
                    this.Z.f47302b.setInProgress(true);
                }
            } else if (selectedPosition == 0) {
                atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                str = this.P;
                i10 = 30;
            } else if (selectedPosition == 1) {
                atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                str = this.P;
                i10 = 60;
            } else if (selectedPosition != 2) {
                if (selectedPosition == 3) {
                    atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                    str = this.P;
                    i10 = -1;
                }
                tPModalBottomSheet.dismiss();
                this.Z.f47302b.setInProgress(true);
            } else {
                atHomeProfileInsightsViewModel = (AtHomeProfileInsightsViewModel) this.M;
                str = this.P;
                i10 = 120;
            }
            atHomeProfileInsightsViewModel.r(str, i10);
            tPModalBottomSheet.dismiss();
            this.Z.f47302b.setInProgress(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(TPModalBottomSheet tPModalBottomSheet, View view) {
        boolean z10 = !this.Q.U() && this.Q.u0() > 0;
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> c32 = c3();
        tPWheelView.setData(c32);
        tPWheelView.setSelectedPosition(U2(c32));
        tPWheelView.setRightText(getString(c.h.parent_control_insights_no_limit_for_today).equals(c32.get(tPWheelView.getSelectedPosition())) ? "" : getString(c.k.common_hours));
        tPWheelView.setFocusable(true);
        tPWheelView.setContentDescription(c32.get(tPWheelView.getSelectedPosition()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPWheelView.getRightText());
        a10.f47196e.setText(((AtHomeProfileInsightsViewModel) this.M).v0() ? c.h.parental_control_reward_add_subtract_only_tip : c.h.parental_control_reward_add_only_tip);
        a10.f47194c.setText(getString(c.h.parental_control_remaining_time, new Object[]{b7.b.g0(this, this.Q.u0())}));
        tPWheelView.setOnItemSelectedListener(new g(this, c32, z10, tPWheelView));
        a10.f47193b.setOnClickListener(new h(this, tPWheelView, z10, c32, tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f47197f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(List list, boolean z10, TPWheelView tPWheelView, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        String str;
        if (i10 == list.size() - 1 || (i10 == 0 && ((AtHomeProfileInsightsViewModel) this.M).v0() && z10)) {
            str = "";
        } else {
            str = getString((String.valueOf(-1.0f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10))) ? c.k.speedtest_unit_hour : c.k.common_hours);
        }
        wheelView.setRightText(str);
        tPWheelView.setContentDescription(((String) list.get(i10)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + wheelView.getRightText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(DialogInterface dialogInterface, int i10) {
        k2(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_INSIGHTS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v3() {
        return g.s(this.Z.f47315o.getText().toString(), this.Z.f47323w.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w3() {
        return getString(c.h.mp_hs_parent_control_insights_edit_profile_hint);
    }

    private void x3(boolean z10) {
        this.Z.f47323w.setTextColor(e.a.a(this, z10 ? c.b.parent_control_blocked_text_color : b.e.tpds_text_color_secondary));
        this.Z.f47323w.setBackgroundResource(z10 ? c.C0330c.shape_rect_rounded_color_on_background_orange_16 : c.C0330c.shape_rect_rounded_color_on_background_alpha_10);
        this.Z.f47323w.setTextColorResourceHighContrast(z10 ? ColorStateList.valueOf(ContextCompat.getColor(this, e7.c.c(this, b.c.colorSecondaryVariant))) : e.a.a(this, b.e.tpds_text_color_secondary));
    }

    /* access modifiers changed from: protected */
    public void D3() {
        new x2.b(this).J(c.h.home_care_manager_subscribe_title).n(G1(((AtHomeProfileInsightsViewModel) this.M).k0())).B(c.k.common_subscribe, new a(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void E3() {
        k<Drawable> K;
        String Q = ((AtHomeProfileInsightsViewModel) this.M).Q(this.P);
        int i10 = 0;
        if (Q != null) {
            if ("custom".equals(Q) || "default".equals(Q)) {
                String W = ((AtHomeProfileInsightsViewModel) this.M).W(this.P);
                String X = ((AtHomeProfileInsightsViewModel) this.M).X(this.P);
                Bitmap e10 = !TextUtils.isEmpty(W) ? f7.a.e(W) : !TextUtils.isEmpty(X) ? f7.a.c(this, new File(X)) : null;
                K = e10 != null ? (k) ((k) ((k) com.bumptech.glide.c.H(this).l(e10).C0(this.Z.f47318r.getDrawable())).M0(false)).u() : com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
            } else {
                K = com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(Q)));
            }
            ((k) ((k) K.z0(com.tplink.libtputility.platform.a.b(this, 48.0f))).k()).u1(this.Z.f47318r);
        }
        this.Z.f47315o.setText(this.Q.getName());
        F3();
        H3();
        ImageView imageView = this.Z.f47321u;
        if (!((AtHomeProfileInsightsViewModel) this.M).a3(this.Q)) {
            i10 = 8;
        }
        imageView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: R2 */
    public i t1(@Nullable Bundle bundle) {
        i c10 = i.c(getLayoutInflater());
        this.Z = c10;
        c10.E.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        return this.Z;
    }

    /* access modifiers changed from: protected */
    public SpannableStringBuilder V2(Context context, int i10, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().y(context, context.getString(i10), i11, C1(b.c.colorPrimary), true);
    }

    /* access modifiers changed from: protected */
    public Fragment W2(String str, String str2) {
        return AtHomeInsightsModeFragment.G4(str, str2);
    }

    /* access modifiers changed from: protected */
    public String X2(int i10, int i11) {
        if (i10 >= 1440) {
            return getString(c.h.parent_control_insights_no_limit_for_today);
        }
        if (i11 >= i10) {
            return getString(c.h.parent_control_insights_block_for_today);
        }
        return getString(c.h.mp_hs_parent_control_today_limit, new Object[]{b7.b.c0(this, i10)});
    }

    /* access modifiers changed from: protected */
    public void Y2() {
        Intent intent = new Intent(this, AtHomeProfileInfoActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.P);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        super.e2(bundle);
        d3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> j2() {
        return AtHomeProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        if (this.P != null && this.Q != null) {
            e3();
            E3();
            this.Z.f47308h.setOnClickListener(new n(this));
            this.Z.f47317q.setOnClickListener(new o(this));
            this.Z.f47306f.setOnClickListener(new p(this));
            this.Z.f47302b.setDefaultText((CharSequence) V2(this, ((AtHomeProfileInsightsViewModel) this.M).v0() ? c.k.common_adjust : c.h.family_care_owner_reward, c.C0330c.svg_adjust_time));
            this.Z.f47302b.setContentDescription(getString(((AtHomeProfileInsightsViewModel) this.M).v0() ? c.k.common_adjust : c.h.family_care_owner_reward));
            this.Z.f47302b.setOnClickListener(new q(this));
            this.Z.f47302b.setVisibility(g3() ? 0 : 8);
            this.Z.f47319s.setVisibility(8);
            if (g.E(this) && g3()) {
                T2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((AtHomeProfileInsightsViewModel) this.M).e0().j(this, new d(this));
        ((AtHomeProfileInsightsViewModel) this.M).f0().j(this, new e(this));
        ((AtHomeProfileInsightsViewModel) this.M).d0().j(this, new f(this));
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        i2();
        l2();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        i2();
        l2();
    }

    /* access modifiers changed from: protected */
    public void y3(int i10, int i11) {
        String str;
        int i12;
        if (i10 >= 1440) {
            i12 = c.h.parent_control_insights_no_limit_for_today;
        } else if (i11 >= i10) {
            i12 = c.h.parent_control_insights_block_for_today;
        } else {
            str = b7.b.b0(this, i10);
            this.Z.B.setText(str);
        }
        str = getString(i12);
        this.Z.B.setText(str);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        if (this.Q.U() || this.Q.u0() <= 0) {
            S2();
            this.Z.f47306f.setInProgress(true);
        } else if (((AtHomeProfileInsightsViewModel) this.M).B0()) {
            A3();
        } else {
            new x2.b(this).J(c.h.parent_control_block_internet_access).n(getString(c.h.parent_control_block_internet_message, new Object[]{this.Q.getName() == null ? "" : this.Q.getName()})).B(c.k.common_block, new r(this)).r(c.k.common_cancel, new b(this)).x(new c(this)).O();
        }
    }
}
