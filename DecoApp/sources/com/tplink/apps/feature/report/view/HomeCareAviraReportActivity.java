package com.tplink.apps.feature.report.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.apps.design.c;
import com.tplink.apps.design.widget.WeekDateSelector;
import com.tplink.apps.feature.report.bean.analysis.ReportAnalysis;
import com.tplink.apps.feature.report.bean.analysis.VersionBean;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.layout.AppBarStateChangeListener;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import m8.z;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class HomeCareAviraReportActivity extends a<m8.a> implements TabLayout.d {
    public static final String Z = "currentPeriodType";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f38816b1 = "RangeOfDate";
    protected HomecareAviraReportViewModel S;
    protected HomeCareReportSubscribeFragment W;
    protected boolean X;
    private c Y;

    class a extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MonthlyReportResult f38818l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(FragmentActivity fragmentActivity, MonthlyReportResult monthlyReportResult) {
            super(fragmentActivity);
            this.f38818l = monthlyReportResult;
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            HomeCareAviraReportActivity homeCareAviraReportActivity;
            int i11 = 1;
            if (i10 != 0) {
                if (i10 != 1) {
                    homeCareAviraReportActivity = HomeCareAviraReportActivity.this;
                    i11 = 3;
                } else {
                    homeCareAviraReportActivity = HomeCareAviraReportActivity.this;
                    i11 = 2;
                }
            } else if (HomeCareAviraReportActivity.this.S.z0()) {
                homeCareAviraReportActivity = HomeCareAviraReportActivity.this;
                i11 = 0;
            } else {
                homeCareAviraReportActivity = HomeCareAviraReportActivity.this;
            }
            return homeCareAviraReportActivity.R2(i11);
        }

        public int getItemCount() {
            MonthlyReportResult monthlyReportResult;
            if (HomeCareAviraReportActivity.this.S.z0() || (monthlyReportResult = this.f38818l) == null) {
                return 1;
            }
            HomeCareAviraReportActivity homeCareAviraReportActivity = HomeCareAviraReportActivity.this;
            if (homeCareAviraReportActivity.X) {
                return 1;
            }
            return homeCareAviraReportActivity.g3(monthlyReportResult) ? 3 : 2;
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            if (((m8.a) HomeCareAviraReportActivity.this.J).f48683m.D(i10) != null) {
                ((m8.a) HomeCareAviraReportActivity.this.J).f48683m.D(i10).r();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet, View view) {
        view.post(new q(this, view, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(n nVar) {
        this.S.o0().setTimeInMillis(((Long) nVar.f9452a).longValue());
        this.S.Z().setTimeInMillis(((Long) nVar.f9453b).longValue());
        E3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(Boolean bool) {
        boolean z10 = true;
        this.X = bool == null;
        ((m8.a) this.J).f48679i.setVisibility(0);
        ((m8.a) this.J).f48680j.setVisibility(0);
        ((m8.a) this.J).f48673c.setVisibility(0);
        D3();
        if (!this.S.y0() || this.S.x0()) {
            z10 = false;
        }
        if (z10 || this.S.e0() == null) {
            ((m8.a) this.J).f48683m.setVisibility(4);
        } else {
            ((m8.a) this.J).f48683m.setVisibility(0);
        }
        d3(this.S.e0());
        c3(this.S.e0());
    }

    private void F3() {
        int i10;
        Calendar calendar;
        HomecareAviraReportViewModel homecareAviraReportViewModel;
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        if ("weekly".equals(this.S.S())) {
            int O2 = O2();
            if (O2 == 1) {
                this.S.e1(b7.b.I(instance, -7));
            } else {
                this.S.e1(b7.b.I(instance, 1 - O2));
            }
            homecareAviraReportViewModel = this.S;
            calendar = homecareAviraReportViewModel.Z();
            i10 = -6;
        } else {
            this.S.e1(b7.b.I(instance, -N2()));
            homecareAviraReportViewModel = this.S;
            calendar = homecareAviraReportViewModel.Z();
            i10 = 1 - W2(this.S.Z().getTimeInMillis());
        }
        homecareAviraReportViewModel.f1(b7.b.I(calendar, i10));
    }

    private void G3() {
        if ("weekly".equals(this.S.S())) {
            I3();
        } else {
            H3();
        }
    }

    private void H3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.f.mp_svg_date).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.f.sheet_parent_control_month_picker).g(new k(this)).L(B0(), "TPModalBottomSheet");
    }

    @SuppressLint({"RestrictedApi"})
    private void I3() {
        MaterialDatePicker a10 = MaterialDatePicker.g.c(new WeekDateSelector(true)).i(0).n(new n(Long.valueOf(this.S.o0().getTimeInMillis()), Long.valueOf(this.S.Z().getTimeInMillis()))).g(new CalendarConstraints.b().e(U2()).b(MaterialDatePicker.thisMonthInUtcMilliseconds()).d(this.S.o0().getTimeInMillis()).f(CompositeDateValidator.d(Arrays.asList(new CalendarConstraints.DateValidator[]{DateValidatorPointForward.b(U2()), DateValidatorPointBackward.b(Q2())}))).a()).a();
        a10.show(B0(), "MaterialDatePicker");
        a10.addOnPositiveButtonClickListener(new l(this));
        if (F1() != null) {
            F1().i(B0(), a10);
        }
    }

    private void K3(String str) {
        String str2 = "rise";
        if (!str2.equals(str)) {
            if ("nzvdf".equals(str)) {
                str2 = "vnz";
            } else {
                str2 = "tpg";
                if (!str2.equals(str)) {
                    str2 = "homeshield";
                }
            }
        }
        W1("CategoryReport", "ActionEntry", new VersionBean(str2).toString());
    }

    private int N2() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(MaterialDatePicker.todayInUtcMilliseconds()));
        return instance.get(5);
    }

    private int O2() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(MaterialDatePicker.todayInUtcMilliseconds()));
        return instance.get(7);
    }

    private int P2() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        return instance.get(1);
    }

    private long Q2() {
        int O2 = O2();
        int i10 = O2 == 1 ? 7 : O2 - 1;
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        return b7.b.I(instance, -i10).getTimeInMillis();
    }

    /* access modifiers changed from: private */
    public Fragment R2(int i10) {
        Bundle bundle = new Bundle();
        HomecareAviraReportViewModel homecareAviraReportViewModel = this.S;
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38867u, i10 == 0 ? homecareAviraReportViewModel.x0() : homecareAviraReportViewModel.C0());
        HomecareAviraReportViewModel homecareAviraReportViewModel2 = this.S;
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38868v, i10 == 0 ? homecareAviraReportViewModel2.x0() : homecareAviraReportViewModel2.A0());
        bundle.putBoolean(HomeCareReportSubscribeFragment.f38866t, this.X);
        bundle.putInt(HomeCareReportSubscribeFragment.f38870x, i10);
        HomeCareReportSubscribeFragment homeCareReportSubscribeFragment = new HomeCareReportSubscribeFragment();
        this.W = homeCareReportSubscribeFragment;
        homeCareReportSubscribeFragment.setArguments(bundle);
        if (this.S.z0()) {
            this.W.F1(new j(this));
        }
        return this.W;
    }

    private int S2(Calendar calendar, long j10) {
        calendar.setTimeInMillis(j10);
        return calendar.getActualMaximum(5);
    }

    private long T2(Calendar calendar, long j10) {
        calendar.setTimeInMillis(j10);
        return b7.b.I(calendar, S2(calendar, j10) - 1).getTimeInMillis();
    }

    private long U2() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        Calendar J = b7.b.J(instance, -12);
        int i10 = J.get(7);
        if (i10 == 1) {
            J = b7.b.I(J, 1);
        }
        if (i10 > 2) {
            J = b7.b.I(J, 2 - i10);
        }
        return J.getTimeInMillis();
    }

    private int W2(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(j10));
        return instance.get(5);
    }

    private int X2(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(j10));
        return instance.get(2);
    }

    private int Y2(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(j10));
        return instance.get(1);
    }

    private void Z2(z zVar, TPModalBottomSheet tPModalBottomSheet) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        Calendar J = b7.b.J(instance, -12);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
        Calendar J2 = b7.b.J(instance2, -1);
        Calendar instance3 = Calendar.getInstance();
        instance3.setTimeInMillis(b7.b.t0(this.S.o0().getTimeInMillis()));
        zVar.f48852c.setShowDay(false);
        zVar.f48852c.setYearRange(P2() - 1, P2());
        zVar.f48852c.setDateRange(J, J2, WheelView.OverRangeMode.HIDE_ITEM);
        zVar.f48852c.setSelectedDate(instance3);
        zVar.f48852c.setFocusable(false);
        Date date = new Date();
        Date[] dateArr = {date};
        date.setTime(this.S.o0().getTimeInMillis());
        zVar.f48852c.setOnDateSelectedListener(new m(dateArr));
        zVar.f48851b.setOnClickListener(new n(this, dateArr, instance3, tPModalBottomSheet));
    }

    private void a3() {
        K3(this.S.d0());
        b3();
        E3();
        ((m8.a) this.J).f48672b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, @NonNull AppBarStateChangeListener.State state, int i10) {
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                ((m8.a) HomeCareAviraReportActivity.this.J).f48676f.setAlpha(abs);
                ((m8.a) HomeCareAviraReportActivity.this.J).f48680j.setAlpha(1.0f - abs);
            }
        });
        ((m8.a) this.J).f48679i.setOnClickListener(new g(this));
        ((m8.a) this.J).f48680j.setOnClickListener(new h(this));
        ((m8.a) this.J).f48673c.setOnClickListener(new i(this));
    }

    private void b3() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra(f38816b1);
            if (!TextUtils.isEmpty(stringExtra)) {
                getIntent().removeExtra(f38816b1);
                String[] split = stringExtra.split("-");
                if (split.length == 2) {
                    int offset = TimeZone.getDefault().getOffset(System.currentTimeMillis());
                    Calendar instance = Calendar.getInstance();
                    instance.set(Integer.parseInt(split[0].substring(0, 4)), Integer.parseInt(split[0].substring(4, 6)) - 1, Integer.parseInt(split[0].substring(6)), 0, 0, 0);
                    long j10 = (long) offset;
                    instance.setTimeInMillis(instance.getTimeInMillis() + j10);
                    this.S.f1((Calendar) instance.clone());
                    instance.set(Integer.parseInt(split[1].substring(0, 4)), Integer.parseInt(split[1].substring(4, 6)) - 1, Integer.parseInt(split[1].substring(6)), 0, 0, 0);
                    instance.setTimeInMillis(instance.getTimeInMillis() + j10);
                    this.S.e1((Calendar) instance.clone());
                    this.S.d1(e3() ? "monthly" : "weekly");
                    return;
                }
            }
            String stringExtra2 = getIntent().getStringExtra(Z);
            if (stringExtra2 != null) {
                this.S.d1(stringExtra2);
            }
            F3();
        }
    }

    private void c3(MonthlyReportResult monthlyReportResult) {
        ((m8.a) this.J).f48683m.L();
        ((m8.a) this.J).f48683m.t();
        TPTabLayout tPTabLayout = ((m8.a) this.J).f48683m;
        int i10 = c.k.homecare_network_scanner_type_network;
        tPTabLayout.i(V2(i10));
        TPTabLayout tPTabLayout2 = ((m8.a) this.J).f48683m;
        int i11 = c.h.m6_setting_setting_parent_control;
        tPTabLayout2.i(V2(i11));
        if (((m8.a) this.J).f48683m.D(0) != null) {
            ((m8.a) this.J).f48683m.D(0).D(getString(i10));
            T t10 = this.J;
            ((m8.a) t10).f48683m.a0(((m8.a) t10).f48683m.D(0));
        }
        if (((m8.a) this.J).f48683m.D(1) != null) {
            ((m8.a) this.J).f48683m.D(1).D(getString(i11));
            T t11 = this.J;
            ((m8.a) t11).f48683m.a0(((m8.a) t11).f48683m.D(1));
        }
        if (g3(monthlyReportResult)) {
            TPTabLayout tPTabLayout3 = ((m8.a) this.J).f48683m;
            int i12 = c.k.common_smart;
            tPTabLayout3.i(V2(i12));
            if (((m8.a) this.J).f48683m.D(2) != null) {
                ((m8.a) this.J).f48683m.D(2).D(getString(i12));
                T t12 = this.J;
                ((m8.a) t12).f48683m.a0(((m8.a) t12).f48683m.D(2));
            }
        }
        ((m8.a) this.J).f48683m.h(this);
    }

    private void d3(MonthlyReportResult monthlyReportResult) {
        ((m8.a) this.J).f48677g.setAdapter(new a(this, monthlyReportResult));
        ((m8.a) this.J).f48677g.registerOnPageChangeCallback(new b());
    }

    private boolean e3() {
        return (this.S.o0() == null || this.S.Z() == null || this.S.Z().getTimeInMillis() - this.S.o0().getTimeInMillis() <= 604800000) ? false : true;
    }

    private boolean f3(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.4f;
    }

    /* access modifiers changed from: private */
    public boolean g3(MonthlyReportResult monthlyReportResult) {
        return (monthlyReportResult == null || monthlyReportResult.getSmart() == null || (monthlyReportResult.getSmart().getShortcut().getTotalCount() == 0 && monthlyReportResult.getSmart().getAutomation().getTotalCount() == 0)) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(int i10) {
        ((m8.a) this.J).f48683m.N(this);
        if (((m8.a) this.J).f48683m.D(i10) != null) {
            TabLayout.g D = ((m8.a) this.J).f48683m.D(i10);
            Objects.requireNonNull(D);
            D.r();
        }
        ((m8.a) this.J).f48683m.h(this);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i3(Date[] dateArr, int i10, int i11, int i12, Date date) {
        dateArr[0] = date;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(Date[] dateArr, Calendar calendar, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/report/view/HomeCareAviraReportActivity", "lambda$handleMonthPicker$8", new Object[]{view}))) {
            this.S.o0().setTime(dateArr[0]);
            this.S.Z().setTimeInMillis(T2(calendar, this.S.o0().getTimeInMillis()));
            E3();
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/report/view/HomeCareAviraReportActivity", "lambda$initData$1", new Object[]{view}))) {
            G3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/report/view/HomeCareAviraReportActivity", "lambda$initData$2", new Object[]{view}))) {
            G3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        HomecareAviraReportViewModel homecareAviraReportViewModel;
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/report/view/HomeCareAviraReportActivity", "lambda$initData$3", new Object[]{view}))) {
            V1("CategoryReport", ReportAnalysis.ACTION_CLICK_SWITCH);
            String str = "weekly";
            if (str.equals(this.S.S())) {
                homecareAviraReportViewModel = this.S;
                str = "monthly";
            } else {
                homecareAviraReportViewModel = this.S;
            }
            homecareAviraReportViewModel.d1(str);
            F3();
            E3();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n3(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String o3(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String p3(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q3() {
        return getString(c.h.mp_report_activate_to_select_week);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String r3() {
        return getString(c.h.mp_report_activate_to_select_week);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s3() {
        return getString(c.h.mp_report_switch_to_show_monthly_report);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t3() {
        return getString(c.h.mp_report_activate_to_select_month);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u3() {
        return ((m8.a) this.J).f48679i.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v3() {
        return getString(c.h.mp_report_activate_to_select_month);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w3() {
        return ((m8.a) this.J).f48680j.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x3() {
        return getString(c.h.mp_report_switch_to_show_weekly_report);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String y3(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view, TPModalBottomSheet tPModalBottomSheet) {
        Z2(z.a(view), tPModalBottomSheet);
    }

    public void C(TabLayout.g gVar) {
    }

    /* access modifiers changed from: protected */
    public void D3() {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        String str;
        String str2;
        ((m8.a) this.J).f48681k.setText("weekly".equals(this.S.S()) ? c.h.homecare_report_weekly_title : c.h.m6_setting_setting_monthly_report);
        int P2 = P2();
        int Y2 = Y2(this.S.o0().getTimeInMillis());
        int Y22 = Y2(this.S.Z().getTimeInMillis());
        if ("weekly".equals(this.S.S())) {
            String string = getString(c.k.homecare_report_date_with_dash);
            String string2 = getString(c.h.mp_report_date);
            if (Y2 == Y22) {
                if (Y2 == P2) {
                    StringBuilder sb2 = new StringBuilder();
                    Resources resources = getResources();
                    int i10 = c.a.month_short;
                    sb2.append(resources.getStringArray(i10)[X2(this.S.o0().getTimeInMillis())]);
                    sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb2.append(W2(this.S.o0().getTimeInMillis()));
                    str2 = String.format(string, new Object[]{sb2.toString(), getResources().getStringArray(i10)[X2(this.S.Z().getTimeInMillis())] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W2(this.S.Z().getTimeInMillis())});
                    StringBuilder sb3 = new StringBuilder();
                    Resources resources2 = getResources();
                    int i11 = c.a.month_long;
                    sb3.append(resources2.getStringArray(i11)[X2(this.S.o0().getTimeInMillis())]);
                    sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb3.append(W2(this.S.o0().getTimeInMillis()));
                    str = String.format(string2, new Object[]{sb3.toString(), getResources().getStringArray(i11)[X2(this.S.Z().getTimeInMillis())] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W2(this.S.Z().getTimeInMillis())});
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    Resources resources3 = getResources();
                    int i12 = c.a.month_short;
                    sb4.append(resources3.getStringArray(i12)[X2(this.S.o0().getTimeInMillis())]);
                    sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb4.append(W2(this.S.o0().getTimeInMillis()));
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(getResources().getStringArray(i12)[X2(this.S.Z().getTimeInMillis())]);
                    sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb5.append(W2(this.S.Z().getTimeInMillis()));
                    sb5.append(", ");
                    int i13 = P2 - 1;
                    sb5.append(i13);
                    String format = String.format(string, new Object[]{sb4.toString(), sb5.toString()});
                    StringBuilder sb6 = new StringBuilder();
                    Resources resources4 = getResources();
                    int i14 = c.a.month_long;
                    sb6.append(resources4.getStringArray(i14)[X2(this.S.o0().getTimeInMillis())]);
                    sb6.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb6.append(W2(this.S.o0().getTimeInMillis()));
                    String str3 = format;
                    str = String.format(string2, new Object[]{sb6.toString(), getResources().getStringArray(i14)[X2(this.S.Z().getTimeInMillis())] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W2(this.S.Z().getTimeInMillis()) + ", " + i13});
                    str2 = str3;
                }
                ((m8.a) this.J).f48679i.setText(str2);
                ((m8.a) this.J).f48680j.setText(str2);
                g.g(((m8.a) this.J).f48679i).r(new d(str));
                g.g(((m8.a) this.J).f48680j).r(new s(str));
            } else {
                StringBuilder sb7 = new StringBuilder();
                Resources resources5 = getResources();
                int i15 = c.a.month_short;
                sb7.append(resources5.getStringArray(i15)[X2(this.S.o0().getTimeInMillis())]);
                sb7.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb7.append(W2(this.S.o0().getTimeInMillis()));
                sb7.append(", ");
                int i16 = P2 - 1;
                sb7.append(i16);
                String format2 = String.format(string, new Object[]{sb7.toString(), getResources().getStringArray(i15)[X2(this.S.Z().getTimeInMillis())] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W2(this.S.Z().getTimeInMillis()) + ", " + P2});
                StringBuilder sb8 = new StringBuilder();
                Resources resources6 = getResources();
                int i17 = c.a.month_long;
                sb8.append(resources6.getStringArray(i17)[X2(this.S.o0().getTimeInMillis())]);
                sb8.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb8.append(W2(this.S.o0().getTimeInMillis()));
                sb8.append(", ");
                sb8.append(i16);
                String format3 = String.format(string2, new Object[]{sb8.toString(), getResources().getStringArray(i17)[X2(this.S.Z().getTimeInMillis())] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W2(this.S.Z().getTimeInMillis()) + ", " + P2});
                ((m8.a) this.J).f48679i.setText(format2);
                ((m8.a) this.J).f48680j.setText(format2);
                g.g(((m8.a) this.J).f48679i).r(new t(format3));
                g.g(((m8.a) this.J).f48680j).r(new u(format3));
            }
            ((m8.a) this.J).f48673c.setText(c.k.advanced_data_setting_limit_mode_monthly);
            g.g(((m8.a) this.J).f48679i).g().h(new v(this));
            g.g(((m8.a) this.J).f48680j).g().h(new w(this));
            dVar = g.g(((m8.a) this.J).f48673c).g();
            aVar = new x(this);
        } else {
            ((m8.a) this.J).f48673c.setText(c.h.report_weekly);
            if (Y2 == P2) {
                TextView textView = ((m8.a) this.J).f48679i;
                Resources resources7 = getResources();
                int i18 = c.a.month_long;
                textView.setText(resources7.getStringArray(i18)[X2(this.S.o0().getTimeInMillis())]);
                ((m8.a) this.J).f48680j.setText(getResources().getStringArray(i18)[X2(this.S.o0().getTimeInMillis())]);
            } else {
                String str4 = getResources().getStringArray(c.a.month_long)[X2(this.S.o0().getTimeInMillis())] + ", " + (P2 - 1);
                ((m8.a) this.J).f48679i.setText(str4);
                ((m8.a) this.J).f48680j.setText(str4);
            }
            g.g(((m8.a) this.J).f48679i).g().h(new y(this)).r(new e(this));
            g.g(((m8.a) this.J).f48680j).g().h(new f(this)).r(new o(this));
            dVar = g.g(((m8.a) this.J).f48673c).g();
            aVar = new r(this);
        }
        dVar.r(aVar);
    }

    /* access modifiers changed from: protected */
    public void E3() {
        ((m8.a) this.J).f48679i.setVisibility(4);
        ((m8.a) this.J).f48680j.setVisibility(4);
        ((m8.a) this.J).f48673c.setVisibility(4);
        HomecareAviraReportViewModel homecareAviraReportViewModel = this.S;
        homecareAviraReportViewModel.O(this.S.p0() + "-" + this.S.a0());
    }

    /* access modifiers changed from: protected */
    public void J3() {
        this.S.l0().j(this, new p(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: M2 */
    public m8.a t1(@Nullable Bundle bundle) {
        return m8.a.c(getLayoutInflater());
    }

    public void N(TabLayout.g gVar) {
    }

    /* access modifiers changed from: protected */
    public TabLayout.g V2(@StringRes int i10) {
        TabLayout.g I = ((m8.a) this.J).f48683m.I();
        I.u(c.f.layout_report_tab);
        TextView textView = (TextView) I.g().findViewById(c.e.tab_custom);
        if (textView != null) {
            textView.setText(i10);
        }
        return I;
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        GridLayout.LayoutParams layoutParams;
        this.S = (HomecareAviraReportViewModel) new w0(this).a(HomecareAviraReportViewModel.class);
        J3();
        a3();
        g.g(((m8.a) this.J).f48681k).t();
        if (f3(this)) {
            ((m8.a) this.J).f48678h.setColumnCount(1);
            GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) ((m8.a) this.J).f48673c.getLayoutParams();
            layoutParams2.setGravity(16);
            ((m8.a) this.J).f48673c.setLayoutParams(layoutParams2);
            layoutParams = (GridLayout.LayoutParams) ((m8.a) this.J).f48679i.getLayoutParams();
            layoutParams.width = -1;
        } else {
            ((m8.a) this.J).f48678h.setColumnCount(2);
            GridLayout.LayoutParams layoutParams3 = (GridLayout.LayoutParams) ((m8.a) this.J).f48673c.getLayoutParams();
            layoutParams3.setGravity(8388629);
            ((m8.a) this.J).f48673c.setLayoutParams(layoutParams3);
            layoutParams = (GridLayout.LayoutParams) ((m8.a) this.J).f48679i.getLayoutParams();
            layoutParams.width = -2;
        }
        layoutParams.height = -2;
        ((m8.a) this.J).f48679i.setLayoutParams(layoutParams);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.S.D0()) {
            getMenuInflater().inflate(c.i.mp_menu_settings_surface, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.settings) {
            K1(HomecareAviraReportSettingActivity.class);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void q(TabLayout.g gVar) {
        if (this.S.z0()) {
            this.W.D1(gVar.k());
        } else {
            ((m8.a) this.J).f48677g.setCurrentItem(gVar.k());
        }
    }
}
