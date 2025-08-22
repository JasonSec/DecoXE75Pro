package com.tplink.apps.feature.report.view;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.apps.data.report.model.DpiProfileReportBean;
import com.tplink.apps.data.report.model.DpiReportAppInfo;
import com.tplink.apps.data.report.model.FamilyCareProfileBean;
import com.tplink.apps.data.report.model.FamilyCareRankingBean;
import com.tplink.apps.data.report.model.FlowBean;
import com.tplink.apps.data.report.model.ParentControlReportBean;
import com.tplink.apps.data.report.model.SpentTimeBean;
import com.tplink.apps.data.report.model.SpentTimeSlotBean;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.report.adapter.h;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.widget.BarChartMarkerView;
import com.tplink.apps.feature.report.widget.a;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m8.e;
import pb.b;
import sb.c;
import sb.d;

public class HomeCareReportParentControlDpiFragment extends HomeCareReportParentControlsFragment {
    private h C;
    private c D;

    private DpiProfileReportBean D3(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (DpiProfileReportBean next : this.f38847o.X()) {
            if (str.equals(next.getProfileId())) {
                return next;
            }
        }
        return null;
    }

    private void E3(boolean z10) {
        if (!((!((e) this.f28066b).f48696b.f48812y.isSelected()) ^ z10)) {
            ((e) this.f28066b).f48696b.f48812y.setSelected(z10);
            ((e) this.f28066b).f48696b.f48811x.setSelected(!z10);
            h3();
        }
    }

    private void F3() {
        g.g(((e) this.f28066b).f48696b.f48812y).r(new k0(this)).f(new q0(this));
        g.g(((e) this.f28066b).f48696b.f48811x).r(new r0(this)).f(new s0(this));
        g.g(((e) this.f28066b).f48696b.f48809v).r(new t0(this)).f(new u0(this));
        g.g(((e) this.f28066b).f48696b.f48808u).r(new v0(this)).f(new w0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean G3() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48811x.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3() {
        return g.s(getString(c.h.sub_page_iot_switch_usage_time), getString(c.h.mp_report_position_of_total, 1, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean I3() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48809v.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J3() {
        return g.s(getString(c.h.homecare_report_rank_flow), getString(c.h.mp_report_position_of_total, 2, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlDpiFragment", "lambda$initOwnerAnalysisLayout$3", new Object[]{view}))) {
            W3(false, D3(this.f38851s));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean K3() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48808u.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L3() {
        return g.s(getString(c.h.sub_page_iot_switch_usage_time), getString(c.h.mp_report_position_of_total, 1, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean M3() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48812y.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N3() {
        return g.s(getString(c.h.homecare_report_rank_flow), getString(c.h.mp_report_position_of_total, 2, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlDpiFragment", "lambda$initOwnerAnalysisLayout$0", new Object[]{view}))) {
            E3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlDpiFragment", "lambda$initOwnerAnalysisLayout$1", new Object[]{view}))) {
            E3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlDpiFragment", "lambda$initOwnerAnalysisLayout$2", new Object[]{view}))) {
            W3(true, D3(this.f38851s));
        }
    }

    private void U3(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            ((e) this.f28066b).f48696b.f48789b.f48841c.setTextColor(ContextCompat.getColor(requireContext(), b.e.tpds_color_primary));
            ((e) this.f28066b).f48696b.f48789b.f48841c.setTextColorResourceHighContrast(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), e7.c.c(requireContext(), b.c.colorPrimary))));
            ((e) this.f28066b).f48696b.f48790c.f48841c.setTextColor(ContextCompat.getColor(requireContext(), c.C0338c.home_care_report_app_category_1));
            ((e) this.f28066b).f48696b.f48790c.f48841c.setTextColorResourceHighContrast(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), e7.c.c(requireContext(), b.c.colorSecondaryVariant))));
            ((e) this.f28066b).f48696b.f48791d.f48841c.setTextColor(ContextCompat.getColor(requireContext(), c.C0338c.home_care_report_app_category_2));
            i10 = 0;
            ((e) this.f28066b).f48696b.f48812y.setVisibility(0);
            ((e) this.f28066b).f48696b.f48811x.setVisibility(0);
            textView = ((e) this.f28066b).f48696b.A;
        } else {
            textView = ((e) this.f28066b).f48696b.A;
            i10 = 8;
        }
        textView.setVisibility(i10);
        ((e) this.f28066b).f48696b.f48809v.setVisibility(i10);
        ((e) this.f28066b).f48696b.f48808u.setVisibility(i10);
        ((e) this.f28066b).f48696b.f48805r.setVisibility(i10);
    }

    private ParentControlReportBean V3(List<DpiProfileReportBean> list) {
        ParentControlReportBean parentControlReportBean = new ParentControlReportBean();
        FamilyCareRankingBean familyCareRankingBean = new FamilyCareRankingBean();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (DpiProfileReportBean next : list) {
            String profileId = next.getProfileId();
            String profileName = next.getProfileName();
            int i10 = 0;
            arrayList.add(new FlowBean(profileId, profileName, next.getTrafficInfo() == null ? 0 : next.getTrafficInfo().getTotalTraffic()));
            if (next.getElapsedTimeInfo() != null) {
                i10 = next.getElapsedTimeInfo().getTotalElapsedTime();
            }
            arrayList2.add(new SpentTimeBean(profileId, profileName, i10));
            FamilyCareProfileBean familyCareProfileBean = new FamilyCareProfileBean();
            familyCareProfileBean.setProfileId(profileId);
            familyCareProfileBean.setProfileName(profileName);
            SpentTimeSlotBean spentTimeSlotBean = new SpentTimeSlotBean();
            spentTimeSlotBean.setWeekdayList(next.getTrafficInfo().getWeekDayList());
            spentTimeSlotBean.setWeekendList(next.getTrafficInfo().getWeekEndList());
            familyCareProfileBean.setSpendTimeSlot(spentTimeSlotBean);
            familyCareProfileBean.setVisitWebsiteList(next.getMostVisitedWebsites());
            familyCareProfileBean.setFilterWebsiteList(next.getMostBlockedWebsites());
            arrayList3.add(familyCareProfileBean);
        }
        familyCareRankingBean.setFlowList(arrayList);
        familyCareRankingBean.setSpendTimeList(arrayList2);
        parentControlReportBean.setRanking(familyCareRankingBean);
        parentControlReportBean.setProfileList(arrayList3);
        return parentControlReportBean;
    }

    private void W3(boolean z10, DpiProfileReportBean dpiProfileReportBean) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean z11 = z10;
        if (dpiProfileReportBean != null) {
            int i10 = c.h.mp_report_ranked_number;
            String string = getString(i10, 1);
            String string2 = getString(i10, 2);
            String string3 = getString(i10, 3);
            String str13 = "";
            ((e) this.f28066b).f48696b.f48789b.f48841c.setText(str13);
            ((e) this.f28066b).f48696b.f48789b.f48840b.setText(str13);
            ((e) this.f28066b).f48696b.f48790c.f48841c.setText(str13);
            ((e) this.f28066b).f48696b.f48790c.f48840b.setText(str13);
            ((e) this.f28066b).f48696b.f48791d.f48841c.setText(str13);
            ((e) this.f28066b).f48696b.f48791d.f48840b.setText(str13);
            ((e) this.f28066b).f48696b.f48809v.setSelected(z11);
            ((e) this.f28066b).f48696b.f48808u.setSelected(!z11);
            ArrayList arrayList = new ArrayList();
            if (z11) {
                if (dpiProfileReportBean.getMostUsedCategoriesByTime() == null || dpiProfileReportBean.getMostUsedCategoriesByTime().isEmpty()) {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(8);
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(8);
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(8);
                } else {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(0);
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(0);
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(0);
                }
                arrayList.addAll(this.f38847o.E(dpiProfileReportBean.getMostUsedCategoriesByTime(), true));
                if (arrayList.isEmpty() || arrayList.get(0) == null) {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(8);
                    str6 = str13;
                    str4 = str6;
                } else {
                    ((e) this.f28066b).f48696b.f48789b.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(0)).getCategoryId())));
                    ((e) this.f28066b).f48696b.f48789b.f48840b.setText(b7.b.q(requireContext(), ((DpiReportAppInfo) arrayList.get(0)).getElapsedTime()));
                    str6 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(0)).getCategoryId())));
                    str4 = b7.b.p(requireContext(), ((DpiReportAppInfo) arrayList.get(0)).getElapsedTime());
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(0);
                }
                if (arrayList.isEmpty() || arrayList.size() <= 1 || arrayList.get(1) == null) {
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(8);
                    str3 = str13;
                    str2 = str3;
                } else {
                    ((e) this.f28066b).f48696b.f48790c.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(1)).getCategoryId())));
                    ((e) this.f28066b).f48696b.f48790c.f48840b.setText(b7.b.q(requireContext(), ((DpiReportAppInfo) arrayList.get(1)).getElapsedTime()));
                    str3 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(1)).getCategoryId())));
                    str2 = b7.b.p(requireContext(), ((DpiReportAppInfo) arrayList.get(1)).getElapsedTime());
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(0);
                }
                if (arrayList.isEmpty() || arrayList.size() <= 2 || arrayList.get(2) == null) {
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(8);
                    str5 = str13;
                } else {
                    ((e) this.f28066b).f48696b.f48791d.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(2)).getCategoryId())));
                    ((e) this.f28066b).f48696b.f48791d.f48840b.setText(b7.b.q(requireContext(), ((DpiReportAppInfo) arrayList.get(2)).getElapsedTime()));
                    str13 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(2)).getCategoryId())));
                    str5 = b7.b.p(requireContext(), ((DpiReportAppInfo) arrayList.get(2)).getElapsedTime());
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(0);
                }
                this.C.m(this.f38847o.D(dpiProfileReportBean.getMostUsedAppsByTime(), true), this.f38847o.I(dpiProfileReportBean.getMostUsedAppsByTime()), this.f38847o.T(dpiProfileReportBean.getMostUsedAppsByTime()), true);
                str = string;
            } else {
                if (dpiProfileReportBean.getMostUsedCategoriesByTraffic() == null || dpiProfileReportBean.getMostUsedCategoriesByTraffic().isEmpty()) {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(8);
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(8);
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(8);
                } else {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(0);
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(0);
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(0);
                }
                arrayList.addAll(this.f38847o.E(dpiProfileReportBean.getMostUsedCategoriesByTraffic(), false));
                if (arrayList.isEmpty() || arrayList.get(0) == null) {
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(8);
                    str12 = str13;
                    str7 = str12;
                } else {
                    ((e) this.f28066b).f48696b.f48789b.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(0)).getCategoryId())));
                    ((e) this.f28066b).f48696b.f48789b.f48840b.setText(requireContext().getString(FlowUnitUtils.f((double) ((DpiReportAppInfo) arrayList.get(0)).getTraffic()), new Object[]{FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(0)).getTraffic())}));
                    str12 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(0)).getCategoryId())));
                    str7 = getString(FlowUnitUtils.a((double) ((DpiReportAppInfo) arrayList.get(0)).getTraffic()), FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(0)).getTraffic()));
                    ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(0);
                }
                if (arrayList.isEmpty() || arrayList.size() <= 1 || arrayList.get(1) == null) {
                    str8 = str7;
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(8);
                    str10 = str13;
                    str11 = str10;
                } else {
                    ((e) this.f28066b).f48696b.f48790c.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(1)).getCategoryId())));
                    str8 = str7;
                    ((e) this.f28066b).f48696b.f48790c.f48840b.setText(requireContext().getString(FlowUnitUtils.f((double) ((DpiReportAppInfo) arrayList.get(1)).getTraffic()), new Object[]{FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(1)).getTraffic())}));
                    String string4 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(1)).getCategoryId())));
                    String string5 = getString(FlowUnitUtils.a((double) ((DpiReportAppInfo) arrayList.get(1)).getTraffic()), FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(1)).getTraffic()));
                    ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(0);
                    str10 = string4;
                    str11 = string5;
                }
                if (arrayList.isEmpty() || arrayList.size() <= 2 || arrayList.get(2) == null) {
                    str = string;
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(8);
                    str9 = str13;
                } else {
                    ((e) this.f28066b).f48696b.f48791d.f48841c.setText(a.d(Integer.valueOf(((DpiReportAppInfo) arrayList.get(2)).getCategoryId())));
                    str = string;
                    ((e) this.f28066b).f48696b.f48791d.f48840b.setText(requireContext().getString(FlowUnitUtils.f((double) ((DpiReportAppInfo) arrayList.get(2)).getTraffic()), new Object[]{FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(2)).getTraffic())}));
                    str13 = getString(a.c(Integer.valueOf(((DpiReportAppInfo) arrayList.get(2)).getCategoryId())));
                    str9 = getString(FlowUnitUtils.a((double) ((DpiReportAppInfo) arrayList.get(2)).getTraffic()), FlowUnitUtils.q((double) ((DpiReportAppInfo) arrayList.get(2)).getTraffic()));
                    ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(0);
                }
                this.C.m(this.f38847o.D(dpiProfileReportBean.getMostUsedAppsByTraffic(), false), this.f38847o.I(dpiProfileReportBean.getMostUsedAppsByTraffic()), this.f38847o.T(dpiProfileReportBean.getMostUsedAppsByTraffic()), false);
                str4 = str8;
                str5 = str9;
            }
            g.g(((e) this.f28066b).f48696b.f48789b.getRoot()).r(new x0(str, str6, str4));
            g.g(((e) this.f28066b).f48696b.f48790c.getRoot()).r(new y0(string2, str3, str2));
            g.g(((e) this.f28066b).f48696b.f48791d.getRoot()).r(new l0(string3, str13, str5));
        }
    }

    /* access modifiers changed from: protected */
    public BarChartMarkerView g2() {
        return new BarChartMarkerView(requireContext(), ((e) this.f28066b).f48696b.f48812y.isSelected());
    }

    /* access modifiers changed from: protected */
    public int i2() {
        return ((e) this.f28066b).f48696b.f48812y.isSelected() ? c.i.Widget_MP_BarDataSet_Secondary : super.i2();
    }

    /* access modifiers changed from: protected */
    public void i3(int i10) {
        super.i3(i10);
        if (i10 >= 0) {
            W3(((e) this.f28066b).f48696b.f48809v.isSelected(), D3(this.f38851s));
        }
    }

    /* access modifiers changed from: protected */
    public List<Integer> j2(FamilyCareProfileBean familyCareProfileBean) {
        DpiProfileReportBean D3 = D3(this.f38851s);
        if (D3 == null) {
            return new ArrayList();
        }
        if (((e) this.f28066b).f48696b.f48812y.isSelected()) {
            return this.f38848p ? D3.getElapsedTimeInfo() == null ? Collections.emptyList() : D3.getElapsedTimeInfo().getWeekDayList() : D3.getElapsedTimeInfo() == null ? Collections.emptyList() : D3.getElapsedTimeInfo().getWeekEndList();
        }
        return this.f38848p ? D3.getTrafficInfo() == null ? Collections.emptyList() : D3.getTrafficInfo().getWeekDayList() : D3.getTrafficInfo() == null ? Collections.emptyList() : D3.getTrafficInfo().getWeekEndList();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.C = new h();
        super.l1(bundle);
        U3(this.f38849q);
        d3(V3(this.f38847o.X()));
        W3(true, D3(this.f38851s));
    }

    /* access modifiers changed from: protected */
    public void n3(boolean z10, FamilyCareProfileBean familyCareProfileBean) {
        super.n3(z10, familyCareProfileBean);
        U3(!z10 && this.f38849q);
    }

    /* access modifiers changed from: protected */
    public void o2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f38849q = arguments.getBoolean(HomeCareReportSubscribeFragment.f38868v, false);
            this.f38850r = arguments.getBoolean(HomeCareReportSubscribeFragment.f38869w, false);
        }
    }

    /* access modifiers changed from: protected */
    public void r2() {
        super.r2();
        ((e) this.f28066b).f48696b.f48812y.setSelected(true);
        ((e) this.f28066b).f48696b.f48811x.setSelected(false);
        ((e) this.f28066b).f48696b.f48805r.setAdapter(this.C);
        ((e) this.f28066b).f48696b.f48812y.setOnClickListener(new m0(this));
        ((e) this.f28066b).f48696b.f48811x.setOnClickListener(new n0(this));
        ((e) this.f28066b).f48696b.f48809v.setOnClickListener(new o0(this));
        ((e) this.f28066b).f48696b.f48808u.setOnClickListener(new p0(this));
        F3();
    }

    /* access modifiers changed from: protected */
    public boolean v2(FamilyCareProfileBean familyCareProfileBean) {
        DpiProfileReportBean D3 = D3(this.f38851s);
        boolean v22 = super.v2(familyCareProfileBean);
        return D3 == null ? v22 : v22 || (D3.getMostUsedCategoriesByTime() != null && !D3.getMostUsedCategoriesByTime().isEmpty()) || ((D3.getMostUsedCategoriesByTraffic() != null && !D3.getMostUsedCategoriesByTraffic().isEmpty()) || ((D3.getMostUsedAppsByTime() != null && !D3.getMostUsedAppsByTime().isEmpty()) || (D3.getMostUsedAppsByTraffic() != null && !D3.getMostUsedAppsByTraffic().isEmpty())));
    }
}
