package com.tplink.tpm5.component.more.report.tm.view;

import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.w0;
import ci.u;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.l;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.chart.i;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityDetailActivity;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.optimization.tm.view.NetworkOptimizationTMActivity;
import com.tplink.tpm5.component.more.report.tm.adapter.o;
import com.tplink.tpm5.component.more.report.tm.bean.MonthlyNetworkBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientFlowBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.DailyClientsBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.DailyFlowBean;
import com.tplink.tpm5.d;
import gk.yd;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class TMNetworkFragment extends BaseFragment<yd> {

    /* renamed from: s  reason: collision with root package name */
    public static final String f64522s = "monthly_network";

    /* renamed from: t  reason: collision with root package name */
    public static final String f64523t = "current_year";

    /* renamed from: u  reason: collision with root package name */
    public static final String f64524u = "current_month";

    /* renamed from: v  reason: collision with root package name */
    private static final int f64525v = 7;

    /* renamed from: l  reason: collision with root package name */
    private MonthlyNetworkBean f64526l;

    /* renamed from: m  reason: collision with root package name */
    private u f64527m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f64528n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f64529o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public ArrayList<Integer> f64530p = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public ArrayList<Integer> f64531q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    private sb.c f64532r;

    class a extends l {
        a() {
        }

        public String h(float f10) {
            return f10 == 0.0f ? "" : String.valueOf((int) f10);
        }
    }

    class b extends l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Calendar f64534a;

        b(Calendar calendar) {
            this.f64534a = calendar;
        }

        public String h(float f10) {
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "M/dd"), Locale.getDefault()).format(jk.a.J(this.f64534a, (int) (((double) f10) + 0.5d)).getTime());
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            Calendar L = jk.a.L();
            L.set(TMNetworkFragment.this.f64528n, TMNetworkFragment.this.f64529o - 1, 1);
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "M/dd"), Locale.US).format(jk.a.J(L, (int) (((double) f10) + 0.5d)).getTime());
        }
    }

    class d implements c.b {
        d() {
        }

        @NonNull
        public String a(int i10) {
            String str = "";
            if (TMNetworkFragment.this.f21616j == null || ((com.github.mikephil.charting.data.a) ((yd) TMNetworkFragment.this.f21616j).f86679e.getData()).m() <= 0) {
                return str;
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) ((yd) TMNetworkFragment.this.f21616j).f86679e.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return str;
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            float o10 = barEntry.o();
            float d10 = barEntry.d();
            if (!TMNetworkFragment.this.f64530p.isEmpty() && TMNetworkFragment.this.f64530p.contains(Integer.valueOf(i10))) {
                str = TMNetworkFragment.this.getString(R.string.report_highest_day);
            }
            if (o10 == 0.5f) {
                return g.s(str, TMNetworkFragment.this.I1(o10, d10), TMNetworkFragment.this.getString(R.string.report_connect_device_barchart_description));
            }
            return g.s(str, TMNetworkFragment.this.I1(o10, d10));
        }
    }

    class e implements i.b {
        e() {
        }

        @NonNull
        public String a(int i10) {
            String str = "";
            if (TMNetworkFragment.this.f21616j == null || ((m) ((yd) TMNetworkFragment.this.f21616j).f86683i.getData()).m() <= 0) {
                return str;
            }
            List N1 = ((LineDataSet) ((m) ((yd) TMNetworkFragment.this.f21616j).f86683i.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return str;
            }
            Entry entry = (Entry) N1.get(i10);
            float o10 = entry.o();
            float d10 = entry.d();
            if (!TMNetworkFragment.this.f64531q.isEmpty() && TMNetworkFragment.this.f64531q.contains(Integer.valueOf(i10))) {
                str = TMNetworkFragment.this.getString(R.string.report_highest_day);
            }
            if (i10 == 0) {
                return g.s(str, TMNetworkFragment.this.M1(o10, d10), TMNetworkFragment.this.getString(R.string.report_traffic_usage_linechart_description));
            }
            return g.s(str, TMNetworkFragment.this.M1(o10, d10));
        }
    }

    private void G1() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((yd) this.f21616j).f86684j.getRoot());
        cVar.L(((yd) this.f21616j).f86684j.f48777g.getId(), 7, ((yd) this.f21616j).f86684j.getRoot().getId(), 7, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.L(((yd) this.f21616j).f86684j.f48777g.getId(), 4, ((yd) this.f21616j).f86684j.f48774d.getId(), 3, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        cVar.L(((yd) this.f21616j).f86684j.f48774d.getId(), 3, ((yd) this.f21616j).f86684j.f48777g.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        cVar.L(((yd) this.f21616j).f86684j.f48774d.getId(), 6, ((yd) this.f21616j).f86684j.f48777g.getId(), 6, 0);
        cVar.L(((yd) this.f21616j).f86684j.f48774d.getId(), 7, ((yd) this.f21616j).f86684j.f48777g.getId(), 7, 0);
        cVar.r(((yd) this.f21616j).f86684j.getRoot());
    }

    private void H1(long j10) {
        double d10 = (double) j10;
        ((yd) this.f21616j).f86700z.setText(com.tplink.tpm5.util.spannable.d.H().k(requireContext(), FlowUnitUtils.f(d10), FlowUnitUtils.r(d10), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 36.0f)));
        g.g(((yd) this.f21616j).f86700z).r(new q(this, j10));
    }

    /* access modifiers changed from: private */
    public String I1(float f10, float f11) {
        String str;
        Calendar L = jk.a.L();
        L.set(this.f64528n, this.f64529o - 1, 1);
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd"), Locale.US).format(jk.a.J(L, (int) (((double) f10) - 0.5d)).getTime());
        if (f11 == 1.0f) {
            str = getString(R.string.report_total_device);
        } else {
            str = getString(R.string.report_total_devices, Integer.valueOf((int) f11));
        }
        return g.s(format, str);
    }

    private void J1() {
        if (!(getArguments() == null || getArguments().getSerializable(f64522s) == null)) {
            this.f64526l = (MonthlyNetworkBean) getArguments().getSerializable(f64522s);
            this.f64528n = getArguments().getInt(f64523t, 0);
            this.f64529o = getArguments().getInt(f64524u, 0);
        }
        if (this.f64526l == null) {
            this.f64526l = new MonthlyNetworkBean();
        }
    }

    private ArrayList<Integer> K1(List<Long> list) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Long l10 = 0L;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (l10.longValue() < list.get(i10).longValue()) {
                l10 = list.get(i10);
            }
        }
        if (l10.longValue() == 0) {
            return arrayList;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (l10.equals(list.get(i11))) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    private ArrayList<Integer> L1(List<Integer> list) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Integer num = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (num.intValue() < list.get(i10).intValue()) {
                num = list.get(i10);
            }
        }
        if (num.intValue() == 0) {
            return arrayList;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (num.equals(list.get(i11))) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public String M1(float f10, float f11) {
        Calendar L = jk.a.L();
        L.set(this.f64528n, this.f64529o - 1, 1);
        return g.s(new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd"), Locale.getDefault()).format(jk.a.J(L, (int) (((double) f10) + 0.5d)).getTime()), getString(R.string.report_traffic_usage, FlowUnitUtils.a(requireContext(), Double.valueOf((double) f11))));
    }

    private List<ClientFlowBean> N1(List<ClientFlowBean> list) {
        Collections.sort(list, new r());
        return list;
    }

    private CharSequence O1(int i10, @ColorRes int i11) {
        return com.tplink.tpm5.util.spannable.d.H().f(requireContext(), i10 == 1 ? R.string.home_care_time_num : R.string.home_care_times_num, String.valueOf(i10), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 30.0f), i11);
    }

    private void P1(BarChart barChart) {
        com.tplink.tpm5.widget.chart.b.b(requireContext(), barChart, 2132018092);
        barChart.getLegend().g(false);
        barChart.getDescription().g(false);
        barChart.setNoDataText(getString(R.string.home_care_no_data));
        barChart.setExtraBottomOffset(10.0f);
        barChart.setDoubleTapToZoomEnabled(false);
        barChart.setPinchZoom(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.h(ContextCompat.getColor(requireContext(), R.color.traffic_x_axis_text_color));
        xAxis.i(12.0f);
        xAxis.f0(true);
        xAxis.r(com.tplink.tpm5.widget.chart.c.e(4.0f), com.tplink.tpm5.widget.chart.c.e(4.0f), 0.0f);
        xAxis.u0(new c());
        com.tplink.tpm5.widget.chart.b.a(requireContext(), xAxis, d.s.Widget_Mesh_BarChart_Axis);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.e0(0.0f);
        axisLeft.T0(20.0f);
        axisLeft.h0(false);
        com.tplink.tpm5.widget.chart.b.a(requireContext(), axisLeft, d.s.Widget_Mesh_BarChart_Axis);
        axisLeft.g(false);
        barChart.getAxisRight().g(false);
        com.tplink.tpm5.widget.chart.d dVar = new com.tplink.tpm5.widget.chart.d(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        dVar.r(com.tplink.tpm5.widget.chart.c.e(8.0f));
        barChart.setRenderer(dVar);
        barChart.setHighlightFullBarEnabled(false);
        barChart.m(500);
    }

    private void Q1() {
        T t10 = this.f21616j;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(((yd) t10).f86679e, (com.tplink.apps.design.chart.a) ((yd) t10).f86679e.getRenderer(), new d());
        ViewCompat.B1(((yd) this.f21616j).f86679e, cVar);
        ((yd) this.f21616j).f86679e.setAccessibilityHelper(cVar);
    }

    private void R1() {
        if (this.f64526l.getDailyClientsBean() == null) {
            this.f64526l.setDailyClientsBean(new DailyClientsBean());
        }
        if (this.f64526l.getDailyClientsBean().getClientCountList() == null || this.f64526l.getDailyClientsBean().getClientCountList().isEmpty()) {
            ((yd) this.f21616j).f86679e.setVisibility(8);
            ((yd) this.f21616j).f86693s.setVisibility(0);
            return;
        }
        ((yd) this.f21616j).f86679e.setVisibility(0);
        ((yd) this.f21616j).f86693s.setVisibility(8);
        P1(((yd) this.f21616j).f86679e);
        ((yd) this.f21616j).f86679e.setDrawValueAboveBar(true);
        List<Integer> clientCountList = this.f64526l.getDailyClientsBean().getClientCountList();
        this.f64530p = L1(clientCountList);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < clientCountList.size(); i10++) {
            if (clientCountList.get(i10) == null) {
                clientCountList.set(i10, 0);
            } else {
                arrayList.add(new BarEntry(((float) i10) + 0.5f, (float) clientCountList.get(i10).intValue()));
            }
        }
        int size = arrayList.size();
        if (size < 7) {
            while (size < 7) {
                arrayList.add(new BarEntry(((float) size) + 0.5f, 0.0f));
                size++;
            }
        }
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "");
        bVar.N0(new a());
        bVar.a2(0);
        com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
        aVar.T(0.5f);
        aVar.K(false);
        com.tplink.tpm5.widget.chart.b.c(requireContext(), bVar, 2132018098);
        ((yd) this.f21616j).f86679e.setData(aVar);
        ((com.github.mikephil.charting.data.a) ((yd) this.f21616j).f86679e.getData()).M(ContextCompat.getColor(requireContext(), R.color.mp_text_color_primary_alpha_80));
        ((com.github.mikephil.charting.data.a) ((yd) this.f21616j).f86679e.getData()).O(14.0f);
        ((yd) this.f21616j).f86679e.setVisibleXRangeMaximum(7.0f);
        this.f64527m.o(clientCountList, ((yd) this.f21616j).f86679e);
        Q1();
        ((yd) this.f21616j).f86679e.invalidate();
    }

    private void S1(LineChart lineChart) {
        Calendar L = jk.a.L();
        L.set(this.f64528n, this.f64529o - 1, 1);
        lineChart.setDrawBorders(false);
        lineChart.getLegend().g(false);
        lineChart.getDescription().g(false);
        lineChart.setExtraBottomOffset(10.0f);
        lineChart.setDoubleTapToZoomEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setScaleEnabled(false);
        XAxis xAxis = lineChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.h(ContextCompat.getColor(requireContext(), R.color.traffic_x_axis_text_color));
        xAxis.i(12.0f);
        int i10 = 7;
        if (this.f64526l.getDailyFlowBean().getFlowCountList() != null) {
            i10 = Math.max(this.f64526l.getDailyFlowBean().getFlowCountList().size(), 7);
        }
        xAxis.c0((float) (i10 - 1));
        xAxis.r(com.tplink.tpm5.widget.chart.c.e(4.0f), com.tplink.tpm5.widget.chart.c.e(4.0f), 0.0f);
        xAxis.u0(new b(L));
        com.tplink.tpm5.widget.chart.b.a(requireContext(), xAxis, d.s.Widget_Mesh_BarChart_Axis);
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.e0(0.0f);
        axisLeft.T0(20.0f);
        axisLeft.h0(false);
        com.tplink.tpm5.widget.chart.b.a(requireContext(), axisLeft, d.s.Widget_Mesh_BarChart_Axis);
        axisLeft.g(false);
        lineChart.getAxisRight().g(false);
        TrafficConsumptionLineChartMarker trafficConsumptionLineChartMarker = new TrafficConsumptionLineChartMarker(requireContext(), L);
        trafficConsumptionLineChartMarker.setChartView(((yd) this.f21616j).f86683i);
        ((yd) this.f21616j).f86683i.setMarker(trafficConsumptionLineChartMarker);
    }

    private void T1() {
        i iVar = new i(((yd) this.f21616j).f86683i, new e());
        ViewCompat.B1(((yd) this.f21616j).f86683i, iVar);
        ((yd) this.f21616j).f86683i.setAccessibilityHelper(iVar);
    }

    private void U1() {
        if (this.f64526l.getNetworkOptimizationBean() == null) {
            ((yd) this.f21616j).f86684j.getRoot().setVisibility(8);
            return;
        }
        ((yd) this.f21616j).f86684j.getRoot().setVisibility(0);
        if (this.f64526l.getNetworkOptimizationBean().getScanCount() == 0 && this.f64526l.getNetworkOptimizationBean().getOptimizeCount() == 0) {
            ((yd) this.f21616j).f86684j.f48777g.setVisibility(8);
            ((yd) this.f21616j).f86684j.f48774d.setVisibility(8);
            ((yd) this.f21616j).f86684j.f48782l.setVisibility(0);
            ((yd) this.f21616j).f86684j.f48780j.setText(String.valueOf(Character.toChars(Integer.parseInt("1F914", 16))));
            ((yd) this.f21616j).f86684j.f48780j.append(getString(R.string.report_security_no_scan_month));
            ((yd) this.f21616j).f86684j.f48772b.setOnClickListener(new p(this));
            return;
        }
        ((yd) this.f21616j).f86684j.f48780j.setText(EmojiCompat.b().u("👍"));
        ((yd) this.f21616j).f86684j.f48780j.append(getString(R.string.report_security_well_done_month));
        ((yd) this.f21616j).f86684j.f48777g.setVisibility(0);
        ((yd) this.f21616j).f86684j.f48774d.setVisibility(0);
        ((yd) this.f21616j).f86684j.f48782l.setVisibility(8);
        ((yd) this.f21616j).f86684j.f48780j.setVisibility(8);
        ((yd) this.f21616j).f86684j.f48779i.setText(O1(this.f64526l.getNetworkOptimizationBean().getScanCount(), B0(R.attr.colorPrimary)));
        ((yd) this.f21616j).f86684j.f48776f.setText(O1(this.f64526l.getNetworkOptimizationBean().getOptimizeCount(), B0(R.attr.colorOnSuccessContainer)));
    }

    private void V1() {
        if (!this.f64527m.T() || this.f64526l.getSecurityBean() == null) {
            ((yd) this.f21616j).f86685k.setVisibility(8);
            return;
        }
        ((yd) this.f21616j).f86685k.setVisibility(0);
        if (this.f64526l.getSecurityBean().getSecurityProtectCount() == null) {
            this.f64526l.getSecurityBean().setSecurityProtectCount(0);
        }
        ((yd) this.f21616j).f86696v.setText(com.tplink.tpm5.util.spannable.d.H().e(requireContext(), this.f64526l.getSecurityBean().getSecurityProtectCount().intValue() != 1 ? R.string.m6_monthly_report_security_item_attacks_error : R.string.m6_monthly_report_security_item_attack_error, String.valueOf(this.f64526l.getSecurityBean().getSecurityProtectCount()), (int) (AccessibilityManager.f58274a.g() * 36.0f)));
        ((yd) this.f21616j).f86676b.setOnClickListener(new t(this));
    }

    private void W1() {
        com.tplink.tpm5.component.more.report.tm.adapter.l lVar;
        if (this.f64526l.getDailyClientsBean().getNewClientList() == null || this.f64526l.getDailyClientsBean().getNewClientList().isEmpty()) {
            ((yd) this.f21616j).f86687m.setVisibility(8);
            return;
        }
        ((yd) this.f21616j).f86687m.setVisibility(0);
        ((yd) this.f21616j).f86689o.setText(com.tplink.tpm5.util.spannable.d.H().e(requireContext(), this.f64526l.getDailyClientsBean().getNewClientList().size() != 1 ? R.string.report_security_new_devices_join_tip : R.string.report_security_new_device_join_tip, String.valueOf(this.f64526l.getDailyClientsBean().getNewClientList().size()), (int) (AccessibilityManager.f58274a.g() * 36.0f)));
        List<ClientSampleModel> C = this.f64527m.C(this.f64526l.getDailyClientsBean().getNewClientList());
        if (C.size() <= 10) {
            lVar = new com.tplink.tpm5.component.more.report.tm.adapter.l(C);
            ((yd) this.f21616j).f86699y.setVisibility(8);
        } else {
            com.tplink.tpm5.component.more.report.tm.adapter.l lVar2 = new com.tplink.tpm5.component.more.report.tm.adapter.l(C.subList(0, 10));
            ((yd) this.f21616j).f86699y.setVisibility(0);
            ((yd) this.f21616j).f86699y.setOnClickListener(new s(this));
            lVar = lVar2;
        }
        ((yd) this.f21616j).f86688n.setAdapter(lVar);
    }

    private void X1() {
        View view;
        if (!this.f64527m.T() || this.f64526l.getSecurityBean() == null || this.f64526l.getSecurityBean().getSecurityIssueList() == null || this.f64526l.getSecurityBean().getSecurityIssueList().isEmpty()) {
            view = ((yd) this.f21616j).f86697w;
        } else {
            ((yd) this.f21616j).f86697w.setVisibility(0);
            if (this.f64526l.getSecurityBean().isNotWpa2Contain()) {
                ((yd) this.f21616j).F.setVisibility(0);
                ((yd) this.f21616j).E.setVisibility(0);
            } else {
                ((yd) this.f21616j).F.setVisibility(8);
                ((yd) this.f21616j).E.setVisibility(8);
            }
            if (this.f64526l.getSecurityBean().isSimplePwContain()) {
                ((yd) this.f21616j).f86695u.setVisibility(0);
                ((yd) this.f21616j).f86694t.setVisibility(0);
            } else {
                ((yd) this.f21616j).f86695u.setVisibility(8);
                ((yd) this.f21616j).f86694t.setVisibility(8);
            }
            if (this.f64526l.getSecurityBean().isStaticPwContain()) {
                ((yd) this.f21616j).f86678d.setVisibility(0);
                ((yd) this.f21616j).f86677c.setVisibility(0);
            } else {
                ((yd) this.f21616j).f86678d.setVisibility(8);
                ((yd) this.f21616j).f86677c.setVisibility(8);
            }
            if (this.f64526l.getSecurityBean().isOldPwContain()) {
                ((yd) this.f21616j).f86692r.setVisibility(0);
                ((yd) this.f21616j).f86691q.setVisibility(0);
                return;
            }
            ((yd) this.f21616j).f86692r.setVisibility(8);
            view = ((yd) this.f21616j).f86691q;
        }
        view.setVisibility(8);
    }

    private void Y1() {
        DailyFlowBean dailyFlowBean = this.f64526l.getDailyFlowBean();
        if (dailyFlowBean == null) {
            ((yd) this.f21616j).A.setVisibility(8);
            return;
        }
        H1(dailyFlowBean.getTotalFlow());
        S1(((yd) this.f21616j).f86683i);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < dailyFlowBean.getFlowCountList().size(); i11++) {
            arrayList.add(new Entry((float) i11, (float) dailyFlowBean.getFlowCountList().get(i11).longValue()));
        }
        this.f64531q = K1(dailyFlowBean.getFlowCountList());
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.u2(true);
        lineDataSet.r2(6.0f);
        lineDataSet.q2(3.0f);
        lineDataSet.x2(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.e2(2.0f);
        lineDataSet.w1(ik.b.c(requireContext(), R.color.color_report_1bcfed_ff));
        lineDataSet.l2(ik.b.c(requireContext(), R.color.tpds_white));
        lineDataSet.p2(ik.b.c(requireContext(), R.color.color_report_1bcfed_ff));
        lineDataSet.d2(ik.b.e(requireContext(), R.drawable.shape_report_tm_linechart_fill_bg));
        lineDataSet.M0(true);
        lineDataSet.W(false);
        lineDataSet.W1(false);
        ((yd) this.f21616j).f86683i.setData(new m(lineDataSet));
        ((yd) this.f21616j).f86683i.setVisibleXRangeMaximum(7.0f);
        this.f64527m.n(dailyFlowBean.getFlowCountList(), ((yd) this.f21616j).f86683i);
        ((yd) this.f21616j).f86683i.invalidate();
        o oVar = new o(N1(dailyFlowBean.getClientFlowList()));
        ((yd) this.f21616j).C.setAdapter(oVar);
        T t10 = this.f21616j;
        ((yd) t10).D.setViewPager(((yd) t10).C);
        ViewPager2PageIndicator viewPager2PageIndicator = ((yd) this.f21616j).D;
        if (oVar.getItemCount() <= 1) {
            i10 = 4;
        }
        viewPager2PageIndicator.setVisibility(i10);
        T1();
    }

    private void Z1() {
        V1();
        U1();
        X1();
        R1();
        W1();
        if (this.f64526l.getDailyFlowBean() != null) {
            ((yd) this.f21616j).A.setVisibility(0);
            Y1();
            return;
        }
        ((yd) this.f21616j).A.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a2(long j10) {
        return FlowUnitUtils.a(requireContext(), Double.valueOf((double) j10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int b2(ClientFlowBean clientFlowBean, ClientFlowBean clientFlowBean2) {
        if (clientFlowBean.getFlow() < clientFlowBean2.getFlow()) {
            return 1;
        }
        return clientFlowBean.getFlow() > clientFlowBean2.getFlow() ? -1 : 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f64532r == null) {
            this.f64532r = new sb.c();
        }
        if (!this.f64532r.b(sb.d.b("com/tplink/tpm5/component/more/report/tm/view/TMNetworkFragment", "lambda$initNetWorkOptimizationCard$1", new Object[]{view}))) {
            O0(NetworkOptimizationTMActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.f64532r == null) {
            this.f64532r = new sb.c();
        }
        if (!this.f64532r.b(sb.d.b("com/tplink/tpm5/component/more/report/tm/view/TMNetworkFragment", "lambda$initNetworkSecurityCard$0", new Object[]{view}))) {
            O0(SecurityDetailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f64532r == null) {
            this.f64532r = new sb.c();
        }
        if (!this.f64532r.b(sb.d.b("com/tplink/tpm5/component/more/report/tm/view/TMNetworkFragment", "lambda$initNewDevicesCard$2", new Object[]{view}))) {
            f2();
        }
    }

    private void f2() {
        if (isAdded()) {
            String name = TMNetworkNewDevicesSheetFragment.class.getName();
            if (getChildFragmentManager().s0(name) == null) {
                TMNetworkNewDevicesSheetFragment.v3(this.f64526l).show(getChildFragmentManager(), name);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public yd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21616j = yd.d(layoutInflater, viewGroup, false);
        J1();
        return (yd) this.f21616j;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64527m = (u) new w0(requireActivity()).a(u.class);
        Z1();
        g.g(((yd) this.f21616j).f86686l).t();
        g.g(((yd) this.f21616j).f86684j.f48781k).t();
        g.g(((yd) this.f21616j).f86698x).t();
        g.g(((yd) this.f21616j).f86690p).t();
        g.g(((yd) this.f21616j).B).t();
        g.g(((yd) this.f21616j).f86681g).t();
        if (g.E(requireContext())) {
            G1();
        }
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((yd) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}
