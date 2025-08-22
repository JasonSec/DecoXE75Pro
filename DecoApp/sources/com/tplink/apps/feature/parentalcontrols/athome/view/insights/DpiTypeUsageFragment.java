package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.h;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.widget.TPBarChartTimeUsedMarkerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.f1;
import g8.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import pb.b;

@AndroidEntryPoint
public class DpiTypeUsageFragment extends g4 {
    public static final String Q = "app_category_bean";
    /* access modifiers changed from: private */
    public f1 H;
    private String I = "";
    private boolean J = true;
    private ProfileInsightDpiUsedApp K;
    private ProfileInsightDpiUsedAppCategory L;
    private com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b M = new com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b();
    private sb.c P;

    class a implements com.github.mikephil.charting.listener.c {
        a() {
        }

        public void a(Entry entry, com.github.mikephil.charting.highlight.d dVar) {
            long selectDay = DpiTypeUsageFragment.this.f36722z.getSelectDay();
            if (AtHomeInsightsModeFragment.Y.equals(DpiTypeUsageFragment.this.f36722z.getDateMode())) {
                selectDay = b7.b.t0(DpiTypeUsageFragment.this.f36722z.getSelectWeekStart());
            } else if (AtHomeInsightsModeFragment.Z.equals(DpiTypeUsageFragment.this.f36722z.getDateMode())) {
                selectDay = DpiTypeUsageFragment.this.z2().getTimeInMillis();
            }
            TPBarChartTimeUsedMarkerView tPBarChartTimeUsedMarkerView = new TPBarChartTimeUsedMarkerView(DpiTypeUsageFragment.this.getContext(), DpiTypeUsageFragment.this.f36722z.getDateMode(), selectDay, false, DpiTypeUsageFragment.this.G0());
            tPBarChartTimeUsedMarkerView.setChartView(DpiTypeUsageFragment.this.H.f47266j);
            BarChart barChart = DpiTypeUsageFragment.this.H.f47266j;
            if (entry.d() <= 0.0f) {
                tPBarChartTimeUsedMarkerView = null;
            }
            barChart.setMarker(tPBarChartTimeUsedMarkerView);
            DpiTypeUsageFragment.this.H.f47268l.setVisibility(entry.d() > 0.0f ? 8 : 0);
        }

        public void b() {
            DpiTypeUsageFragment.this.H.f47266j.setMarker((com.github.mikephil.charting.components.d) null);
            DpiTypeUsageFragment.this.H.f47268l.setVisibility(0);
        }
    }

    class b extends h {
        b() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003e  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String h(float r5) {
            /*
                r4 = this;
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.this
                com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r0.f36722z
                java.lang.String r0 = r0.getDateMode()
                int r1 = r0.hashCode()
                r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
                r3 = 1
                if (r1 == r2) goto L_0x0031
                r2 = 63133119(0x3c355bf, float:1.1480756E-36)
                if (r1 == r2) goto L_0x0027
                r2 = 1948198421(0x741f2615, float:5.0436255E31)
                if (r1 == r2) goto L_0x001d
                goto L_0x003b
            L_0x001d:
                java.lang.String r1 = "date_mode_month"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x003b
                r0 = r3
                goto L_0x003c
            L_0x0027:
                java.lang.String r1 = "date_mode_week"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x003b
                r0 = 0
                goto L_0x003c
            L_0x0031:
                java.lang.String r1 = "date_mode_day"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x003b
                r0 = 2
                goto L_0x003c
            L_0x003b:
                r0 = -1
            L_0x003c:
                if (r0 == 0) goto L_0x0064
                java.lang.String r1 = ""
                if (r0 == r3) goto L_0x0052
                r0 = 1103101952(0x41c00000, float:24.0)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 == 0) goto L_0x0051
                r0 = 1114636288(0x42700000, float:60.0)
                float r5 = r5 * r0
                int r5 = (int) r5
                java.lang.String r5 = b7.b.y(r5)
                return r5
            L_0x0051:
                return r1
            L_0x0052:
                r0 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 + r0
                int r5 = (int) r5
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.this
                int r0 = r0.y2()
                if (r5 <= r0) goto L_0x005f
                goto L_0x0063
            L_0x005f:
                java.lang.String r1 = java.lang.String.valueOf(r5)
            L_0x0063:
                return r1
            L_0x0064:
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.this
                android.content.Context r0 = r0.requireContext()
                int r5 = (int) r5
                java.lang.String r5 = b7.b.i0(r0, r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.b.h(float):java.lang.String");
        }
    }

    class c extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f36766c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f36767d;

        c(float f10, float f11) {
            this.f36766c = f10;
            this.f36767d = f11;
        }

        public String h(float f10) {
            StringBuilder sb2;
            String str;
            if (f10 >= this.f36766c) {
                sb2 = new StringBuilder();
                str = "60";
            } else if (f10 >= this.f36767d) {
                sb2 = new StringBuilder();
                str = "30";
            } else {
                sb2 = new StringBuilder();
                str = "0";
            }
            sb2.append(str);
            sb2.append(DpiTypeUsageFragment.this.getString(c.k.smart_time_picker_min));
            return sb2.toString();
        }
    }

    class d extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f36769c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f36770d;

        d(float f10, float f11) {
            this.f36769c = f10;
            this.f36770d = f11;
        }

        public String h(float f10) {
            StringBuilder sb2;
            String str;
            if (f10 >= this.f36769c) {
                sb2 = new StringBuilder();
                str = "24";
            } else if (f10 >= this.f36770d) {
                sb2 = new StringBuilder();
                str = "12";
            } else {
                sb2 = new StringBuilder();
                str = "0";
            }
            sb2.append(str);
            sb2.append(DpiTypeUsageFragment.this.getString(c.k.common_time_hour));
            return sb2.toString();
        }
    }

    public static DpiTypeUsageFragment A4(InsightsDateBean insightsDateBean, String str, ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putSerializable(Q, profileInsightDpiUsedAppCategory);
        bundle.putBoolean(DpiDateModeSelectActivity.M4, false);
        DpiTypeUsageFragment dpiTypeUsageFragment = new DpiTypeUsageFragment();
        dpiTypeUsageFragment.setArguments(bundle);
        return dpiTypeUsageFragment;
    }

    private void C4() {
        int i10 = 8;
        if (o4()) {
            this.H.f47258b.setVisibility(8);
            this.H.f47261e.setVisibility(8);
            return;
        }
        boolean l42 = l4();
        boolean m42 = m4();
        this.H.f47258b.setTitleText(l42 ? c.h.family_care_owner_blocked : c.k.common_block);
        this.H.f47258b.setClickable(!l42);
        this.H.f47258b.getTitle().setEnabled(!l42);
        TPSingleLineItemView tPSingleLineItemView = this.H.f47261e;
        boolean z10 = false;
        if (!l42 && !m42) {
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
        TPSingleLineItemView tPSingleLineItemView2 = this.H.f47258b;
        if (!l42 && !m42) {
            z10 = true;
        }
        tPSingleLineItemView2.K(z10);
    }

    private void D4() {
        this.H.f47266j.setOnChartValueSelectedListener(new a());
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void E4(int r5, long r6) {
        /*
            r4 = this;
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.lang.String r0 = r0.getDateMode()
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x001e
            boolean r0 = r4.N2()
            if (r0 == 0) goto L_0x001b
            int r0 = r4.g4()
        L_0x0018:
            int r0 = r5 / r0
            goto L_0x005d
        L_0x001b:
            int r0 = r5 / 7
            goto L_0x005d
        L_0x001e:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.f36722z
            java.lang.String r0 = r0.getDateMode()
            java.lang.String r1 = "date_mode_month"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x005c
            java.util.Calendar r0 = r4.z2()
            r1 = 2
            int r0 = r0.get(r1)
            java.util.Calendar r2 = b7.b.K()
            int r1 = r2.get(r1)
            if (r0 != r1) goto L_0x0057
            java.util.Date r0 = new java.util.Date
            java.util.Calendar r1 = r4.z2()
            long r1 = r1.getTimeInMillis()
            r0.<init>(r1)
            boolean r0 = r4.M2(r0)
            if (r0 == 0) goto L_0x0057
            int r0 = r4.f4()
            goto L_0x0018
        L_0x0057:
            int r0 = r4.y2()
            goto L_0x0018
        L_0x005c:
            r0 = r5
        L_0x005d:
            g8.f1 r1 = r4.H
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47262f
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r2 = r4.f36722z
            java.lang.String r2 = r2.getDateMode()
            java.lang.String r3 = "date_mode_day"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0072
            r2 = 8
            goto L_0x0073
        L_0x0072:
            r2 = 0
        L_0x0073:
            r1.setVisibility(r2)
            g8.f1 r1 = r4.H
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47262f
            android.content.Context r2 = r4.requireContext()
            java.lang.String r2 = b7.b.b0(r2, r5)
            r1.setContentText((java.lang.String) r2)
            g8.f1 r1 = r4.H
            android.widget.TextView r1 = r1.f47268l
            android.content.Context r2 = r4.requireContext()
            java.lang.String r2 = b7.b.b0(r2, r0)
            r1.setText(r2)
            android.content.Context r1 = r4.requireContext()
            java.lang.String r0 = b7.b.c0(r1, r0)
            g8.f1 r1 = r4.H
            android.widget.TextView r1 = r1.f47268l
            r1.setContentDescription(r0)
            g8.f1 r0 = r4.H
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47264h
            android.content.Context r1 = r4.requireContext()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = com.tplink.apps.design.resource.FlowUnitUtils.e(r1, r6)
            r0.setContentText((java.lang.String) r6)
            g8.f1 r6 = r4.H
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f47262f
            com.tplink.design.util.accessibility.d r6 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.w3 r7 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.w3
            r7.<init>(r4, r5)
            r6.r(r7)
            g8.f1 r5 = r4.H
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f47264h
            com.tplink.design.util.accessibility.d r5 = com.tplink.design.util.accessibility.g.g(r5)
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.n3 r6 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.n3
            r6.<init>(r4)
            r5.r(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.E4(int, long):void");
    }

    private void F4() {
        ImageView startIcon = this.H.f47265i.getStartIcon();
        if (this.J && this.K != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) startIcon.getLayoutParams();
            bVar.width = com.tplink.libtputility.platform.a.b(requireContext(), 32.0f);
            bVar.height = com.tplink.libtputility.platform.a.b(requireContext(), 32.0f);
            startIcon.setLayoutParams(bVar);
            com.bumptech.glide.request.h Y0 = com.bumptech.glide.request.h.Y0(new h0(requireContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
            String h22 = ((AtHomeProfileInsightsViewModel) this.f36480l).h2(this.K.getAppId());
            int i10 = c.g.ic_app_sample;
            this.H.f47265i.getStartIcon().setVisibility(0);
            ((k) ((k) ((this.K.getAppId() == null || "0".equals(this.K.getAppId())) ? com.bumptech.glide.c.E(requireContext()).p(Integer.valueOf(c.C0330c.svg_category_generic)) : com.bumptech.glide.c.E(requireContext()).r(h22)).B0(i10)).z(i10)).a(Y0).u1(startIcon);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0031, code lost:
        r0 = r5.L;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G4() {
        /*
            r5 = this;
            boolean r0 = r5.J
            if (r0 == 0) goto L_0x002d
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp r0 = r5.K
            if (r0 == 0) goto L_0x002d
            java.lang.String r0 = r0.getAppName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x002d
            R r0 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp r1 = r5.K
            java.lang.String r1 = r1.getAppId()
            java.lang.String r0 = r0.j2(r1)
            boolean r1 = xd.b.i(r0)
            if (r1 == 0) goto L_0x0048
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp r0 = r5.K
            java.lang.String r0 = r0.getAppName()
            goto L_0x0048
        L_0x002d:
            boolean r0 = r5.J
            if (r0 != 0) goto L_0x0046
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory r0 = r5.L
            if (r0 == 0) goto L_0x0046
            java.lang.String r0 = r0.getCategoryName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0046
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory r0 = r5.L
            java.lang.String r0 = r0.getCategoryName()
            goto L_0x0048
        L_0x0046:
            java.lang.String r0 = ""
        L_0x0048:
            x2.b r1 = new x2.b
            android.content.Context r2 = r5.requireContext()
            r1.<init>(r2)
            int r2 = com.tplink.apps.design.c.k.network_client_block_confirm
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r0
            java.lang.String r0 = r5.getString(r2, r3)
            x2.b r0 = r1.K(r0)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_dpi_block_content
            x2.b r0 = r0.m(r1)
            int r1 = com.tplink.apps.design.c.k.common_cancel
            r2 = 0
            x2.b r0 = r0.r(r1, r2)
            int r1 = com.tplink.apps.design.c.k.common_block
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.t3 r2 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.t3
            r2.<init>(r5)
            x2.b r0 = r0.B(r1, r2)
            r0.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.G4():void");
    }

    /* access modifiers changed from: private */
    public void I4(ProfileDpiAppUsages profileDpiAppUsages) {
        if (profileDpiAppUsages == null) {
            G2();
            return;
        }
        this.H.f47264h.setContentText(FlowUnitUtils.e(requireContext(), Long.valueOf(profileDpiAppUsages.getTotalTraffic())));
        E4(profileDpiAppUsages.getTotalElapsedTime(), profileDpiAppUsages.getTotalTraffic());
        D4();
        H4(profileDpiAppUsages.getElapsedTimeList(), this.H.f47266j);
    }

    private void c4() {
        String str;
        List<String> list;
        ProfileDpiFilterCategory S = this.f36479k.S();
        if (S == null) {
            S = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
        }
        if (S.getCategoryList() == null) {
            S.setCategoryList(new ArrayList());
        }
        if (S.getAppList() == null) {
            S.setAppList(new ArrayList());
        }
        ProfileDpiFilterCategory profileDpiFilterCategory = new ProfileDpiFilterCategory(new ArrayList(S.getCategoryList()), new ArrayList(S.getAppList()));
        if (this.J) {
            if (profileDpiFilterCategory.getAppList() == null) {
                profileDpiFilterCategory.setAppList(new ArrayList());
            }
            list = profileDpiFilterCategory.getAppList();
            str = this.K.getAppId();
        } else {
            if (profileDpiFilterCategory.getCategoryList() == null) {
                profileDpiFilterCategory.setCategoryList(new ArrayList());
            }
            list = profileDpiFilterCategory.getCategoryList();
            str = this.L.getCategoryId();
        }
        list.add(str);
        this.H.f47258b.setClickable(false);
        this.H.f47258b.getActionLoading().setVisibility(0);
        this.H.f47258b.setAlpha(0.5f);
        this.H.f47261e.setClickable(false);
        this.H.f47261e.setAlpha(0.5f);
        ((AtHomeProfileInsightsViewModel) this.f36480l).G3(this.f36478j, profileDpiFilterCategory);
    }

    private void d4() {
        List list;
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule();
        if (this.J) {
            profileDpiAppLimitRule.setAppList(Collections.singletonList(this.K.getAppId()));
            list = new ArrayList();
        } else {
            profileDpiAppLimitRule.setAppList(new ArrayList());
            list = Collections.singletonList(this.L.getCategoryId());
        }
        profileDpiAppLimitRule.setCategoryList(list);
        profileDpiAppLimitRule.setEnable(Boolean.TRUE);
        DpiTimeLimitsFragment c42 = DpiTimeLimitsFragment.c4(profileDpiAppLimitRule, this.f36478j, true);
        c42.d4(new r3(this, c42));
        c42.show(getChildFragmentManager(), DpiTimeLimitsFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void j4(com.tplink.apps.feature.parentalcontrols.athome.bean.a aVar) {
        if (aVar != null) {
            this.H.f47258b.setAlpha(1.0f);
            this.H.f47258b.getActionLoading().setVisibility(8);
            this.H.f47261e.setAlpha(1.0f);
            this.H.f47261e.setClickable(true);
            if (aVar.c()) {
                this.H.f47258b.getTitle().setEnabled(false);
                this.H.f47261e.setVisibility(8);
                this.H.f47258b.K(false);
                this.H.f47258b.setTitleText(c.h.family_care_owner_blocked);
                com.tplink.design.dialog.b.t(requireContext(), Integer.valueOf(c.k.common_succeeded));
                return;
            }
            this.H.f47258b.setClickable(true);
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.h.parent_control_dpi_common_failed), ((s) this.f28066b).getRoot());
        }
    }

    private boolean l4() {
        ProfileDpiFilterCategory S;
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = this.f36479k;
        if (aVar == null || (S = aVar.S()) == null) {
            return false;
        }
        if (S.getAppList() == null) {
            S.setAppList(new ArrayList());
        }
        if (S.getCategoryList() == null) {
            S.setCategoryList(new ArrayList());
        }
        return p4(S.getCategoryList(), S.getAppList());
    }

    private boolean m4() {
        e R;
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = this.f36479k;
        if (!(aVar == null || (R = aVar.R()) == null || R.f() == null)) {
            for (ProfileDpiAppLimitRule next : R.f()) {
                if (next != null && p4(next.getCategoryList(), next.getAppList())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean o4() {
        return this.J ? ((AtHomeProfileInsightsViewModel) this.f36480l).M2(this.K.getAppId()) : ((AtHomeProfileInsightsViewModel) this.f36480l).S2(this.L.getCategoryId());
    }

    private boolean p4(List<String> list, List<String> list2) {
        if (this.J) {
            ProfileInsightDpiUsedApp profileInsightDpiUsedApp = this.K;
            if (profileInsightDpiUsedApp == null) {
                return false;
            }
            if (list2 != null && list2.contains(profileInsightDpiUsedApp.getAppId())) {
                return true;
            }
            for (String s22 : list) {
                CategoryAndAppBean s23 = ((AtHomeProfileInsightsViewModel) this.f36480l).s2(s22);
                if (s23 != null && s23.getAppIdList() != null && s23.getAppIdList().contains(this.K.getAppId())) {
                    return true;
                }
            }
            return false;
        }
        ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory = this.L;
        if (profileInsightDpiUsedAppCategory == null) {
            return false;
        }
        return list != null && list.contains(profileInsightDpiUsedAppCategory.getCategoryId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(DpiTimeLimitsFragment dpiTimeLimitsFragment, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.H.f47261e.setVisibility(8);
        this.H.f47258b.K(false);
        g7.b J0 = J0();
        Objects.requireNonNull(dpiTimeLimitsFragment);
        J0.postDelayed(new s3(dpiTimeLimitsFragment), 2000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view) {
        x1("");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.P == null) {
            this.P = new sb.c();
        }
        if (!this.P.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiTypeUsageFragment", "lambda$initDetailData$1", new Object[]{view}))) {
            G4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.P == null) {
            this.P = new sb.c();
        }
        if (!this.P.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiTypeUsageFragment", "lambda$initDetailData$2", new Object[]{view}))) {
            d4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v4() {
        String str;
        if (this.H.f47268l.getContentDescription() != null) {
            str = getString(c.h.mp_hs_parent_control_online_time) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.H.f47268l.getContentDescription().toString();
        } else {
            str = "";
        }
        if (this.H.f47260d.getVisibility() != 0) {
            return str;
        }
        return g.s(this.H.f47260d.getText().toString(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w4(int i10) {
        return g.s(this.H.f47262f.getTitle().getText().toString(), b7.b.c0(requireContext(), i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x4() {
        return g.s(this.H.f47264h.getTitle().getText().toString(), FlowUnitUtils.r(requireContext(), this.H.f47264h.getContent().getText().toString()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(DialogInterface dialogInterface, int i10) {
        c4();
    }

    public static DpiTypeUsageFragment z4(InsightsDateBean insightsDateBean, String str, ProfileInsightDpiUsedApp profileInsightDpiUsedApp) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putSerializable(Q, profileInsightDpiUsedApp);
        bundle.putBoolean(DpiDateModeSelectActivity.M4, true);
        DpiTypeUsageFragment dpiTypeUsageFragment = new DpiTypeUsageFragment();
        dpiTypeUsageFragment.setArguments(bundle);
        return dpiTypeUsageFragment;
    }

    /* access modifiers changed from: protected */
    public void B4(List<Integer> list, BarChart barChart) {
        float f10;
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.r0(3, true);
        float f11 = 1.0f;
        axisLeft.c0(1.0f);
        if (n4(list)) {
            f10 = 0.5f;
        } else if (AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            f11 = 60.0f;
            axisLeft.c0(60.0f);
            f10 = 30.0f;
        } else {
            f11 = 1440.0f;
            axisLeft.c0(1440.0f);
            f10 = 720.0f;
        }
        axisLeft.u0(AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode()) ? new c(f11, f10) : new d(f11, f10));
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileInsightsViewModel) this.f36480l).I4().j(this, new u3(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).z2().j(this, new v3(this));
    }

    /* access modifiers changed from: protected */
    public void G2() {
        int i10 = 0;
        if (!((AtHomeProfileInsightsViewModel) this.f36480l).m()) {
            ((s) this.f28066b).f47585s.getRoot().setVisibility(8);
            ((s) this.f28066b).f47582p.setVisibility(8);
            ((s) this.f28066b).f47584r.setVisibility(0);
            ((s) this.f28066b).f47584r.setCompoundDrawablesRelativeWithIntrinsicBounds(0, c.g.mp_hs_ill_parent_control_homecare_guide_empty, 0, 0);
            ((s) this.f28066b).f47584r.setText(com.tplink.apps.extensions.spannable.a.H().r(requireContext(), c.h.mp_hs_parent_control_homecare_unlock_insights, H0(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling), true, B0(16842907), B0(b.c.textColorLinkVariant), new m3(this)));
            ((s) this.f28066b).f47584r.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
            return;
        }
        T t10 = this.f28066b;
        this.H = ((s) t10).f47585s;
        ((s) t10).f47585s.getRoot().setVisibility(0);
        ((s) this.f28066b).f47581o.setVisibility(8);
        ((s) this.f28066b).f47591y.setVisibility(8);
        ((s) this.f28066b).f47569c.setVisibility(8);
        ((s) this.f28066b).f47584r.setVisibility(8);
        this.H.f47265i.setTitleText(this.I);
        if (this.J) {
            if (this.K.getAppId() == null || "0".equals(this.K.getAppId())) {
                TPTwoLineItemView tPTwoLineItemView = this.H.f47265i;
                int i11 = c.k.homecare_network_scanner_name_generic;
                tPTwoLineItemView.setTitleText(i11);
                this.H.f47265i.setContentText(i11);
            } else {
                this.H.f47265i.setContentText(((AtHomeProfileInsightsViewModel) this.f36480l).m2(this.K.getAppId()));
            }
            this.H.f47263g.getTitle().setText(c.h.parent_control_insights_app_info);
        } else {
            this.H.f47265i.setVisibility(8);
            this.H.f47263g.setVisibility(8);
        }
        this.H.f47262f.setVisibility(AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode()) ? 8 : 0);
        E4(0, 0);
        k4(this.H.f47266j);
        TextView textView = this.H.f47260d;
        if (AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.H.f47264h.setTitleText(AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode()) ? c.h.parent_control_insights_traffic_usage : c.h.parent_control_insights_total_traffic_usage);
        this.H.f47258b.setOnClickListener(new o3(this));
        this.H.f47261e.setOnClickListener(new p3(this));
        F4();
        C4();
        g.g(this.H.f47263g).t();
        g.g(this.H.f47259c).r(new q3(this));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005a, code lost:
        r3 = r3 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0088, code lost:
        i4(r1, r3);
        r9 = e4(r1);
        B4(r1, r2);
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0097, code lost:
        if (r4 >= r1.size()) goto L_0x00b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0099, code lost:
        r5 = r1.get(r4).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a3, code lost:
        if (r4 <= r3) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a5, code lost:
        if (r5 == 0) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a7, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a8, code lost:
        r10.add(new com.github.mikephil.charting.data.BarEntry(((float) r4) + 0.5f, (float) r5));
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b8, code lost:
        r1 = new com.github.mikephil.charting.data.b(r10, com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta.ANDROID);
        r1.a2(255);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ce, code lost:
        if (com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.X.equals(r0.f36722z.getDateMode()) == false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d0, code lost:
        com.tplink.apps.design.chart.f.c(requireContext(), r1, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage, G0());
        r17 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00e0, code lost:
        r17 = r9;
        com.tplink.apps.design.chart.f.d(requireContext(), r1, r10, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_Common, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage, r9, G0());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f6, code lost:
        r3 = new com.github.mikephil.charting.data.a(r1);
        r3.J(false);
        com.tplink.apps.design.chart.f.e(requireContext(), r3, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarData);
        r3.K(true);
        r3.T(0.7f);
        r1 = r20.getAxisLeft();
        r1.U();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0125, code lost:
        if (com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.X.equals(r0.f36722z.getDateMode()) != false) goto L_0x015f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0127, code lost:
        r5 = r17;
        r4 = new com.github.mikephil.charting.components.LimitLine((float) r5, "avg");
        r4.z(1.0f);
        r6 = getResources();
        r7 = pb.b.e.tpds_color_text_color_primary;
        r4.y(r6.getColor(r7));
        r4.h(getResources().getColor(r7));
        r4.x(com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP);
        r4.n(5.0f, 3.0f, 0.0f);
        r1.m(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x015f, code lost:
        r5 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0161, code lost:
        r2.setData(r3);
        r20.invalidate();
        r0.M.k(r5);
        r0.M.l(r10);
        r0.M.m(r0.f36722z.getDateMode());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0186, code lost:
        if (com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.Y.equals(r0.f36722z.getDateMode()) == false) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0188, code lost:
        r1 = r0.M;
        r3 = b7.b.t0(r0.f36722z.getSelectWeekStart());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0194, code lost:
        r1.n(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01a2, code lost:
        if (com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.Z.equals(r0.f36722z.getDateMode()) == false) goto L_0x01af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01a4, code lost:
        r1 = r0.M;
        r3 = z2().getTimeInMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01af, code lost:
        r0.M.i(requireContext(), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01b8, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H4(java.util.List<java.lang.Integer> r19, com.tplink.apps.design.chart.BarChart r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            if (r1 != 0) goto L_0x000d
            java.util.List r1 = r18.h4()
            goto L_0x0013
        L_0x000d:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            r1 = r3
        L_0x0013:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r3 = r0.f36722z
            java.lang.String r3 = r3.getDateMode()
            r3.hashCode()
            int r4 = r3.hashCode()
            java.lang.String r11 = "date_mode_month"
            java.lang.String r12 = "date_mode_week"
            java.lang.String r13 = "date_mode_day"
            r14 = 0
            r15 = 1
            r5 = -1
            switch(r4) {
                case -829265807: goto L_0x0044;
                case 63133119: goto L_0x003b;
                case 1948198421: goto L_0x0032;
                default: goto L_0x0031;
            }
        L_0x0031:
            goto L_0x004c
        L_0x0032:
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L_0x0039
            goto L_0x004c
        L_0x0039:
            r5 = 2
            goto L_0x004c
        L_0x003b:
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x0042
            goto L_0x004c
        L_0x0042:
            r5 = r15
            goto L_0x004c
        L_0x0044:
            boolean r3 = r3.equals(r13)
            if (r3 != 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r5 = r14
        L_0x004c:
            switch(r5) {
                case 0: goto L_0x0067;
                case 1: goto L_0x005c;
                case 2: goto L_0x0050;
                default: goto L_0x004f;
            }
        L_0x004f:
            goto L_0x0086
        L_0x0050:
            boolean r3 = r18.q4()
            if (r3 == 0) goto L_0x0086
            int r3 = r18.f4()
        L_0x005a:
            int r3 = r3 - r15
            goto L_0x0088
        L_0x005c:
            boolean r3 = r18.N2()
            if (r3 == 0) goto L_0x0086
            int r3 = r18.g4()
            goto L_0x005a
        L_0x0067:
            java.util.Date r3 = new java.util.Date
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r4 = r0.f36722z
            long r4 = r4.getSelectDay()
            r3.<init>(r4)
            boolean r3 = pd.a.z(r3)
            if (r3 == 0) goto L_0x0086
            java.sql.Timestamp r3 = new java.sql.Timestamp
            long r4 = java.lang.System.currentTimeMillis()
            r3.<init>(r4)
            int r3 = b7.b.R(r3)
            goto L_0x0088
        L_0x0086:
            r3 = 99
        L_0x0088:
            r0.i4(r1, r3)
            int r9 = r0.e4(r1)
            r0.B4(r1, r2)
            r4 = r14
        L_0x0093:
            int r5 = r1.size()
            if (r4 >= r5) goto L_0x00b8
            java.lang.Object r5 = r1.get(r4)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r4 <= r3) goto L_0x00a8
            if (r5 == 0) goto L_0x00a8
            r5 = r14
        L_0x00a8:
            com.github.mikephil.charting.data.BarEntry r6 = new com.github.mikephil.charting.data.BarEntry
            float r7 = (float) r4
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r8
            float r5 = (float) r5
            r6.<init>((float) r7, (float) r5)
            r10.add(r6)
            int r4 = r4 + 1
            goto L_0x0093
        L_0x00b8:
            com.github.mikephil.charting.data.b r1 = new com.github.mikephil.charting.data.b
            java.lang.String r3 = "1"
            r1.<init>(r10, r3)
            r3 = 255(0xff, float:3.57E-43)
            r1.a2(r3)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r3 = r0.f36722z
            java.lang.String r3 = r3.getDateMode()
            boolean r3 = r13.equals(r3)
            if (r3 == 0) goto L_0x00e0
            android.content.Context r3 = r18.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage
            com.tplink.apps.architecture.lifecycle.a$e r5 = r18.G0()
            com.tplink.apps.design.chart.f.c(r3, r1, r4, r5)
            r17 = r9
            goto L_0x00f6
        L_0x00e0:
            android.content.Context r3 = r18.requireContext()
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_Common
            int r7 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage
            com.tplink.apps.architecture.lifecycle.a$e r16 = r18.G0()
            r4 = r1
            r5 = r10
            r8 = r9
            r17 = r9
            r9 = r16
            com.tplink.apps.design.chart.f.d(r3, r4, r5, r6, r7, r8, r9)
        L_0x00f6:
            com.github.mikephil.charting.data.a r3 = new com.github.mikephil.charting.data.a
            m2.a[] r4 = new m2.a[r15]
            r4[r14] = r1
            r3.<init>((m2.a[]) r4)
            r3.J(r14)
            android.content.Context r1 = r18.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarData
            com.tplink.apps.design.chart.f.e(r1, r3, r4)
            r3.K(r15)
            r1 = 1060320051(0x3f333333, float:0.7)
            r3.T(r1)
            com.github.mikephil.charting.components.YAxis r1 = r20.getAxisLeft()
            r1.U()
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r4 = r0.f36722z
            java.lang.String r4 = r4.getDateMode()
            boolean r4 = r13.equals(r4)
            if (r4 != 0) goto L_0x015f
            com.github.mikephil.charting.components.LimitLine r4 = new com.github.mikephil.charting.components.LimitLine
            r5 = r17
            float r6 = (float) r5
            java.lang.String r7 = "avg"
            r4.<init>(r6, r7)
            r6 = 1065353216(0x3f800000, float:1.0)
            r4.z(r6)
            android.content.res.Resources r6 = r18.getResources()
            int r7 = pb.b.e.tpds_color_text_color_primary
            int r6 = r6.getColor(r7)
            r4.y(r6)
            android.content.res.Resources r6 = r18.getResources()
            int r6 = r6.getColor(r7)
            r4.h(r6)
            com.github.mikephil.charting.components.LimitLine$LimitLabelPosition r6 = com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP
            r4.x(r6)
            r6 = 1077936128(0x40400000, float:3.0)
            r7 = 0
            r8 = 1084227584(0x40a00000, float:5.0)
            r4.n(r8, r6, r7)
            r1.m(r4)
            goto L_0x0161
        L_0x015f:
            r5 = r17
        L_0x0161:
            r2.setData(r3)
            r20.invalidate()
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            r1.k(r5)
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            r1.l(r10)
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r3 = r0.f36722z
            java.lang.String r3 = r3.getDateMode()
            r1.m(r3)
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r0.f36722z
            java.lang.String r1 = r1.getDateMode()
            boolean r1 = r12.equals(r1)
            if (r1 == 0) goto L_0x0198
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r3 = r0.f36722z
            long r3 = r3.getSelectWeekStart()
            long r3 = b7.b.t0(r3)
        L_0x0194:
            r1.n(r3)
            goto L_0x01af
        L_0x0198:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r0.f36722z
            java.lang.String r1 = r1.getDateMode()
            boolean r1 = r11.equals(r1)
            if (r1 == 0) goto L_0x01af
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            java.util.Calendar r3 = r18.z2()
            long r3 = r3.getTimeInMillis()
            goto L_0x0194
        L_0x01af:
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r1 = r0.M
            android.content.Context r3 = r18.requireContext()
            r1.i(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.H4(java.util.List, com.tplink.apps.design.chart.BarChart):void");
    }

    /* access modifiers changed from: protected */
    public boolean N2() {
        this.A.setTimeInMillis(this.f36722z.getSelectWeekEnd());
        return pd.a.y(this.A) || this.f36722z.getSelectWeekEnd() >= System.currentTimeMillis();
    }

    /* access modifiers changed from: protected */
    public int e4(List<Integer> list) {
        if (list.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        for (Integer intValue : list) {
            int intValue2 = intValue.intValue();
            if (intValue2 < 0) {
                intValue2 = 0;
            } else if (intValue2 > 0) {
                i10++;
            }
            i11 += intValue2;
        }
        if (i10 == 0) {
            return 0;
        }
        return Math.round(((float) i11) / ((float) i10));
    }

    /* access modifiers changed from: protected */
    public int f4() {
        this.A.setTime(new Date());
        return b7.b.S(new Date(this.A.getTimeInMillis()));
    }

    /* access modifiers changed from: protected */
    public int g4() {
        this.A.setTime(new Date());
        return b7.b.T(new Date(this.A.getTimeInMillis()));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.Integer> h4() {
        /*
            r5 = this;
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r5.f36722z
            java.lang.String r0 = r0.getDateMode()
            int r1 = r0.hashCode()
            r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
            r3 = 1
            r4 = 0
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
            r0 = r3
            goto L_0x003b
        L_0x0026:
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003a
            r0 = r4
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
            if (r0 == 0) goto L_0x0061
            if (r0 == r3) goto L_0x004f
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 24
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        L_0x004f:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.y2()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        L_0x0061:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 7
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.h4():java.util.List");
    }

    /* access modifiers changed from: protected */
    public void i4(List<Integer> list, int i10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).intValue() < 0 || i11 > i10) {
                list.set(i11, 0);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k4(BarChart barChart) {
        barChart.getLegend().g(false);
        barChart.setTouchEnabled(true);
        barChart.setDragEnabled(true);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        barChart.setViewPortOffsets(com.tplink.apps.design.chart.g.e(120.0f), com.tplink.apps.design.chart.g.e(140.0f), com.tplink.apps.design.chart.g.e(50.0f), com.tplink.apps.design.chart.g.e(55.0f));
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.P0(0.1f);
        axisLeft.h0(true);
        axisLeft.e0(0.0f);
        axisLeft.g0(false);
        Resources resources = getResources();
        int i10 = c.b.parental_control_barchart_text_color;
        axisLeft.h(resources.getColor(i10));
        Resources resources2 = getResources();
        int i11 = c.b.parental_control_barchart_y_grid_color;
        axisLeft.n0(resources2.getColor(i11));
        YAxis axisRight = barChart.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r(com.tplink.apps.design.chart.g.e(4.0f), com.tplink.apps.design.chart.g.e(4.0f), 0.0f);
        xAxis.p0(1.0f);
        xAxis.l0(50.0f);
        xAxis.m0(true);
        xAxis.a0(1.0f);
        xAxis.r0(AtHomeInsightsModeFragment.Y.equals(this.f36722z.getDateMode()) ? 7 : 5, true);
        xAxis.h(getResources().getColor(i10));
        xAxis.n0(getResources().getColor(c.b.parental_control_barchart_x_grid_color));
        xAxis.Y(getResources().getColor(i11));
        xAxis.u0(new b());
        barChart.h(500);
        j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        jVar.r(com.github.mikephil.charting.utils.k.e(2.0f));
        barChart.setRenderer(jVar);
        H4(h4(), barChart);
    }

    /* access modifiers changed from: protected */
    public boolean n4(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            for (Integer intValue : list) {
                if (intValue.intValue() > 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean q4() {
        Calendar z22 = z2();
        return z22.get(2) == b7.b.K().get(2) && M2(new Date(z22.getTimeInMillis()));
    }

    /* access modifiers changed from: protected */
    public void s1() {
        String str;
        super.s1();
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean(DpiDateModeSelectActivity.M4);
            this.J = z10;
            Serializable serializable = arguments.getSerializable(Q);
            if (z10) {
                ProfileInsightDpiUsedApp profileInsightDpiUsedApp = (ProfileInsightDpiUsedApp) serializable;
                this.K = profileInsightDpiUsedApp;
                if (profileInsightDpiUsedApp != null) {
                    str = ((AtHomeProfileInsightsViewModel) this.f36480l).j2(profileInsightDpiUsedApp.getAppId());
                    if (xd.b.i(str)) {
                        str = this.K.getAppName();
                    }
                } else {
                    return;
                }
            } else {
                ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory = (ProfileInsightDpiUsedAppCategory) serializable;
                this.L = profileInsightDpiUsedAppCategory;
                if (profileInsightDpiUsedAppCategory != null) {
                    str = profileInsightDpiUsedAppCategory.getCategoryName();
                } else {
                    return;
                }
            }
            this.I = str;
        }
    }

    /* access modifiers changed from: protected */
    public void u2() {
        Integer num;
        Integer num2;
        if (((AtHomeProfileInsightsViewModel) this.f36480l).m()) {
            if (this.J) {
                try {
                    num2 = this.K.getAppId() != null ? Integer.valueOf(Integer.parseInt(this.K.getAppId())) : null;
                    num = null;
                } catch (Exception unused) {
                    num2 = null;
                    num = null;
                }
            } else {
                num = this.L.getCategoryId() != null ? Integer.valueOf(Integer.parseInt(this.L.getCategoryId())) : null;
                num2 = null;
            }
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
                    ((AtHomeProfileInsightsViewModel) this.f36480l).E4(this.f36478j, num2, num, new Date(this.f36722z.getSelectDay()));
                    return;
                case 1:
                    ((AtHomeProfileInsightsViewModel) this.f36480l).a5(this.f36478j, num2, num, new Date(this.f36722z.getSelectWeekStart()), new Date(this.f36722z.getSelectWeekEnd()));
                    return;
                case 2:
                    ((AtHomeProfileInsightsViewModel) this.f36480l).R4(this.f36478j, num2, num, new Date(this.B - 1900, this.C - 1, 1), new Date(this.B - 1900, this.C - 1, y2()));
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void x3() {
        I3(false, false);
    }
}
