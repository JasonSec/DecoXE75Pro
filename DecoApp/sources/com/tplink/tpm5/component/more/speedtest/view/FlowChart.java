package com.tplink.tpm5.component.more.speedtest.view;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.util.n;
import androidx.core.view.ViewCompat;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.design.chart.i;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.d;
import gk.vj;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FlowChart extends TPConstraintCardView {
    /* access modifiers changed from: private */
    public Context E3;
    private m E4;
    private float G5;
    private int G6;
    /* access modifiers changed from: private */
    public final vj M3;
    private m M4;
    private int M5;
    private i P7;
    private float S4;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            FlowChart.this.d0(gVar.k() == 0);
        }
    }

    class b extends l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f65269a;

        b(List list) {
            this.f65269a = list;
        }

        public String h(float f10) {
            int i10 = (int) f10;
            return i10 < this.f65269a.size() ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "M/dd"), Locale.getDefault()).format(((n) this.f65269a.get(i10)).f9452a) : "";
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            return FlowChart.this.V((double) f10);
        }
    }

    class d implements i.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f65272a;

        d(List list) {
            this.f65272a = list;
        }

        @NonNull
        public String a(int i10) {
            if (((m) FlowChart.this.M3.f85982b.getData()).m() <= 0) {
                return "";
            }
            List N1 = ((LineDataSet) ((m) FlowChart.this.M3.f85982b.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return "";
            }
            Entry entry = (Entry) N1.get(i10);
            float o10 = entry.o();
            float d10 = entry.d();
            if (i10 != 0) {
                return FlowChart.this.T(o10, d10, this.f65272a);
            }
            if (FlowChart.this.M3.f85983c.getSelectedTabPosition() == 0) {
                return g.s(FlowChart.this.T(o10, d10, this.f65272a), FlowChart.this.E3.getString(R.string.speed_test_axis_download_description));
            }
            return g.s(FlowChart.this.T(o10, d10, this.f65272a), FlowChart.this.E3.getString(R.string.speed_test_axis_upload_description));
        }
    }

    public FlowChart(Context context) {
        this(context, (AttributeSet) null);
    }

    public FlowChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialCardViewStyle);
    }

    public FlowChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.P7 = null;
        this.E3 = context;
        this.M3 = vj.a(LayoutInflater.from(context).inflate(R.layout.layout_flow_chart, this));
        b0();
        X();
    }

    /* access modifiers changed from: private */
    public String T(float f10, float f11, List<n<Long, n<Long, Long>>> list) {
        int i10 = (int) f10;
        return g.s(i10 < list.size() ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM dd"), Locale.getDefault()).format(list.get(i10).f9452a) : "", g.t(new String[]{V((double) f11), q7.t(this.E3, this.M3.f85984d.getText().toString())}, Boolean.TRUE));
    }

    private float U(float f10) {
        return ((float) Math.ceil((double) ((((double) f10) > 1.0E-5d ? f10 * 1.25f : 2.0f) / 2.0f))) * 2.0f;
    }

    /* access modifiers changed from: private */
    public String V(double d10) {
        if (d10 < 1.0E-5d) {
            return String.valueOf(0);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        double pow = Math.pow(10.0d, (double) ((float) (3 - ((int) Math.ceil(Math.log10(d10))))));
        return decimalFormat.format(((double) Math.round(((double) Math.round((d10 * pow) * 10.0d)) / 10.0d)) / pow);
    }

    private long W(long j10) {
        if (j10 < 1000) {
            return 1;
        }
        if (j10 < 1000000) {
            return 1000;
        }
        return j10 < 1000000000 ? 1000000 : 1000000000;
    }

    private void X() {
        this.M3.f85982b.setDrawBorders(false);
        this.M3.f85982b.getLegend().g(false);
        this.M3.f85982b.getDescription().g(false);
        this.M3.f85982b.setExtraBottomOffset(10.0f);
        this.M3.f85982b.setDoubleTapToZoomEnabled(false);
        this.M3.f85982b.setPinchZoom(false);
        XAxis xAxis = this.M3.f85982b.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(-0.5f);
        xAxis.l0(1.0f);
        xAxis.r0(5, false);
        xAxis.h(ContextCompat.getColor(this.E3, R.color.tpds_color_text_color_secondary));
        xAxis.i(12.0f);
        xAxis.r(com.tplink.tpm5.widget.chart.c.e(4.0f), com.tplink.tpm5.widget.chart.c.e(4.0f), 0.0f);
        this.M3.f85982b.setVisibleXRangeMaximum(5.0f);
        com.tplink.tpm5.widget.chart.b.a(this.E3, xAxis, d.s.Widget_Mesh_BarChart_Axis);
        YAxis axisLeft = this.M3.f85982b.getAxisLeft();
        axisLeft.e0(0.0f);
        axisLeft.T0(20.0f);
        axisLeft.h0(true);
        axisLeft.r0(3, true);
        axisLeft.h(ContextCompat.getColor(this.E3, R.color.tpds_color_text_color_secondary));
        axisLeft.i(12.0f);
        axisLeft.g(true);
        this.M3.f85982b.getAxisRight().g(false);
        com.tplink.tpm5.widget.chart.b.a(this.E3, axisLeft, d.s.Widget_Mesh_BarChart_Axis);
    }

    private m Y(List<Entry> list) {
        LineDataSet lineDataSet = new LineDataSet(list, "");
        lineDataSet.u2(true);
        lineDataSet.r2(6.0f);
        lineDataSet.q2(3.0f);
        lineDataSet.x2(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.e2(2.0f);
        lineDataSet.w1(ik.b.c(this.E3, R.color.tpds_color_primary));
        lineDataSet.l2(ik.b.c(this.E3, R.color.tpds_color_surface));
        lineDataSet.p2(ik.b.c(this.E3, R.color.tpds_color_primary));
        lineDataSet.M0(false);
        lineDataSet.W(true);
        lineDataSet.H(12.0f);
        lineDataSet.w0(ik.b.c(this.E3, R.color.tpds_color_primary));
        lineDataSet.W1(false);
        lineDataSet.N0(new c());
        return new m(lineDataSet);
    }

    private void Z(List<n<Long, n<Long, Long>>> list) {
        if (list != null && !list.isEmpty()) {
            XAxis xAxis = this.M3.f85982b.getXAxis();
            xAxis.r0(Math.max(5, list.size()), false);
            xAxis.c0(((float) list.size()) - 0.499f);
            xAxis.u0(new b(list));
            long j10 = 0;
            long j11 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                j10 = Math.max(j10, ((Long) ((n) list.get(i10).f9453b).f9452a).longValue());
                j11 = Math.max(j11, ((Long) ((n) list.get(i10).f9453b).f9453b).longValue());
            }
            int i11 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            int i12 = R.string.common_unit_mbps_title;
            this.M5 = i11 > 0 ? FlowUnitUtils.m(j10) : R.string.common_unit_mbps_title;
            if (j11 > 0) {
                i12 = FlowUnitUtils.m(j11);
            }
            this.G6 = i12;
            float W = (float) W(j10);
            float W2 = (float) W(j11);
            this.S4 = U(((float) j10) / W);
            this.G5 = U(((float) j11) / W2);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 0; i13 < list.size(); i13++) {
                float f10 = (float) i13;
                arrayList.add(new Entry(f10, ((float) ((Long) ((n) list.get(i13).f9453b).f9452a).longValue()) / W));
                arrayList2.add(new Entry(f10, ((float) ((Long) ((n) list.get(i13).f9453b).f9453b).longValue()) / W2));
            }
            this.E4 = Y(arrayList);
            this.M4 = Y(arrayList2);
        }
    }

    private void a0(List<n<Long, n<Long, Long>>> list) {
        i iVar = new i(this.M3.f85982b, new d(list));
        ViewCompat.B1(this.M3.f85982b, iVar);
        this.P7 = iVar;
    }

    private void b0() {
        if (this.M3.f85983c.getTabCount() == 0) {
            TabLayout tabLayout = this.M3.f85983c;
            tabLayout.i(tabLayout.I().C(R.string.common_download));
            TabLayout tabLayout2 = this.M3.f85983c;
            tabLayout2.i(tabLayout2.I().C(R.string.common_upload));
            this.M3.f85983c.t();
            this.M3.f85983c.h(new a());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0() {
        this.P7.H0(0);
    }

    /* access modifiers changed from: private */
    public void d0(boolean z10) {
        if (this.M4 != null && this.E4 != null) {
            this.M3.f85982b.getAxisLeft().c0(z10 ? this.G5 : this.S4);
            this.M3.f85984d.setText(z10 ? this.G6 : this.M5);
            this.M3.f85982b.setData(z10 ? this.M4 : this.E4);
            this.M3.f85982b.setVisibleXRangeMaximum(4.5f);
            this.M3.f85982b.invalidate();
            if (this.P7 != null) {
                this.M3.f85982b.post(new a(this));
            }
        }
    }

    public void e0(List<n<Long, n<Long, Long>>> list) {
        Z(list);
        a0(list);
        d0(this.M3.f85983c.getSelectedTabPosition() == 0);
    }
}
