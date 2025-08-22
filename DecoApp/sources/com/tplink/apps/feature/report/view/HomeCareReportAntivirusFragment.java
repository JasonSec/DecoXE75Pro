package com.tplink.apps.feature.report.view;

import android.content.Context;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.w0;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.report.model.AntivirusClientBean;
import com.tplink.apps.data.report.model.AntivirusDefenseBean;
import com.tplink.apps.data.report.model.AntivirusReportBean;
import com.tplink.apps.data.report.model.AntivirusScanBean;
import com.tplink.apps.data.report.model.NewConnectClient;
import com.tplink.apps.data.report.model.Type;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.chart.f;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.apps.feature.report.widget.TPPieChartMarkerView;
import com.tplink.apps.feature.report.widget.ThreatPreventionBarChartMarker;
import com.tplink.design.util.accessibility.g;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

public class HomeCareReportAntivirusFragment extends BaseMvvmFragment<m8.d> {

    /* renamed from: v  reason: collision with root package name */
    private static final int f38824v = 36;

    /* renamed from: j  reason: collision with root package name */
    private HomecareAviraReportViewModel f38825j;

    /* renamed from: k  reason: collision with root package name */
    private com.tplink.apps.feature.report.adapter.b f38826k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public Calendar f38827l;

    /* renamed from: m  reason: collision with root package name */
    private Calendar f38828m;

    /* renamed from: n  reason: collision with root package name */
    private String f38829n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f38830o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f38831p;

    /* renamed from: q  reason: collision with root package name */
    private float f38832q;

    /* renamed from: r  reason: collision with root package name */
    private float f38833r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public ArrayList<Integer> f38834s = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public ArrayList<Integer> f38835t = new ArrayList<>();

    /* renamed from: u  reason: collision with root package name */
    private sb.c f38836u;

    class a extends l {
        a() {
        }

        public String h(float f10) {
            return "";
        }
    }

    class b extends l {
        b() {
        }

        public String h(float f10) {
            return "";
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "M/dd"), Locale.getDefault()).format(b7.b.I(HomeCareReportAntivirusFragment.this.f38827l, (int) (((double) f10) + 0.5d)).getTime());
        }
    }

    class d implements c.b {
        d() {
        }

        @NonNull
        public String a(int i10) {
            String str = "";
            if (HomeCareReportAntivirusFragment.this.f28066b == null || ((com.github.mikephil.charting.data.a) ((m8.d) HomeCareReportAntivirusFragment.this.f28066b).f48691b.f48749d.getData()).m() <= 0) {
                return str;
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) ((m8.d) HomeCareReportAntivirusFragment.this.f28066b).f48691b.f48749d.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return str;
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            float o10 = barEntry.o();
            float[] K = barEntry.K();
            if (!HomeCareReportAntivirusFragment.this.f38834s.isEmpty() && HomeCareReportAntivirusFragment.this.f38834s.contains(Integer.valueOf(i10))) {
                str = HomeCareReportAntivirusFragment.this.getString(c.h.mp_report_highest_day);
            }
            if (o10 == 0.5f) {
                return g.s(str, HomeCareReportAntivirusFragment.this.L1(o10, K), HomeCareReportAntivirusFragment.this.getString(c.h.mp_report_connect_device_barchart_description));
            }
            return g.s(str, HomeCareReportAntivirusFragment.this.L1(o10, K));
        }
    }

    class e implements c.b {
        e() {
        }

        @NonNull
        public String a(int i10) {
            String str = "";
            if (HomeCareReportAntivirusFragment.this.f28066b == null || ((com.github.mikephil.charting.data.a) ((m8.d) HomeCareReportAntivirusFragment.this.f28066b).f48692c.f48763i.getData()).m() <= 0) {
                return str;
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) ((m8.d) HomeCareReportAntivirusFragment.this.f28066b).f48692c.f48763i.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return str;
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            float o10 = barEntry.o();
            float d10 = barEntry.d();
            if (!HomeCareReportAntivirusFragment.this.f38835t.isEmpty() && HomeCareReportAntivirusFragment.this.f38835t.contains(Integer.valueOf(i10))) {
                str = HomeCareReportAntivirusFragment.this.getString(c.h.mp_report_highest_day);
            }
            if (o10 == 0.5f) {
                return g.s(str, HomeCareReportAntivirusFragment.this.Q1(o10, d10), HomeCareReportAntivirusFragment.this.getString(c.h.mp_report_threat_prevention_chart_description));
            }
            return g.s(str, HomeCareReportAntivirusFragment.this.Q1(o10, d10));
        }
    }

    private void H1() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((m8.d) this.f28066b).f48692c.getRoot());
        cVar.L(((m8.d) this.f28066b).f48692c.f48762h.getId(), 3, ((m8.d) this.f28066b).f48692c.f48766l.getId(), 4, 8);
        cVar.L(((m8.d) this.f28066b).f48692c.f48766l.getId(), 4, ((m8.d) this.f28066b).f48692c.f48762h.getId(), 3, 8);
        cVar.L(((m8.d) this.f28066b).f48692c.f48762h.getId(), 6, ((m8.d) this.f28066b).f48692c.f48766l.getId(), 6, 0);
        cVar.K(((m8.d) this.f28066b).f48692c.f48764j.getId(), 3, ((m8.d) this.f28066b).f48692c.f48762h.getId(), 4);
        cVar.L(((m8.d) this.f28066b).f48692c.f48761g.getId(), 3, ((m8.d) this.f28066b).f48692c.f48764j.getId(), 4, 8);
        cVar.L(((m8.d) this.f28066b).f48692c.f48764j.getId(), 4, ((m8.d) this.f28066b).f48692c.f48761g.getId(), 3, 8);
        cVar.L(((m8.d) this.f28066b).f48692c.f48761g.getId(), 6, ((m8.d) this.f28066b).f48692c.f48764j.getId(), 6, 0);
        cVar.r(((m8.d) this.f28066b).f48692c.getRoot());
    }

    private List<Integer> I1(List<Integer> list, int i10) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            int i12 = i11 + 1;
            if (list.size() >= i12) {
                arrayList.add(list.get(i11) != null ? list.get(i11) : 0);
                i11 = i12;
            } else {
                while (i11 < i10) {
                    arrayList.add(0);
                    i11++;
                }
            }
        }
        return arrayList;
    }

    @NonNull
    private AntivirusReportBean J1() {
        AntivirusReportBean F = this.f38825j.F();
        if (F != null) {
            return F;
        }
        AntivirusReportBean antivirusReportBean = new AntivirusReportBean();
        antivirusReportBean.setDefense(new AntivirusDefenseBean());
        antivirusReportBean.setScan(new AntivirusScanBean());
        antivirusReportBean.setClient(new AntivirusClientBean());
        return antivirusReportBean;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int K1(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1984987966: goto L_0x004e;
                case -1922936957: goto L_0x0044;
                case -1821959325: goto L_0x003a;
                case -920488205: goto L_0x0030;
                case -898550409: goto L_0x0026;
                case -786828786: goto L_0x001c;
                case 128111894: goto L_0x0012;
                case 1318609431: goto L_0x0008;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x0058
        L_0x0008:
            java.lang.String r0 = "Home & Office"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 2
            goto L_0x0059
        L_0x0012:
            java.lang.String r0 = "Smart Home"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 6
            goto L_0x0059
        L_0x001c:
            java.lang.String r0 = "Network"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 4
            goto L_0x0059
        L_0x0026:
            java.lang.String r0 = "Audio & Video"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 0
            goto L_0x0059
        L_0x0030:
            java.lang.String r0 = "Engineering"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 1
            goto L_0x0059
        L_0x003a:
            java.lang.String r0 = "Server"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 5
            goto L_0x0059
        L_0x0044:
            java.lang.String r0 = "Others"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 7
            goto L_0x0059
        L_0x004e:
            java.lang.String r0 = "Mobile"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0058
            r2 = 3
            goto L_0x0059
        L_0x0058:
            r2 = -1
        L_0x0059:
            switch(r2) {
                case 0: goto L_0x0071;
                case 1: goto L_0x006e;
                case 2: goto L_0x006b;
                case 3: goto L_0x0068;
                case 4: goto L_0x0065;
                case 5: goto L_0x0062;
                case 6: goto L_0x005f;
                default: goto L_0x005c;
            }
        L_0x005c:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_orange
            return r2
        L_0x005f:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_yellow
            return r2
        L_0x0062:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_olivine
            return r2
        L_0x0065:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_teal_4dcbb3
            return r2
        L_0x0068:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_teal_4ed4ec
            return r2
        L_0x006b:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_blue
            return r2
        L_0x006e:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_purple_5a74ed
            return r2
        L_0x0071:
            int r2 = com.tplink.apps.feature.report.c.C0338c.report_device_purple
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.view.HomeCareReportAntivirusFragment.K1(java.lang.String):int");
    }

    /* access modifiers changed from: private */
    public String L1(float f10, float[] fArr) {
        String str;
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd"), Locale.getDefault()).format(b7.b.I(this.f38827l, (int) (((double) f10) - 0.5d)).getTime());
        float f11 = fArr[0];
        float f12 = fArr[1];
        int i10 = (int) (f11 + f12);
        int i11 = (int) f12;
        if (i10 == 1) {
            str = getString(c.h.mp_report_total_device);
        } else {
            str = getString(c.h.mp_report_total_devices, Integer.valueOf(i10));
        }
        if (i11 != 0) {
            if (i11 == 1) {
                str = g.s(str, getString(c.h.mp_report_new_device));
            } else {
                str = g.s(str, getString(c.h.mp_report_new_devices, Integer.valueOf(i11)));
            }
        }
        return g.s(format, str);
    }

    private int M1(Calendar calendar, Calendar calendar2) {
        if (!"weekly".equals(this.f38829n)) {
            return calendar2.get(5) - calendar.get(5);
        }
        int i10 = 7;
        int i11 = calendar.get(7) == 1 ? 7 : calendar.get(7) - 1;
        if (calendar2.get(7) != 1) {
            i10 = calendar2.get(7) - 1;
        }
        return i10 - i11;
    }

    private List<Type> N1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Type("Audio & Video", 4));
        arrayList.add(new Type("Engineering", 4));
        arrayList.add(new Type("Home & Office", 4));
        arrayList.add(new Type("Mobile", 4));
        arrayList.add(new Type("Network", 4));
        arrayList.add(new Type("Server", 4));
        arrayList.add(new Type("Smart Home", 4));
        arrayList.add(new Type("Others", 4));
        return arrayList;
    }

    private ArrayList<Integer> O1(List<Integer> list) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Integer num = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (num.intValue() < list.get(i10).intValue()) {
                num = list.get(i10);
                arrayList.clear();
            } else if (!num.equals(list.get(i10))) {
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    private List<Integer> P1(List<Integer> list, List<NewConnectClient> list2) {
        if (list == null || list2 == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(Collections.nCopies(list.size(), 0));
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Calendar K = b7.b.K();
            K.setTimeInMillis(list2.get(i10).getTimestamp() * 1000);
            int M1 = M1(this.f38827l, K);
            if (M1 >= 0 && M1 < arrayList.size()) {
                arrayList.set(M1, Integer.valueOf(((Integer) arrayList.get(M1)).intValue() + 1));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public String Q1(float f10, float f11) {
        String str;
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd"), Locale.getDefault()).format(b7.b.I(this.f38827l, (int) (((double) f10) - 0.5d)).getTime());
        if (f11 == 1.0f) {
            str = getString(c.h.report_preventions_marker_single_tip, Integer.valueOf((int) f11));
        } else {
            str = getString(c.h.report_preventions_marker_tip, Integer.valueOf((int) f11));
        }
        return g.s(format, str);
    }

    private CharSequence R1(int i10, @ColorRes int i11) {
        return com.tplink.apps.extensions.spannable.a.H().h(requireContext(), i10 == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, String.valueOf(i10), "sans-serif-medium", (int) (requireContext().getResources().getConfiguration().fontScale * 30.0f), i11);
    }

    private void S1(BarChart barChart) {
        f.b(requireContext(), barChart, c.i.Widget_MP_BarChart);
        barChart.getLegend().g(false);
        barChart.getDescription().g(false);
        barChart.setDrawValueAboveBar(false);
        barChart.setNoDataText(getString(c.k.home_care_no_data));
        barChart.setExtraBottomOffset(10.0f);
        barChart.setDoubleTapToZoomEnabled(false);
        barChart.setScaleEnabled(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.c0(((float) M1(this.f38827l, this.f38828m)) + 1.0f);
        xAxis.h(ContextCompat.getColor(requireContext(), c.C0338c.traffic_x_axis_text_color));
        xAxis.i(12.0f);
        xAxis.f0(true);
        xAxis.r(k.e(4.0f), k.e(4.0f), 0.0f);
        xAxis.u0(new c());
        Context requireContext = requireContext();
        int i10 = c.l.Widget_MP_BarChart_Axis;
        f.a(requireContext, xAxis, i10);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.e0(0.0f);
        axisLeft.T0(50.0f);
        axisLeft.h0(false);
        f.a(requireContext(), axisLeft, i10);
        axisLeft.g(false);
        barChart.getAxisRight().g(false);
        com.tplink.apps.design.chart.k kVar = new com.tplink.apps.design.chart.k(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        kVar.s(k.e(3.0f));
        barChart.setRenderer(kVar);
        barChart.setOnTouchListener(new d0(this, barChart));
    }

    private void T1() {
        T t10 = this.f28066b;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(((m8.d) t10).f48691b.f48749d, (com.tplink.apps.design.chart.a) ((m8.d) t10).f48691b.f48749d.getRenderer(), new d());
        ViewCompat.B1(((m8.d) this.f28066b).f48691b.f48749d, cVar);
        ((m8.d) this.f28066b).f48691b.f48749d.setAccessibilityHelper(cVar);
    }

    private void U1() {
        g.g(((m8.d) this.f28066b).f48691b.f48751f).t().r(new j0(this));
    }

    private void V1() {
        boolean z10;
        boolean z11;
        int i10 = 0;
        if (this.f38831p) {
            ((m8.d) this.f28066b).f48691b.f48754i.setVisibility(0);
            ((m8.d) this.f28066b).f48691b.f48752g.setVisibility(0);
            ((m8.d) this.f28066b).f48691b.f48753h.setVisibility(0);
            ((m8.d) this.f28066b).f48691b.f48750e.setVisibility(8);
            ((m8.d) this.f28066b).f48691b.f48749d.setVisibility(8);
            Z1();
        } else {
            if (this.f38830o) {
                ((m8.d) this.f28066b).f48691b.f48754i.setVisibility(8);
                ((m8.d) this.f28066b).f48691b.f48752g.setVisibility(0);
                ((m8.d) this.f28066b).f48691b.f48753h.setVisibility(0);
                ((m8.d) this.f28066b).f48691b.f48750e.setVisibility(0);
            } else {
                ((m8.d) this.f28066b).f48691b.f48754i.setVisibility(8);
                ((m8.d) this.f28066b).f48691b.f48752g.setVisibility(8);
                ((m8.d) this.f28066b).f48691b.f48753h.setVisibility(8);
                ((m8.d) this.f28066b).f48691b.f48750e.setVisibility(8);
            }
            ((m8.d) this.f28066b).f48691b.f48749d.setVisibility(0);
        }
        W1();
        AntivirusReportBean J1 = J1();
        if (J1.getClient() == null) {
            J1.setClient(new AntivirusClientBean());
        }
        if (J1.getClient().getTypeList() == null) {
            J1.getClient().setTypeList(new ArrayList());
        }
        if (J1.getClient().getDailyConnectCountList() == null) {
            J1.getClient().setDailyConnectCountList(new ArrayList());
        }
        if (J1.getClient().getNewConnectList() == null) {
            J1.getClient().setNewConnectList(new ArrayList());
        }
        Iterator<Integer> it2 = J1.getClient().getDailyConnectCountList().iterator();
        while (true) {
            z10 = true;
            if (it2.hasNext()) {
                if (it2.next().intValue() > 0) {
                    z11 = false;
                    break;
                }
            } else {
                z11 = true;
                break;
            }
        }
        if (!J1.getClient().getDailyConnectCountList().isEmpty() && !z11) {
            z10 = false;
        }
        if (!z10 || !J1.getClient().getNewConnectList().isEmpty() || !J1.getClient().getTypeList().isEmpty()) {
            ((m8.d) this.f28066b).f48691b.f48748c.setVisibility(8);
            ((m8.d) this.f28066b).f48691b.f48752g.setVisibility((this.f38830o || this.f38831p) ? 0 : 8);
            ((m8.d) this.f28066b).f48691b.f48753h.setVisibility((this.f38830o || this.f38831p) ? 0 : 8);
            ((m8.d) this.f28066b).f48691b.f48750e.setVisibility(this.f38831p ? 8 : 0);
            BarChart barChart = ((m8.d) this.f28066b).f48691b.f48749d;
            if (this.f38831p) {
                i10 = 8;
            }
            barChart.setVisibility(i10);
            X1();
            return;
        }
        ((m8.d) this.f28066b).f48691b.f48748c.setVisibility(0);
        ((m8.d) this.f28066b).f48691b.f48748c.setBlankLabel("monthly".equals(this.f38829n) ? c.h.report_no_device_this_month : c.h.report_no_device_this_week);
        ((m8.d) this.f28066b).f48691b.f48752g.setVisibility(8);
        ((m8.d) this.f28066b).f48691b.f48753h.setVisibility(8);
        ((m8.d) this.f28066b).f48691b.f48750e.setVisibility(8);
        ((m8.d) this.f28066b).f48691b.f48749d.setVisibility(8);
    }

    private void W1() {
        ((m8.d) this.f28066b).f48691b.f48752g.setDrawEntryLabels(false);
        ((m8.d) this.f28066b).f48691b.f48752g.getDescription().g(false);
        ((m8.d) this.f28066b).f48691b.f48752g.getLegend().g(false);
        ((m8.d) this.f28066b).f48691b.f48752g.setNoDataText(getString(c.k.home_care_no_data));
        ((m8.d) this.f28066b).f48691b.f48752g.invalidate();
        TPPieChartMarkerView tPPieChartMarkerView = new TPPieChartMarkerView(requireContext());
        tPPieChartMarkerView.setChartView(((m8.d) this.f28066b).f48691b.f48752g);
        ((m8.d) this.f28066b).f48691b.f48752g.setMarker(tPPieChartMarkerView);
        ((m8.d) this.f28066b).f48691b.f48752g.setExtraTopOffset(12.0f);
        com.tplink.apps.feature.report.adapter.b bVar = new com.tplink.apps.feature.report.adapter.b();
        this.f38826k = bVar;
        ((m8.d) this.f28066b).f48691b.f48753h.setAdapter(bVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void X1() {
        /*
            r13 = this;
            com.tplink.apps.data.report.model.AntivirusReportBean r0 = r13.J1()
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            if (r1 != 0) goto L_0x0012
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = new com.tplink.apps.data.report.model.AntivirusClientBean
            r1.<init>()
            r0.setClient(r1)
        L_0x0012:
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r1 = r1.getTypeList()
            if (r1 != 0) goto L_0x0027
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r2 = java.util.Collections.emptyList()
            r1.setTypeList(r2)
        L_0x0027:
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r1 = r1.getTypeList()
            boolean r2 = r1.isEmpty()
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L_0x013e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
            r6 = r5
        L_0x0042:
            boolean r7 = r1.hasNext()
            java.lang.String r8 = "Others"
            if (r7 == 0) goto L_0x00b8
            java.lang.Object r7 = r1.next()
            com.tplink.apps.data.report.model.Type r7 = (com.tplink.apps.data.report.model.Type) r7
            java.lang.String r9 = r7.getType()
            int r10 = r9.hashCode()
            switch(r10) {
                case -1984987966: goto L_0x00a0;
                case -1922936957: goto L_0x0098;
                case -1821959325: goto L_0x008e;
                case -920488205: goto L_0x0084;
                case -898550409: goto L_0x007a;
                case -786828786: goto L_0x0070;
                case 128111894: goto L_0x0066;
                case 1318609431: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x00aa
        L_0x005c:
            java.lang.String r8 = "Home & Office"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = r3
            goto L_0x00ab
        L_0x0066:
            java.lang.String r8 = "Smart Home"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = 6
            goto L_0x00ab
        L_0x0070:
            java.lang.String r8 = "Network"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = 4
            goto L_0x00ab
        L_0x007a:
            java.lang.String r8 = "Audio & Video"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = r5
            goto L_0x00ab
        L_0x0084:
            java.lang.String r8 = "Engineering"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = r4
            goto L_0x00ab
        L_0x008e:
            java.lang.String r8 = "Server"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = 5
            goto L_0x00ab
        L_0x0098:
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = 7
            goto L_0x00ab
        L_0x00a0:
            java.lang.String r8 = "Mobile"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00aa
            r8 = 3
            goto L_0x00ab
        L_0x00aa:
            r8 = -1
        L_0x00ab:
            switch(r8) {
                case 0: goto L_0x00b4;
                case 1: goto L_0x00b4;
                case 2: goto L_0x00b4;
                case 3: goto L_0x00b4;
                case 4: goto L_0x00b4;
                case 5: goto L_0x00b4;
                case 6: goto L_0x00b4;
                default: goto L_0x00ae;
            }
        L_0x00ae:
            int r7 = r7.getCount()
            int r6 = r6 + r7
            goto L_0x0042
        L_0x00b4:
            r2.add(r7)
            goto L_0x0042
        L_0x00b8:
            if (r6 <= 0) goto L_0x00c2
            com.tplink.apps.data.report.model.Type r1 = new com.tplink.apps.data.report.model.Type
            r1.<init>(r8, r6)
            r2.add(r1)
        L_0x00c2:
            com.tplink.apps.feature.report.view.f0 r1 = new com.tplink.apps.feature.report.view.f0
            r1.<init>()
            java.util.Collections.sort(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r2.iterator()
        L_0x00d8:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0111
            java.lang.Object r8 = r7.next()
            com.tplink.apps.data.report.model.Type r8 = (com.tplink.apps.data.report.model.Type) r8
            com.github.mikephil.charting.data.PieEntry r9 = new com.github.mikephil.charting.data.PieEntry
            int r10 = r8.getCount()
            float r10 = (float) r10
            java.lang.String r11 = r8.getType()
            int r11 = com.tplink.apps.feature.report.widget.a.b(r11)
            java.lang.String r11 = r13.getString(r11)
            r9.<init>((float) r10, (java.lang.String) r11)
            r1.add(r9)
            java.lang.String r8 = r8.getType()
            int r8 = r13.K1(r8)
            int r8 = r13.E0(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.add(r8)
            goto L_0x00d8
        L_0x0111:
            com.github.mikephil.charting.data.PieDataSet r7 = new com.github.mikephil.charting.data.PieDataSet
            java.lang.String r8 = ""
            r7.<init>(r1, r8)
            r7.y1(r6)
            r7.W(r5)
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.github.mikephil.charting.charts.PieChart r1 = r1.f48752g
            com.github.mikephil.charting.data.p r8 = new com.github.mikephil.charting.data.p
            r8.<init>(r7)
            r1.setData(r8)
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.github.mikephil.charting.charts.PieChart r1 = r1.f48752g
            r1.invalidate()
            com.tplink.apps.feature.report.adapter.b r1 = r13.f38826k
            r1.j(r6, r2)
        L_0x013e:
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            r13.S1(r1)
            com.tplink.apps.feature.report.widget.StackBarChartMarker r1 = new com.tplink.apps.feature.report.widget.StackBarChartMarker
            android.content.Context r2 = r13.requireContext()
            java.util.Calendar r6 = r13.f38827l
            r1.<init>(r2, r6)
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            r1.setChartView(r2)
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            r2.setMarker(r1)
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r1 = r1.getDailyConnectCountList()
            r13.b2(r1)
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r1 = r1.getDailyConnectCountList()
            com.tplink.apps.data.report.model.AntivirusClientBean r2 = r0.getClient()
            java.util.List r2 = r2.getNewConnectList()
            java.util.List r1 = r13.P1(r1, r2)
            r13.b2(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.tplink.apps.data.report.model.AntivirusClientBean r6 = r0.getClient()
            java.util.List r6 = r6.getDailyConnectCountList()
            if (r6 != 0) goto L_0x019d
            r6 = r5
            goto L_0x01a9
        L_0x019d:
            com.tplink.apps.data.report.model.AntivirusClientBean r6 = r0.getClient()
            java.util.List r6 = r6.getDailyConnectCountList()
            int r6 = r6.size()
        L_0x01a9:
            r7 = r5
        L_0x01aa:
            r8 = 1056964608(0x3f000000, float:0.5)
            if (r7 >= r6) goto L_0x01ea
            com.github.mikephil.charting.data.BarEntry r9 = new com.github.mikephil.charting.data.BarEntry
            float r10 = (float) r7
            float r10 = r10 + r8
            float[] r8 = new float[r3]
            com.tplink.apps.data.report.model.AntivirusClientBean r11 = r0.getClient()
            java.util.List r11 = r11.getDailyConnectCountList()
            java.lang.Object r11 = r11.get(r7)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            java.lang.Object r12 = r1.get(r7)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            int r11 = r11 - r12
            float r11 = (float) r11
            r8[r5] = r11
            java.lang.Object r11 = r1.get(r7)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            float r11 = (float) r11
            r8[r4] = r11
            r9.<init>((float) r10, (float[]) r8)
            r2.add(r9)
            int r7 = r7 + 1
            goto L_0x01aa
        L_0x01ea:
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = r0.getClient()
            java.util.List r1 = r1.getDailyConnectCountList()
            java.util.ArrayList r1 = r13.O1(r1)
            r13.f38834s = r1
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            com.github.mikephil.charting.data.k r1 = r1.getData()
            if (r1 == 0) goto L_0x024e
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            com.github.mikephil.charting.data.k r1 = r1.getData()
            com.github.mikephil.charting.data.a r1 = (com.github.mikephil.charting.data.a) r1
            int r1 = r1.m()
            if (r1 <= 0) goto L_0x024e
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            com.github.mikephil.charting.data.k r1 = r1.getData()
            com.github.mikephil.charting.data.a r1 = (com.github.mikephil.charting.data.a) r1
            m2.e r1 = r1.k(r5)
            com.github.mikephil.charting.data.b r1 = (com.github.mikephil.charting.data.b) r1
            r1.O1(r2)
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            com.github.mikephil.charting.data.k r2 = r2.getData()
            com.github.mikephil.charting.data.a r2 = (com.github.mikephil.charting.data.a) r2
            r2.E()
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            r2.O()
            goto L_0x0296
        L_0x024e:
            com.github.mikephil.charting.data.b r1 = new com.github.mikephil.charting.data.b
            java.lang.String r6 = "connected_clients"
            r1.<init>(r2, r6)
            int[] r2 = new int[r3]
            int r3 = com.tplink.apps.feature.report.c.C0338c.color_report_barchart_stack_bottom
            int r3 = r13.E0(r3)
            r2[r5] = r3
            int r3 = com.tplink.apps.feature.report.c.C0338c.color_report_barchart_dataset_top
            int r3 = r13.E0(r3)
            r2[r4] = r3
            r1.z1(r2)
            java.lang.String r2 = "new_clients"
            java.lang.String[] r2 = new java.lang.String[]{r6, r2}
            r1.b2(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r1)
            com.github.mikephil.charting.data.a r3 = new com.github.mikephil.charting.data.a
            r3.<init>((java.util.List<m2.a>) r2)
            com.tplink.apps.feature.report.view.HomeCareReportAntivirusFragment$a r2 = new com.tplink.apps.feature.report.view.HomeCareReportAntivirusFragment$a
            r2.<init>()
            r3.L(r2)
            r3.T(r8)
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            r2.setData(r3)
        L_0x0296:
            r1.a2(r5)
            java.lang.String r1 = "monthly"
            java.lang.String r2 = r13.f38829n
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x02b0
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            r2 = 1088421888(0x40e00000, float:7.0)
            r1.setVisibleXRangeMaximum(r2)
        L_0x02b0:
            T r1 = r13.f28066b
            m8.d r1 = (m8.d) r1
            m8.o r1 = r1.f48691b
            com.tplink.apps.design.chart.BarChart r1 = r1.f48749d
            r1.setHighlightFullBarEnabled(r4)
            com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel r1 = r13.f38825j
            com.tplink.apps.data.report.model.AntivirusClientBean r0 = r0.getClient()
            java.util.List r0 = r0.getDailyConnectCountList()
            T r2 = r13.f28066b
            m8.d r2 = (m8.d) r2
            m8.o r2 = r2.f48691b
            com.tplink.apps.design.chart.BarChart r2 = r2.f48749d
            r1.C(r0, r2)
            T r0 = r13.f28066b
            m8.d r0 = (m8.d) r0
            m8.o r0 = r0.f48691b
            com.tplink.apps.design.chart.BarChart r0 = r0.f48749d
            r0.invalidate()
            r13.T1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.view.HomeCareReportAntivirusFragment.X1():void");
    }

    private void Y1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f38827l = u2(this.f38825j.o0());
            this.f38828m = u2(this.f38825j.Z());
            this.f38829n = this.f38825j.S();
            this.f38830o = arguments.getBoolean(HomeCareReportSubscribeFragment.f38867u, false);
            this.f38831p = arguments.getBoolean(HomeCareReportSubscribeFragment.f38869w, false);
        }
        if (this.f38825j.F() == null) {
            AntivirusReportBean antivirusReportBean = new AntivirusReportBean();
            antivirusReportBean.setDefense(new AntivirusDefenseBean());
            antivirusReportBean.setScan(new AntivirusScanBean());
            antivirusReportBean.setClient(new AntivirusClientBean());
            this.f38825j.b1(antivirusReportBean);
        }
    }

    private void Z1() {
        AntivirusClientBean antivirusClientBean = new AntivirusClientBean();
        AntivirusReportBean J1 = J1();
        if (J1.getClient() != null) {
            antivirusClientBean.setDailyConnectCountList(J1.getClient().getDailyConnectCountList());
            antivirusClientBean.setNewConnectList(J1.getClient().getNewConnectList());
        }
        antivirusClientBean.setTypeList(N1());
        J1.setClient(antivirusClientBean);
    }

    private void a2() {
        AntivirusDefenseBean antivirusDefenseBean = new AntivirusDefenseBean();
        antivirusDefenseBean.setTotalCount(263);
        antivirusDefenseBean.setLastTotalCount(241);
        antivirusDefenseBean.setDailyCountList(Arrays.asList(new Integer[]{5, 6, 7, 7, 10, 15, 18, 6, 5, 5, 7, 9, 17, 14, 7, 3, 4, 2, 8, 16, 16, 2, 7, 7, 5, 7, 11, 19, 5, 7, 6}));
        J1().setDefense(antivirusDefenseBean);
    }

    private void b2(List<Integer> list) {
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10) == null) {
                    list.set(i10, 0);
                }
            }
        }
    }

    private void c2() {
        S1(((m8.d) this.f28066b).f48692c.f48763i);
        ThreatPreventionBarChartMarker threatPreventionBarChartMarker = new ThreatPreventionBarChartMarker(requireContext(), this.f38827l);
        threatPreventionBarChartMarker.setChartView(((m8.d) this.f28066b).f48692c.f48763i);
        ((m8.d) this.f28066b).f48692c.f48763i.setMarker(threatPreventionBarChartMarker);
        AntivirusReportBean J1 = J1();
        if (J1.getDefense() == null) {
            J1.setDefense(new AntivirusDefenseBean());
        }
        List<Integer> I1 = I1(J1.getDefense().getDailyCountList(), M1(this.f38827l, this.f38828m) + 1);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < I1.size(); i10++) {
            arrayList.add(new BarEntry(((float) i10) + 0.5f, (float) I1.get(i10).intValue()));
        }
        this.f38835t = O1(I1);
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "");
        bVar.N0(new b());
        com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
        aVar.T(0.5f);
        if ("monthly".equals(this.f38829n)) {
            ((m8.d) this.f28066b).f48692c.f48763i.setVisibleXRangeMaximum(7.0f);
        }
        bVar.a2(0);
        f.c(requireContext(), bVar, c.i.Widget_MP_BarDataSet_Primary, G0());
        ((m8.d) this.f28066b).f48692c.f48763i.setData(aVar);
        this.f38825j.C(I1, ((m8.d) this.f28066b).f48692c.f48763i);
        ((m8.d) this.f28066b).f48692c.f48763i.invalidate();
        j2();
    }

    private void d2() {
        if (this.f38831p) {
            ((m8.d) this.f28066b).f48692c.getRoot().setVisibility(0);
            ((m8.d) this.f28066b).f48692c.f48769o.setVisibility(0);
            a2();
        } else if (this.f38830o) {
            ((m8.d) this.f28066b).f48692c.getRoot().setVisibility(0);
            ((m8.d) this.f28066b).f48692c.f48769o.setVisibility(8);
        } else {
            ((m8.d) this.f28066b).f48692c.getRoot().setVisibility(8);
            ((m8.d) this.f28066b).f48692c.f48769o.setVisibility(8);
            return;
        }
        AntivirusReportBean J1 = J1();
        if (J1.getDefense() == null || (J1.getDefense() != null && J1.getDefense().getTotalCount() == 0)) {
            ((m8.d) this.f28066b).f48692c.f48760f.setText(String.valueOf(Character.toChars(Integer.parseInt("270C", 16))));
            ((m8.d) this.f28066b).f48692c.f48760f.append(getString("weekly".equals(this.f38829n) ? c.h.report_protection_no_threats_this_week : c.h.report_protection_no_threats_this_month));
            ((m8.d) this.f28066b).f48692c.f48760f.setVisibility(0);
            ((m8.d) this.f28066b).f48692c.f48768n.setVisibility(8);
            ((m8.d) this.f28066b).f48692c.f48770p.setVisibility(8);
        } else {
            ((m8.d) this.f28066b).f48692c.f48760f.setVisibility(8);
            ((m8.d) this.f28066b).f48692c.f48768n.setVisibility(0);
            ((m8.d) this.f28066b).f48692c.f48768n.setText(com.tplink.apps.extensions.spannable.a.H().g(requireContext(), J1.getDefense().getTotalCount() > 1 ? c.h.report_protection_times_tip : c.h.report_protection_time_tip, String.valueOf(J1.getDefense().getTotalCount()), (int) (requireContext().getResources().getConfiguration().fontScale * 36.0f)));
            if (J1.getDefense().getLastTotalCount() == 0) {
                ((m8.d) this.f28066b).f48692c.f48770p.setVisibility(8);
            } else {
                ((m8.d) this.f28066b).f48692c.f48770p.setVisibility(0);
                k2();
            }
            if (J1.getDefense().getDailyCountList() != null) {
                ((m8.d) this.f28066b).f48692c.f48758d.setVisibility(0);
                ((m8.d) this.f28066b).f48692c.f48763i.setVisibility(0);
                c2();
                return;
            }
        }
        ((m8.d) this.f28066b).f48692c.f48758d.setVisibility(8);
        ((m8.d) this.f28066b).f48692c.f48763i.setVisibility(8);
    }

    private void e2() {
        g.g(((m8.d) this.f28066b).f48692c.f48759e).t().r(new h0(this));
        g.g(((m8.d) this.f28066b).f48692c.f48757c).r(new i0(this));
    }

    private void f2() {
        int i10 = 8;
        if (this.f38831p) {
            ((m8.d) this.f28066b).f48693d.getRoot().setVisibility(8);
            return;
        }
        if (!this.f38825j.y0() || this.f38825j.x0()) {
            ((m8.d) this.f28066b).f48693d.getRoot().setVisibility(0);
        } else {
            ((m8.d) this.f28066b).f48693d.getRoot().setVisibility(8);
        }
        AntivirusReportBean J1 = J1();
        if (J1.getScan() == null || J1.getScan().getScanCount() == 0) {
            ((m8.d) this.f28066b).f48693d.f48782l.setVisibility(0);
            ((m8.d) this.f28066b).f48693d.f48777g.setVisibility(8);
            ((m8.d) this.f28066b).f48693d.f48774d.setVisibility(8);
            ((m8.d) this.f28066b).f48693d.f48780j.setText(String.valueOf(Character.toChars(Integer.parseInt("1F914", 16))));
            ((m8.d) this.f28066b).f48693d.f48780j.append(getString("weekly".equals(this.f38829n) ? c.h.report_security_no_scan_week : c.h.report_security_no_scan_month));
        } else {
            ((m8.d) this.f28066b).f48693d.f48780j.setText(EmojiCompat.b().u("👍"));
            ((m8.d) this.f28066b).f48693d.f48780j.append(getString("weekly".equals(this.f38829n) ? c.h.report_security_well_done_week : c.h.report_security_well_done_month));
            ((m8.d) this.f28066b).f48693d.f48782l.setVisibility(8);
            ((m8.d) this.f28066b).f48693d.f48777g.setVisibility(0);
            ConstraintLayout constraintLayout = ((m8.d) this.f28066b).f48693d.f48774d;
            if (this.f38825j.z0()) {
                i10 = 0;
            }
            constraintLayout.setVisibility(i10);
            ((m8.d) this.f28066b).f48693d.f48779i.setText(R1(J1.getScan().getScanCount(), B0(b.c.colorPrimary)));
            if (this.f38825j.z0()) {
                ((m8.d) this.f28066b).f48693d.f48781k.setText(c.h.report_security_scans);
                ((m8.d) this.f28066b).f48693d.f48776f.setText(R1(J1.getScan().getOptimizationCount(), c.C0338c.color_report_optimization_text));
            } else {
                ((m8.d) this.f28066b).f48693d.f48781k.setText(c.h.report_security_scans);
            }
        }
        ((m8.d) this.f28066b).f48693d.f48772b.setOnClickListener(new g0(this));
    }

    private void g2() {
        g.g(((m8.d) this.f28066b).f48693d.f48781k).t();
    }

    private void h2() {
        com.tplink.apps.feature.report.adapter.d dVar;
        AntivirusReportBean J1 = J1();
        if (J1.getClient() == null || J1.getClient().getNewConnectList() == null || J1.getClient().getNewConnectList().isEmpty() || this.f38831p) {
            ((m8.d) this.f28066b).f48694e.getRoot().setVisibility(8);
            return;
        }
        ((m8.d) this.f28066b).f48694e.getRoot().setVisibility(0);
        List<NewConnectClient> g02 = this.f38825j.g0(J1.getClient().getNewConnectList());
        ((m8.d) this.f28066b).f48694e.f48786d.setText(com.tplink.apps.extensions.spannable.a.H().g(requireContext(), g02.size() > 1 ? c.h.report_security_new_devices_join_tip : c.h.report_security_new_device_join_tip, String.valueOf(g02.size()), (int) (requireContext().getResources().getConfiguration().fontScale * 36.0f)));
        if (g02.size() > 10) {
            dVar = new com.tplink.apps.feature.report.adapter.d(g02.subList(0, 10));
            ((m8.d) this.f28066b).f48694e.f48787e.setVisibility(0);
            ((m8.d) this.f28066b).f48694e.f48787e.setOnClickListener(new e0(this));
        } else {
            dVar = new com.tplink.apps.feature.report.adapter.d(g02);
            ((m8.d) this.f28066b).f48694e.f48787e.setVisibility(8);
        }
        ((m8.d) this.f28066b).f48694e.f48785c.setAdapter(dVar);
    }

    private void i2() {
        g.g(((m8.d) this.f28066b).f48694e.f48784b).t();
    }

    private void j2() {
        T t10 = this.f28066b;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(((m8.d) t10).f48692c.f48763i, (com.tplink.apps.design.chart.a) ((m8.d) t10).f48692c.f48763i.getRenderer(), new e());
        ViewCompat.B1(((m8.d) this.f28066b).f48692c.f48763i, cVar);
        ((m8.d) this.f28066b).f48692c.f48763i.setAccessibilityHelper(cVar);
    }

    private void k2() {
        AntivirusReportBean J1 = J1();
        if (J1.getDefense() == null) {
            J1.setDefense(new AntivirusDefenseBean());
        }
        TextView textView = ((m8.d) this.f28066b).f48692c.f48767m;
        int i10 = c.k.home_care_antivirus_times_num;
        textView.setText(String.format(getString(i10), new Object[]{Integer.valueOf(J1.getDefense().getTotalCount())}));
        ((m8.d) this.f28066b).f48692c.f48765k.setText(String.format(getString(i10), new Object[]{Integer.valueOf(J1.getDefense().getLastTotalCount())}));
        int max = Math.max(J1.getDefense().getLastTotalCount(), J1.getDefense().getTotalCount());
        int b10 = com.tplink.libtputility.platform.a.b(requireContext(), 150.0f);
        ViewGroup.LayoutParams layoutParams = ((m8.d) this.f28066b).f48692c.f48762h.getLayoutParams();
        double d10 = (double) b10;
        double d11 = (double) max;
        layoutParams.width = (int) ((((double) J1.getDefense().getTotalCount()) / d11) * d10 * 0.8d);
        ((m8.d) this.f28066b).f48692c.f48762h.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = ((m8.d) this.f28066b).f48692c.f48761g.getLayoutParams();
        layoutParams2.width = (int) (d10 * (((double) J1.getDefense().getLastTotalCount()) / d11) * 0.8d);
        ((m8.d) this.f28066b).f48692c.f48761g.setLayoutParams(layoutParams2);
    }

    private void l2() {
        d2();
        f2();
        V1();
        h2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m2(BarChart barChart, View view, MotionEvent motionEvent) {
        if ("weekly".equals(this.f38829n)) {
            barChart.getParent().requestDisallowInterceptTouchEvent(false);
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z10 = true;
            if (action == 1) {
                barChart.getParent().requestDisallowInterceptTouchEvent(false);
            } else if (action == 2) {
                if (Math.abs(y10 - this.f38833r) >= Math.abs(x10 - this.f38832q)) {
                    z10 = false;
                }
                barChart.getParent().requestDisallowInterceptTouchEvent(z10);
            }
        } else {
            this.f38832q = motionEvent.getX();
            this.f38833r = motionEvent.getY();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n2() {
        if (((m8.d) this.f28066b).f48691b.f48754i.getVisibility() == 8) {
            return getString(c.h.homecare_report_connected_devices);
        }
        return g.s(getString(c.h.homecare_report_connected_devices), getString(c.k.homecare_example));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int o2(Type type, Type type2) {
        if ("Others".equals(type.getType())) {
            return 1;
        }
        return Integer.compare(type2.getCount(), type.getCount());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p2() {
        if (((m8.d) this.f28066b).f48692c.f48769o.getVisibility() == 8) {
            return getString(c.h.report_threat_prevention);
        }
        return g.s(getString(c.h.report_threat_prevention), getString(c.k.homecare_example));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q2() {
        String[] strArr = {getString(c.h.homecare_report_preventions_this_week), ((m8.d) this.f28066b).f48692c.f48767m.getText().toString()};
        Boolean bool = Boolean.TRUE;
        return g.s(g.t(strArr, bool), g.t(new String[]{getString(c.h.homecare_report_preventions_last_week), ((m8.d) this.f28066b).f48692c.f48765k.getText().toString()}, bool));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.f38836u == null) {
            this.f38836u = new sb.c();
        }
        if (!this.f38836u.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportAntivirusFragment", "lambda$initNetworkScanCard$0", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/security/antivirus_security_detail");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.f38836u == null) {
            this.f38836u = new sb.c();
        }
        if (!this.f38836u.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportAntivirusFragment", "lambda$initNewDeviceCard$1", new Object[]{view}))) {
            t2();
        }
    }

    private void t2() {
        if (isAdded()) {
            String name = HomeCareReportNewDeviceSheetFragment.class.getName();
            if (getChildFragmentManager().s0(name) == null) {
                new HomeCareReportNewDeviceSheetFragment().show(getChildFragmentManager(), name);
            }
        }
    }

    private Calendar u2(Calendar calendar) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b7.b.t0(calendar.getTimeInMillis()));
        return instance;
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public m8.d q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return m8.d.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f38825j = (HomecareAviraReportViewModel) new w0(requireActivity()).a(HomecareAviraReportViewModel.class);
        Y1();
        l2();
        g2();
        e2();
        U1();
        i2();
        if (g.E(requireContext())) {
            H1();
        }
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((m8.d) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}
