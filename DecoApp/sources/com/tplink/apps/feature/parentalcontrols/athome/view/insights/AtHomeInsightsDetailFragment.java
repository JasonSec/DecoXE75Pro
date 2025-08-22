package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.recyclerview.widget.RecyclerView;
import b7.b;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.h;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.design.c;
import com.tplink.apps.design.widget.WeekDateSelector;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.c2;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.i2;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.t1;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileInsightWebsitesBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.s;
import g8.x1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class AtHomeInsightsDetailFragment extends a4<s, AtHomeProfileInsightsViewModel> {
    protected Calendar A;
    protected int B;
    protected int C;
    private c D;

    /* renamed from: t  reason: collision with root package name */
    private i2 f36716t;

    /* renamed from: u  reason: collision with root package name */
    private c2 f36717u;

    /* renamed from: v  reason: collision with root package name */
    private t1 f36718v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f36719w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f36720x = false;

    /* renamed from: y  reason: collision with root package name */
    protected boolean f36721y = true;

    /* renamed from: z  reason: collision with root package name */
    protected InsightsDateBean f36722z = new InsightsDateBean();

    class a implements c2.d {
        a() {
        }

        public void a(ProfileInsightWebsitesBean profileInsightWebsitesBean) {
            AtHomeInsightsDetailFragment.this.u3(profileInsightWebsitesBean.getUrl());
        }

        public String b(ProfileInsightWebsitesBean profileInsightWebsitesBean) {
            AtHomeInsightsDetailFragment atHomeInsightsDetailFragment = AtHomeInsightsDetailFragment.this;
            return atHomeInsightsDetailFragment.getString(atHomeInsightsDetailFragment.x2(profileInsightWebsitesBean.getUrl(), false));
        }

        public void c(ProfileInsightWebsitesBean profileInsightWebsitesBean) {
            com.tplink.libtputility.platform.a.p(AtHomeInsightsDetailFragment.this.getContext(), String.format("https://%s", new Object[]{profileInsightWebsitesBean.getUrl()}));
        }
    }

    private long A2() {
        this.A.setTimeInMillis(t2());
        Calendar J = b.J(this.A, -12);
        this.A = J;
        return J.getTimeInMillis();
    }

    private void A3() {
        String str;
        if (N2()) {
            str = getString(c.h.parent_control_insights_this_week);
        } else {
            Date date = new Date(b.t0(this.f36722z.getSelectWeekStart()));
            Date date2 = new Date(b.t0(this.f36722z.getSelectWeekEnd()));
            String str2 = M2(date) == M2(date2) ? "MMM dd - " : "MMM dd, yyyy - ";
            String str3 = I2() ? "dd" : "MMM dd";
            if (!M2(date2)) {
                str3 = str3 + ", yyyy";
            }
            str = new SimpleDateFormat(str2, Locale.getDefault()).format(date) + new SimpleDateFormat(str3, Locale.getDefault()).format(date2);
        }
        y3(str);
    }

    private void B3(boolean z10) {
        ((s) this.f28066b).f47582p.setEndOptionIcon(z10 ? c.C0330c.mp_hs_svg_date_select_arrow_end_availeble : c.C0330c.mp_hs_svg_date_select_arrow_end_unavaileble);
        ((s) this.f28066b).f47582p.setEndOptionEnable(z10);
        ((s) this.f28066b).f47582p.setEndContentDescription(getString(c.k.common_next));
    }

    private List<String> C2(String str) {
        List<String> arrayList = new ArrayList<>();
        if (this.f36479k.x0() != null) {
            arrayList = this.f36479k.x0();
            if (arrayList.contains(str)) {
                arrayList.remove(str);
                return arrayList;
            }
        }
        arrayList.add(str);
        return arrayList;
    }

    private void C3(boolean z10) {
        if (!((AtHomeProfileInsightsViewModel) this.f36480l).d5()) {
            z10 = false;
        }
        ((s) this.f28066b).f47582p.setStartOptionIcon(z10 ? c.C0330c.mp_hs_svg_date_select_arrow_start_availeble : c.C0330c.mp_hs_svg_date_select_arrow_start_unavaileble);
        ((s) this.f28066b).f47582p.setStartOptionEnable(z10);
        ((s) this.f28066b).f47582p.setStartContentDescription(getString(c.k.talkback_prev));
    }

    private void D3() {
        a.c cVar;
        int i10;
        int i11;
        boolean z10;
        String str;
        int i12;
        Context context;
        com.tplink.apps.extensions.spannable.a aVar;
        TextView textView;
        int i13 = ((AtHomeProfileInsightsViewModel) this.f36480l).D0() ? c.g.mp_hs_ill_parent_control_homecare_guide_empty : c.C0330c.svg_lock_device;
        if (!this.f36720x && !AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            int i14 = 8;
            if (AtHomeInsightsModeFragment.Y.equals(this.f36722z.getDateMode())) {
                ((s) this.f28066b).f47591y.setVisibility(((AtHomeProfileInsightsViewModel) this.f36480l).f5() ? 0 : 8);
                TextView textView2 = ((s) this.f28066b).f47584r;
                if (!((AtHomeProfileInsightsViewModel) this.f36480l).f5()) {
                    i14 = 0;
                }
                textView2.setVisibility(i14);
                ((s) this.f28066b).f47584r.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i13, 0, 0);
                if (((AtHomeProfileInsightsViewModel) this.f36480l).D0()) {
                    textView = ((s) this.f28066b).f47584r;
                    aVar = com.tplink.apps.extensions.spannable.a.H();
                    context = requireContext();
                    i12 = c.h.mp_hs_parent_control_homecare_unlock_insights;
                    str = H0(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling);
                    z10 = true;
                    i11 = B0(16842907);
                    i10 = B0(b.c.textColorLinkVariant);
                    cVar = new g0(this);
                } else {
                    textView = ((s) this.f28066b).f47584r;
                    aVar = com.tplink.apps.extensions.spannable.a.H();
                    context = requireContext();
                    i12 = c.h.parent_control_insights_upgrade_to_unlock_tips_week;
                    str = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
                    z10 = true;
                    i11 = B0(16842907);
                    i10 = B0(b.c.textColorLinkVariant);
                    cVar = new h0(this);
                }
            } else {
                if (AtHomeInsightsModeFragment.Z.equals(this.f36722z.getDateMode())) {
                    ((s) this.f28066b).f47591y.setVisibility(8);
                    ((s) this.f28066b).f47584r.setVisibility(0);
                    ((s) this.f28066b).f47584r.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i13, 0, 0);
                    if (((AtHomeProfileInsightsViewModel) this.f36480l).D0()) {
                        textView = ((s) this.f28066b).f47584r;
                        aVar = com.tplink.apps.extensions.spannable.a.H();
                        context = requireContext();
                        i12 = c.h.mp_hs_parent_control_homecare_unlock_insights;
                        str = H0(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling);
                        z10 = true;
                        i11 = B0(16842907);
                        i10 = B0(b.c.textColorLinkVariant);
                        cVar = new i0(this);
                    } else {
                        textView = ((s) this.f28066b).f47584r;
                        aVar = com.tplink.apps.extensions.spannable.a.H();
                        context = requireContext();
                        i12 = c.h.parent_control_insights_upgrade_to_unlock_tips_month;
                        str = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
                        z10 = true;
                        i11 = B0(16842907);
                        i10 = B0(b.c.textColorLinkVariant);
                        cVar = new j0(this);
                    }
                }
                ((s) this.f28066b).f47584r.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
            }
            textView.setText(aVar.r(context, i12, str, z10, i11, i10, cVar));
            ((s) this.f28066b).f47584r.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    private void E2(x1 x1Var, TPModalBottomSheet tPModalBottomSheet) {
        Calendar v22 = v2();
        Calendar B2 = B2();
        x1Var.f47725c.setShowDay(false);
        x1Var.f47725c.setYearRange(s2() - 1, s2());
        x1Var.f47725c.setDateRange(v22, B2, WheelView.OverRangeMode.HIDE_ITEM);
        x1Var.f47725c.setSelectedDate(new Date(z2().getTimeInMillis()));
        x1Var.f47725c.setFocusable(true);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM, yyyy", Locale.getDefault());
        x1Var.f47725c.setContentDescription(simpleDateFormat.format(new Date()));
        x1Var.f47725c.setOnDateSelectedListener(new k0(simpleDateFormat, x1Var));
        x1Var.f47724b.setOnClickListener(new l0(this, x1Var, tPModalBottomSheet));
    }

    private void E3(String str) {
        new x2.b(requireContext()).m(c.h.family_care_add_block_website_tip).B(c.k.common_move, new f0(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void F3(String str) {
        new x2.b(requireContext()).n(str).B(c.h.m6_monthly_report_search_title, new m0(this, str)).r(x2(str, true), new n0(this, str)).O();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G3() {
        /*
            r4 = this;
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.lang.String r0 = r0.getDateMode()
            int r1 = r0.hashCode()
            r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
            r3 = 1
            if (r1 == r2) goto L_0x002f
            r2 = 63133119(0x3c355bf, float:1.1480756E-36)
            if (r1 == r2) goto L_0x0025
            r2 = 1948198421(0x741f2615, float:5.0436255E31)
            if (r1 == r2) goto L_0x001b
            goto L_0x0039
        L_0x001b:
            java.lang.String r1 = "date_mode_month"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0039
            r0 = r3
            goto L_0x003a
        L_0x0025:
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0039
            r0 = 0
            goto L_0x003a
        L_0x002f:
            java.lang.String r1 = "date_mode_day"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0039
            r0 = 2
            goto L_0x003a
        L_0x0039:
            r0 = -1
        L_0x003a:
            if (r0 == 0) goto L_0x0050
            if (r0 == r3) goto L_0x004c
            R r0 = r4.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            boolean r0 = r0.d5()
            if (r0 == 0) goto L_0x0053
            r4.H3()
            goto L_0x0053
        L_0x004c:
            r4.J3()
            goto L_0x0053
        L_0x0050:
            r4.M3()
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailFragment.G3():void");
    }

    private boolean H2(long j10) {
        return b7.b.n0(t2(), j10) || j10 >= t2();
    }

    private void H3() {
        h hVar;
        MaterialDatePicker<Long> materialDatePicker;
        if (this.f36720x) {
            materialDatePicker = MaterialDatePicker.g.d().i(0).n(Long.valueOf(this.f36722z.getSelectDay())).g(new CalendarConstraints.b().e(A2()).b(t2()).d(this.f36722z.getSelectDay()).f(CompositeDateValidator.d(Arrays.asList(new CalendarConstraints.DateValidator[]{DateValidatorPointForward.b(A2()), DateValidatorPointBackward.b(t2())}))).a()).a();
            hVar = new v(this);
        } else {
            materialDatePicker = MaterialDatePicker.g.d().i(0).n(Long.valueOf(this.f36722z.getSelectDay())).g(new CalendarConstraints.b().e(t2()).b(t2()).d(t2()).f(DateValidatorPointBackward.b(t2())).a()).a();
            hVar = new w(this, materialDatePicker);
        }
        materialDatePicker.addOnPositiveButtonClickListener(hVar);
        materialDatePicker.show(getChildFragmentManager(), "MaterialDatePicker");
        if (G0() != null) {
            G0().i(getChildFragmentManager(), materialDatePicker);
        }
    }

    private boolean I2() {
        Calendar q22 = q2();
        q22.setTimeInMillis(this.f36722z.getSelectWeekStart());
        Calendar q23 = q2();
        q23.setTimeInMillis(this.f36722z.getSelectWeekEnd());
        return q22.get(2) == q23.get(2);
    }

    private boolean J2() {
        Calendar z22 = z2();
        return (z22.get(1) == s2() && z22.get(2) == r2()) ? false : true;
    }

    private void J3() {
        if (this.f36720x) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.f.mp_svg_date).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parent_control_month_picker).g(new y(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
        }
    }

    private boolean K2() {
        String dateMode = this.f36722z.getDateMode();
        dateMode.hashCode();
        char c10 = 65535;
        switch (dateMode.hashCode()) {
            case -829265807:
                if (dateMode.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (dateMode.equals(AtHomeInsightsModeFragment.Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (dateMode.equals(AtHomeInsightsModeFragment.Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return pd.a.b(new Date(A2()), new Date(this.f36722z.getSelectDay())) >= 1;
            case 1:
                return pd.a.b(new Date(A2()), new Date(this.f36722z.getSelectWeekStart())) >= 7;
            case 2:
                return L2();
            default:
                return false;
        }
    }

    private void K3() {
        new x2.b(requireContext()).n(H0(((AtHomeProfileInsightsViewModel) this.f36480l).n0())).B(c.k.home_care_upgrade, new u(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private boolean L2() {
        Calendar v22 = v2();
        Calendar z22 = z2();
        return (v22.get(1) == z22.get(1) && v22.get(2) == z22.get(2)) ? false : true;
    }

    private void L3(String str, boolean z10) {
        new x2.b(requireContext()).K(z10 ? str : null).n(z10 ? w2(str, false) : str).B(c.h.parent_control_insights_visit, new u0(this, str)).r(x2(str, false), new v0(this, str)).O();
    }

    @SuppressLint({"RestrictedApi"})
    private void M3() {
        if (this.f36720x) {
            this.A.setTimeInMillis(t2());
            this.A = b7.b.J(this.A, -12);
            MaterialDatePicker a10 = MaterialDatePicker.g.c(new WeekDateSelector()).i(0).n(new n(Long.valueOf(this.f36722z.getSelectWeekStart()), Long.valueOf(this.f36722z.getSelectWeekEnd()))).g(new CalendarConstraints.b().e(this.A.getTimeInMillis()).b(t2()).d(this.f36722z.getSelectWeekStart()).f(CompositeDateValidator.d(Arrays.asList(new CalendarConstraints.DateValidator[]{DateValidatorPointForward.b(A2()), DateValidatorPointBackward.b(t2())}))).a()).a();
            a10.show(getChildFragmentManager(), "MaterialDatePicker");
            a10.addOnPositiveButtonClickListener(new z(this));
            if (G0() != null) {
                G0().i(getChildFragmentManager(), a10);
            }
        }
    }

    private boolean N2() {
        return b7.b.n0(t2(), this.f36722z.getSelectWeekEnd()) || this.f36722z.getSelectWeekEnd() >= t2();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void N3() {
        /*
            r9 = this;
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r9.f36722z
            java.lang.String r0 = r0.getDateMode()
            int r1 = r0.hashCode()
            r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L_0x0030
            r2 = 63133119(0x3c355bf, float:1.1480756E-36)
            if (r1 == r2) goto L_0x0026
            r2 = 1948198421(0x741f2615, float:5.0436255E31)
            if (r1 == r2) goto L_0x001c
            goto L_0x003a
        L_0x001c:
            java.lang.String r1 = "date_mode_month"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003a
            r0 = r4
            goto L_0x003b
        L_0x0026:
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003a
            r0 = r3
            goto L_0x003b
        L_0x0030:
            java.lang.String r1 = "date_mode_day"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003a
            r0 = 2
            goto L_0x003b
        L_0x003a:
            r0 = -1
        L_0x003b:
            if (r0 == 0) goto L_0x00ab
            if (r0 == r4) goto L_0x0099
            java.util.Date r0 = new java.util.Date
            long r1 = r9.A2()
            r0.<init>(r1)
            java.util.Date r1 = new java.util.Date
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r2 = r9.f36722z
            long r5 = r2.getSelectDay()
            r1.<init>(r5)
            long r0 = pd.a.b(r0, r1)
            r5 = 1
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x005f
            r0 = r4
            goto L_0x0060
        L_0x005f:
            r0 = r3
        L_0x0060:
            r9.C3(r0)
            java.util.Date r0 = new java.util.Date
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r9.f36722z
            long r1 = r1.getSelectDay()
            r0.<init>(r1)
            java.util.Date r1 = new java.util.Date
            long r7 = r9.t2()
            r1.<init>(r7)
            long r0 = pd.a.b(r0, r1)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x0080
            r3 = r4
        L_0x0080:
            r9.B3(r3)
            android.content.Context r0 = r9.getContext()
            long r1 = r9.t2()
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r3 = r9.f36722z
            long r3 = r3.getSelectDay()
            java.lang.String r0 = b7.b.o(r0, r1, r3)
            r9.y3(r0)
            goto L_0x00de
        L_0x0099:
            boolean r0 = r9.L2()
            r9.C3(r0)
            boolean r0 = r9.J2()
            r9.B3(r0)
            r9.z3()
            goto L_0x00de
        L_0x00ab:
            java.util.Date r0 = new java.util.Date
            long r1 = r9.A2()
            r0.<init>(r1)
            java.util.Date r1 = new java.util.Date
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r2 = r9.f36722z
            long r5 = r2.getSelectWeekStart()
            r1.<init>(r5)
            long r0 = pd.a.b(r0, r1)
            r5 = 7
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x00ca
            r3 = r4
        L_0x00ca:
            r9.C3(r3)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r9.f36722z
            long r0 = r0.getSelectWeekEnd()
            boolean r0 = r9.H2(r0)
            r0 = r0 ^ r4
            r9.B3(r0)
            r9.A3()
        L_0x00de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailFragment.N3():void");
    }

    private void P3(List<ProfileInsightWebsite> list) {
        if (!this.f36719w) {
            this.f36718v.r(d.d(list, false));
        } else if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
            i2 i2Var = this.f36716t;
            List<ProfileInsightWebsite> d10 = d.d(list, false);
            Boolean bool = Boolean.TRUE;
            i2Var.u(d10, new n(bool, bool));
        } else {
            this.f36717u.G(d.e(list), this.f36721y);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(x1 x1Var, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsDetailFragment", "lambda$handleMonthPicker$18", new Object[]{view}))) {
            this.B = x1Var.f47725c.getSelectedYear();
            this.C = x1Var.f47725c.getSelectedMonth();
            z3();
            B3(J2());
            C3(L2());
            u2();
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsDetailFragment", "lambda$initDetailData$10", new Object[]{view}))) {
            ProfileInsightWebsitesBean profileInsightWebsitesBean = (ProfileInsightWebsitesBean) view.getTag();
            L3(profileInsightWebsitesBean.getUrl(), profileInsightWebsitesBean.isRootUrl());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsDetailFragment", "lambda$initDetailData$11", new Object[]{view}))) {
            F3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsDetailFragment", "lambda$initDetailData$9", new Object[]{view}))) {
            L3((String) view.getTag(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2() {
        if (this.f36720x || (AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode()) && ((AtHomeProfileInsightsViewModel) this.f36480l).e5() && pd.a.b(new Date(this.f36722z.getSelectDay()), new Date()) < 6)) {
            w3();
            u2();
            return;
        }
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2() {
        v3();
        u2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsDetailFragment", "lambda$initView$2", new Object[]{view}))) {
            G3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y2() {
        return getString(c.h.mp_hs_parent_control_insights_select_date_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.Y);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.Z);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36478j);
        List<String> z02 = this.f36479k.z0();
        if (z02 != null) {
            z02.remove(str);
        }
        aVar.e1(z02);
        if (this.f36479k.x0() == null) {
            aVar.c1(Collections.singletonList(str));
        } else {
            List<String> x02 = this.f36479k.x0();
            x02.add(str);
            aVar.c1(x02);
        }
        r3(aVar);
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(String str, DialogInterface dialogInterface, int i10) {
        if (O2()) {
            dialogInterface.dismiss();
            return;
        }
        if (this.f36479k.z0() != null) {
            List<String> z02 = this.f36479k.z0();
            if (z02.contains(str)) {
                s3(str, false);
                com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            } else if (z02.size() >= ((AtHomeProfileInsightsViewModel) this.f36480l).k()) {
                com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.family_care_website_msg_over, Integer.valueOf(((AtHomeProfileInsightsViewModel) this.f36480l).k())));
                return;
            }
        }
        s3(str, true);
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(Long l10) {
        this.f36722z.setSelectDay(l10.longValue());
        y3(b7.b.o(getContext(), t2(), this.f36722z.getSelectDay()));
        boolean z10 = true;
        B3(pd.a.b(new Date(this.f36722z.getSelectDay()), new Date(t2())) >= 1);
        if (pd.a.b(new Date(A2()), new Date(this.f36722z.getSelectDay())) < 1) {
            z10 = false;
        }
        C3(z10);
        u2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(MaterialDatePicker materialDatePicker, Long l10) {
        if (pd.a.b(new Date(l10.longValue()), new Date()) <= 6 && ((AtHomeProfileInsightsViewModel) this.f36480l).e5()) {
            this.f36722z.setSelectDay(l10.longValue());
            y3(b7.b.o(getContext(), t2(), this.f36722z.getSelectDay()));
            boolean z10 = true;
            B3(pd.a.b(new Date(this.f36722z.getSelectDay()), new Date(t2())) >= 1);
            if (pd.a.b(new Date(A2()), new Date(this.f36722z.getSelectDay())) < 1) {
                z10 = false;
            }
            C3(z10);
            u2();
        } else if (materialDatePicker.getSelection() != null && ((Long) materialDatePicker.getSelection()).longValue() < t2()) {
            K3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view, TPModalBottomSheet tPModalBottomSheet) {
        E2(x1.a(view), tPModalBottomSheet);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(TPModalBottomSheet tPModalBottomSheet, View view) {
        view.post(new x(this, view, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(DialogInterface dialogInterface, int i10) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_DATE_PICK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(getContext(), String.format("https://%s", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(String str, DialogInterface dialogInterface, int i10) {
        if (O2()) {
            dialogInterface.dismiss();
        } else {
            u3(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(n nVar) {
        this.f36722z.setSelectWeekStart(((Long) nVar.f9452a).longValue());
        this.f36722z.setSelectWeekEnd(((Long) nVar.f9453b).longValue());
        A3();
        boolean z10 = true;
        B3(!H2(this.f36722z.getSelectWeekEnd()));
        if (pd.a.b(new Date(A2()), new Date(this.f36722z.getSelectWeekStart())) < 7) {
            z10 = false;
        }
        C3(z10);
        u2();
    }

    private int r2() {
        return B2().get(2);
    }

    private int s2() {
        return B2().get(1);
    }

    public static AtHomeInsightsDetailFragment t3(InsightsDateBean insightsDateBean, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(AtHomeInsightsDetailTabActivity.f36726x1, z10);
        AtHomeInsightsDetailFragment atHomeInsightsDetailFragment = new AtHomeInsightsDetailFragment();
        atHomeInsightsDetailFragment.setArguments(bundle);
        return atHomeInsightsDetailFragment;
    }

    /* access modifiers changed from: private */
    public void u3(String str) {
        if (this.f36479k.z0() != null && this.f36479k.z0().contains(str)) {
            E3(str);
        } else if (this.f36479k.x0() == null || this.f36479k.x0().contains(str) || this.f36479k.x0().size() < ((AtHomeProfileInsightsViewModel) this.f36480l).i()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36478j);
            aVar.c1(C2(str));
            r3(aVar);
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.family_care_website_msg_over, Integer.valueOf(((AtHomeProfileInsightsViewModel) this.f36480l).i())));
        }
    }

    private Calendar v2() {
        int i10;
        int s22 = s2();
        int i11 = B2().get(2) + 1;
        if (i11 == 12) {
            i10 = 1;
        } else {
            i10 = i11 + 1;
            s22--;
        }
        Calendar q22 = q2();
        q22.set(1, s22);
        q22.set(2, i10 - 1);
        return q22;
    }

    private void v3() {
        C3(true);
        String dateMode = this.f36722z.getDateMode();
        dateMode.hashCode();
        char c10 = 65535;
        switch (dateMode.hashCode()) {
            case -829265807:
                if (dateMode.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (dateMode.equals(AtHomeInsightsModeFragment.Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (dateMode.equals(AtHomeInsightsModeFragment.Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.A.setTimeInMillis(this.f36722z.getSelectDay());
                this.f36722z.setSelectDay(b7.b.I(this.A, 1).getTimeInMillis());
                break;
            case 1:
                this.A.setTimeInMillis(this.f36722z.getSelectWeekStart());
                this.f36722z.setSelectWeekStart(b7.b.I(this.A, 7).getTimeInMillis());
                this.f36722z.setSelectWeekEnd(b7.b.I(this.A, 13).getTimeInMillis());
                break;
            case 2:
                int i10 = this.C;
                if (i10 >= 12) {
                    if (i10 == 12) {
                        this.C = 1;
                        this.B++;
                        break;
                    }
                } else {
                    this.C = i10 + 1;
                    break;
                }
                break;
        }
        N3();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w3() {
        /*
            r4 = this;
            r0 = 1
            r4.B3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r4.f36722z
            java.lang.String r1 = r1.getDateMode()
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = -1
            switch(r2) {
                case -829265807: goto L_0x002d;
                case 63133119: goto L_0x0022;
                case 1948198421: goto L_0x0017;
                default: goto L_0x0015;
            }
        L_0x0015:
            r1 = r3
            goto L_0x0037
        L_0x0017:
            java.lang.String r2 = "date_mode_month"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0020
            goto L_0x0015
        L_0x0020:
            r1 = 2
            goto L_0x0037
        L_0x0022:
            java.lang.String r2 = "date_mode_week"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x002b
            goto L_0x0015
        L_0x002b:
            r1 = r0
            goto L_0x0037
        L_0x002d:
            java.lang.String r2 = "date_mode_day"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0036
            goto L_0x0015
        L_0x0036:
            r1 = 0
        L_0x0037:
            switch(r1) {
                case 0: goto L_0x007a;
                case 1: goto L_0x004f;
                case 2: goto L_0x003b;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x0094
        L_0x003b:
            int r1 = r4.C
            if (r1 != r0) goto L_0x0049
            r1 = 12
            r4.C = r1
            int r1 = r4.B
            int r1 = r1 - r0
            r4.B = r1
            goto L_0x0094
        L_0x0049:
            if (r1 <= r0) goto L_0x0094
            int r1 = r1 - r0
            r4.C = r1
            goto L_0x0094
        L_0x004f:
            java.util.Calendar r0 = r4.A
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r4.f36722z
            long r1 = r1.getSelectWeekStart()
            r0.setTimeInMillis(r1)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.util.Calendar r1 = r4.A
            r2 = -7
            java.util.Calendar r1 = b7.b.I(r1, r2)
            long r1 = r1.getTimeInMillis()
            r0.setSelectWeekStart(r1)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.util.Calendar r1 = r4.A
            java.util.Calendar r1 = b7.b.I(r1, r3)
            long r1 = r1.getTimeInMillis()
            r0.setSelectWeekEnd(r1)
            goto L_0x0094
        L_0x007a:
            java.util.Calendar r0 = r4.A
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r4.f36722z
            long r1 = r1.getSelectDay()
            r0.setTimeInMillis(r1)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.util.Calendar r1 = r4.A
            java.util.Calendar r1 = b7.b.I(r1, r3)
            long r1 = r1.getTimeInMillis()
            r0.setSelectDay(r1)
        L_0x0094:
            r4.N3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailFragment.w3():void");
    }

    private void y3(String str) {
        ((s) this.f28066b).f47582p.setTitle(str);
    }

    private void z3() {
        String format;
        Calendar z22 = z2();
        if (z22.get(2) != r2() || !M2(new Date(z22.getTimeInMillis()))) {
            format = new SimpleDateFormat(z22.get(1) == s2() ? "MMMM" : "MMM, yyyy", Locale.getDefault()).format(new Date(this.B - 1900, this.C - 1, 1));
        } else {
            format = getString(c.k.m6_monthly_report_this_month);
        }
        y3(format);
    }

    /* access modifiers changed from: protected */
    public Calendar B2() {
        Calendar q22 = q2();
        q22.setTimeInMillis(t2());
        return q22;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        int i10 = 8;
        ((s) this.f28066b).f47582p.setVisibility((this.f36720x || AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) ? 0 : 8);
        MaterialDivider materialDivider = ((s) this.f28066b).f47568b;
        if (!this.f36720x && !AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            i10 = 0;
        }
        materialDivider.setVisibility(i10);
        N3();
        C3(K2());
        G2();
        ((s) this.f28066b).f47582p.setStartActionListener(new q0(this));
        ((s) this.f28066b).f47582p.setEndActionListener(new r0(this));
        D3();
        ((s) this.f28066b).f47582p.setTitleListener(new s0(this));
        g.g(((s) this.f28066b).f47588v).t();
        g.g(((s) this.f28066b).f47587u).g();
        g.g(((s) this.f28066b).f47582p.getTitleView()).h(new t0(this)).g();
    }

    /* access modifiers changed from: protected */
    public void D2() {
        if (this.f36719w) {
            c2 c2Var = this.f36717u;
            if (c2Var != null) {
                c2Var.C(this.f36479k.x0());
            }
            i2 i2Var = this.f36716t;
            if (i2Var != null) {
                i2Var.r(this.f36479k.x0());
                return;
            }
            return;
        }
        t1 t1Var = this.f36718v;
        if (t1Var != null) {
            t1Var.o(this.f36479k.z0());
        }
    }

    /* access modifiers changed from: protected */
    public void F2(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f36479k = ((AtHomeProfileInsightsViewModel) this.f36480l).c0(this.f36478j);
            com.tplink.design.dialog.b.u(requireContext(), Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
            D2();
            return;
        }
        com.tplink.design.dialog.b.k(requireContext(), Integer.valueOf(c.k.common_failed), (CharSequence) null);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileInsightsViewModel) this.f36480l).G4().j(getViewLifecycleOwner(), new a0(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).Y4().j(getViewLifecycleOwner(), new b0(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).P4().j(getViewLifecycleOwner(), new c0(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).a0().j(getViewLifecycleOwner(), new d0(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).H2().j(this, new d0(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).c2().j(this, new d0(this));
    }

    /* access modifiers changed from: protected */
    public void G2() {
        if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
            this.f36716t = new i2();
        } else {
            c2 c2Var = new c2();
            this.f36717u = c2Var;
            c2Var.setHasStableIds(true);
        }
        this.f36718v = new t1();
        ((s) this.f28066b).f47591y.setVisibility(0);
        SpannableString r10 = com.tplink.apps.extensions.spannable.a.H().r(requireContext(), c.h.mp_hs_parent_control_homecare_unlock_insights, getString(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling), true, B0(16842907), B0(b.c.textColorLinkVariant), new t(this));
        if (this.f36719w) {
            ((s) this.f28066b).f47591y.setAdapter(((AtHomeProfileInsightsViewModel) this.f36480l).C0() ? this.f36716t : this.f36717u);
            if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
                i2 i2Var = this.f36716t;
                ArrayList arrayList = new ArrayList();
                Boolean bool = Boolean.TRUE;
                i2Var.u(arrayList, new n(bool, bool));
                this.f36716t.t(r10);
                this.f36716t.s(new e0(this));
            } else {
                this.f36717u.G(new ArrayList(), this.f36721y);
                this.f36717u.D(new o0(this));
                this.f36717u.F(new a());
            }
        } else {
            if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
                this.f36718v.q(r10);
            }
            ((s) this.f28066b).f47591y.setAdapter(this.f36718v);
            this.f36718v.r(new ArrayList());
            this.f36718v.p(new p0(this));
        }
        if (g.q(((s) this.f28066b).f47591y.getContext())) {
            ((s) this.f28066b).f47591y.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
    }

    /* access modifiers changed from: protected */
    public void I3(boolean z10, boolean z11) {
        ((s) this.f28066b).f47569c.setBlankLabel(c.h.parent_control_insight_no_history);
        ((s) this.f28066b).f47569c.setBlankImage(c.j.mp_ill_list_empty);
        int i10 = 8;
        ((s) this.f28066b).f47569c.setVisibility((z10 || z11) ? 0 : 8);
        ((s) this.f28066b).f47569c.setLoading(z10);
        RecyclerView recyclerView = ((s) this.f28066b).f47591y;
        if (!z10 && !z11) {
            i10 = 0;
        }
        recyclerView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public boolean M2(Date date) {
        this.A.setTime(date);
        return this.A.get(1) == s2();
    }

    /* access modifiers changed from: protected */
    public boolean O2() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void O3(ProfileInsights profileInsights, String str) {
        if (profileInsights == null) {
            if (this.f36720x || str.equals(AtHomeInsightsModeFragment.X)) {
                I3(false, true);
                return;
            }
            I3(false, false);
            C1();
        } else if (!str.equals(this.f36722z.getDateMode())) {
            C1();
        } else {
            List<ProfileInsightWebsite> visitWebsiteList = this.f36719w ? profileInsights.getVisitWebsiteList() : profileInsights.getFilterWebsiteList();
            if (visitWebsiteList == null || visitWebsiteList.isEmpty()) {
                I3(false, true);
                return;
            }
            I3(false, false);
            P3(visitWebsiteList);
            D2();
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        x3();
        u2();
        D3();
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    /* renamed from: p2 */
    public s q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return s.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Calendar q2() {
        return Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    }

    /* access modifiers changed from: protected */
    public void r3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ((AtHomeProfileInsightsViewModel) this.f36480l).n(aVar);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36722z.merge((InsightsDateBean) arguments.getSerializable(AtHomeInsightsDetailTabActivity.f36725v1));
            this.f36719w = arguments.getBoolean(AtHomeInsightsDetailTabActivity.f36726x1);
            this.B = this.f36722z.getYear();
            this.C = this.f36722z.getMonth();
        }
        if (this.f36722z == null) {
            z1();
        }
        this.f36720x = ((AtHomeProfileInsightsViewModel) this.f36480l).m();
        Calendar q22 = q2();
        this.A = q22;
        q22.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
    }

    /* access modifiers changed from: protected */
    public void s3(String str, boolean z10) {
        if (z10) {
            ((AtHomeProfileInsightsViewModel) this.f36480l).S1(this.f36478j, str);
        } else {
            ((AtHomeProfileInsightsViewModel) this.f36480l).M3(this.f36478j, str);
        }
    }

    /* access modifiers changed from: protected */
    public long t2() {
        return MaterialDatePicker.todayInUtcMilliseconds();
    }

    /* access modifiers changed from: protected */
    public void u2() {
        String dateMode = this.f36722z.getDateMode();
        dateMode.hashCode();
        char c10 = 65535;
        switch (dateMode.hashCode()) {
            case -829265807:
                if (dateMode.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (dateMode.equals(AtHomeInsightsModeFragment.Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (dateMode.equals(AtHomeInsightsModeFragment.Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((AtHomeProfileInsightsViewModel) this.f36480l).F4(this.f36478j, new Date(this.f36722z.getSelectDay()), this.f36720x);
                return;
            case 1:
                if (this.f36720x) {
                    ((AtHomeProfileInsightsViewModel) this.f36480l).W4(this.f36478j, new Date(this.f36722z.getSelectWeekStart()), new Date(this.f36722z.getSelectWeekEnd()));
                    return;
                } else if (((AtHomeProfileInsightsViewModel) this.f36480l).f5()) {
                    ((AtHomeProfileInsightsViewModel) this.f36480l).X4(this.f36478j);
                    return;
                } else {
                    return;
                }
            case 2:
                if (this.f36720x) {
                    ((AtHomeProfileInsightsViewModel) this.f36480l).O4(this.f36478j, new Date(this.B - 1900, this.C - 1, 1), new Date(this.B - 1900, this.C - 1, y2()));
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> v1() {
        return AtHomeProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public a1 w1() {
        return getActivity() != null ? requireActivity() : super.w1();
    }

    /* access modifiers changed from: protected */
    public String w2(String str, boolean z10) {
        return getString((!z10 ? this.f36479k.x0() == null || !this.f36479k.x0().contains(str) : this.f36479k.z0() != null && this.f36479k.z0().contains(str)) ? c.h.parent_control_insights_block_websites_tips : c.h.parent_control_insights_approve_websites_tips);
    }

    /* access modifiers changed from: protected */
    public int x2(String str, boolean z10) {
        return O2() ? c.k.common_cancel : z10 ? (this.f36479k.z0() == null || !this.f36479k.z0().contains(str)) ? c.h.parent_control_insights_approve_website : c.h.parent_control_insights_block_websites : (this.f36479k.x0() == null || !this.f36479k.x0().contains(str)) ? c.h.parent_control_insights_block_websites : c.h.parent_control_insights_approve_website;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        ProfileInsights K4 = ((AtHomeProfileInsightsViewModel) this.f36480l).K4(this.f36722z.getDateMode());
        if (K4 != null) {
            O3(K4, this.f36722z.getDateMode());
        } else if (this.f36720x || AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            I3(true, false);
        }
    }

    /* access modifiers changed from: protected */
    public int y2() {
        Calendar q22 = q2();
        q22.clear();
        q22.set(5, 1);
        q22.set(2, this.C - 1);
        q22.set(1, this.B);
        return q22.getActualMaximum(5);
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        if (getActivity() == null) {
            return true;
        }
        getActivity().finish();
        return true;
    }

    /* access modifiers changed from: protected */
    public Calendar z2() {
        Calendar q22 = q2();
        q22.set(1, this.B);
        q22.set(2, this.C - 1);
        q22.set(5, 1);
        return q22;
    }
}
