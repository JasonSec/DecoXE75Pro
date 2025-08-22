package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.view.TPBarChartDateMarkerView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import o8.n;
import pb.b;

public class t0 extends RecyclerView.Adapter<f> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f39202a;

    /* renamed from: b  reason: collision with root package name */
    private final a.e f39203b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f39204c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public AntivirusModelDetail f39205d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f39206e;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f39207a;

        a(f fVar) {
            this.f39207a = fVar;
        }

        public void onGlobalLayout() {
            float max = Math.max(Math.min(((float) t0.this.f39205d.getCountInRecent7days()) / ((float) t0.this.f39205d.getTotal()), 1.0f), 0.1f);
            this.f39207a.I.f49385h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f39207a.I.f49385h.getLayoutParams().width = (int) (((float) this.f39207a.I.f49381d.getWidth()) * max);
            this.f39207a.I.f49385h.requestLayout();
        }
    }

    class b extends h {
        b() {
        }

        public String h(float f10) {
            return b7.b.b((int) (6.0f - f10));
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            return String.valueOf((int) f10);
        }
    }

    class d extends l {
        d() {
        }

        public String h(float f10) {
            return String.valueOf(f10);
        }
    }

    class e implements c.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f39212a;

        e(f fVar) {
            this.f39212a = fVar;
        }

        @NonNull
        public String a(int i10) {
            if (((com.github.mikephil.charting.data.a) this.f39212a.I.f49386i.getData()).m() <= 0) {
                return "";
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) this.f39212a.I.f49386i.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return "";
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            return t0.this.j(barEntry.o(), (int) barEntry.d());
        }
    }

    static class f extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final n I;

        public f(n nVar) {
            super(nVar.getRoot());
            this.I = nVar;
        }
    }

    public t0(Context context, a.e eVar, boolean z10) {
        this.f39202a = context;
        this.f39203b = eVar;
        this.f39204c = z10;
    }

    /* access modifiers changed from: private */
    public String j(float f10, int i10) {
        String str;
        StringBuilder sb2;
        String str2;
        String c10 = b7.b.c((int) (6.0f - f10));
        if (i10 != 0) {
            if (i10 == 1) {
                sb2.append(this.f39202a.getString(c.f.security_scan_web_protection_title));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str2 = this.f39202a.getString(c.k.home_care_antivirus_time_num, new Object[]{Integer.valueOf(i10)});
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f39202a.getString(c.f.security_scan_web_protection_title));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str2 = this.f39202a.getString(c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf(i10)});
            }
            sb2.append(str2);
            str = sb2.toString();
        } else {
            str = "";
        }
        return g.s(c10, str);
    }

    private int k() {
        int i10 = 0;
        for (Integer intValue : this.f39205d.getSecurityEvents()) {
            int intValue2 = intValue.intValue();
            if (intValue2 > i10) {
                i10 = intValue2;
            }
        }
        return i10;
    }

    private int l() {
        return Math.max(4, ((int) Math.ceil((double) (((float) k()) / 4.0f))) * 4);
    }

    private void m(f fVar) {
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(fVar.I.f49386i, (com.tplink.apps.design.chart.a) fVar.I.f49386i.getRenderer(), new e(fVar));
        ViewCompat.B1(fVar.I.f49386i, cVar);
        fVar.I.f49386i.setAccessibilityHelper(cVar);
    }

    private void n(f fVar) {
        BarChart barChart = fVar.I.f49386i;
        barChart.getLegend().g(false);
        barChart.setTouchEnabled(true);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        TPBarChartDateMarkerView tPBarChartDateMarkerView = new TPBarChartDateMarkerView(this.f39202a);
        tPBarChartDateMarkerView.setResourcesDelegate(this.f39203b);
        tPBarChartDateMarkerView.setChartView(barChart);
        barChart.setMarker(tPBarChartDateMarkerView);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r((float) com.tplink.libtputility.platform.a.b(this.f39202a, 4.0f), (float) com.tplink.libtputility.platform.a.b(this.f39202a, 4.0f), 0.0f);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.c0(7.0f);
        xAxis.f0(true);
        xAxis.h0(false);
        Context context = this.f39202a;
        int i10 = b.e.tpds_gray_dark_alpha_40;
        xAxis.h(ContextCompat.getColor(context, i10));
        xAxis.u0(new b());
        com.tplink.apps.design.chart.f.a(this.f39202a, xAxis, c.l.Widget_MP_BarChart_Axis);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.h0(false);
        axisLeft.e0(0.0f);
        axisLeft.c0((float) l());
        axisLeft.r0(5, true);
        axisLeft.h(ContextCompat.getColor(this.f39202a, i10));
        axisLeft.Y(ContextCompat.getColor(this.f39202a, c.d.color_report_barchart_dash_line));
        axisLeft.u0(new c());
        YAxis axisRight = barChart.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f39205d.getSecurityEvents().size(); i11++) {
            arrayList.add(new BarEntry(((float) i11) + 0.5f, (float) this.f39205d.getSecurityEvents().get(i11).intValue()));
        }
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "");
        com.tplink.apps.design.chart.f.c(this.f39202a, bVar, c.g.Widget_MP_Antivirus_BarDataSet, this.f39203b);
        com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
        aVar.L(new d());
        aVar.J(false);
        j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        jVar.r(k.e(4.0f));
        barChart.setRenderer(jVar);
        barChart.setData(aVar);
        barChart.O();
        barChart.invalidate();
        m(fVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o() {
        return this.f39202a.getString(c.f.mp_security_learn_more);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(f fVar) {
        Context context = this.f39202a;
        int i10 = c.f.mp_security_web_protection_time;
        return g.s(this.f39202a.getString(c.f.web_protection_last_week_days), context.getString(i10, new Object[]{fVar.I.f49387j.getText().toString()}), this.f39202a.getString(c.f.web_protection_in_total), this.f39202a.getString(i10, new Object[]{fVar.I.f49382e.getText().toString()}));
    }

    private void t(f fVar) {
        fVar.I.f49389l.setVisibility(0);
        fVar.I.f49393p.setVisibility(8);
        fVar.I.f49397t.setVisibility(8);
    }

    private void u(f fVar) {
        int i10;
        TextView textView;
        fVar.I.f49395r.setText(String.valueOf(this.f39205d.getTotal()));
        if (this.f39205d.getTotal() == 1) {
            textView = fVar.I.f49398u;
            i10 = c.f.web_protection_time_total;
        } else {
            textView = fVar.I.f49398u;
            i10 = c.f.web_protection_times_total;
        }
        textView.setText(i10);
        fVar.I.f49389l.setVisibility(8);
        fVar.I.f49393p.setVisibility(0);
        fVar.I.f49397t.setVisibility(8);
    }

    private void x(f fVar) {
        String str;
        TextView textView;
        String str2;
        TextView textView2;
        fVar.I.f49385h.getViewTreeObserver().addOnGlobalLayoutListener(new a(fVar));
        if (this.f39205d.getCountInRecent7days() == 1) {
            textView = fVar.I.f49387j;
            str = this.f39202a.getString(c.k.home_care_antivirus_time_num, new Object[]{Integer.valueOf(this.f39205d.getCountInRecent7days())});
        } else {
            textView = fVar.I.f49387j;
            str = this.f39202a.getString(c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf(this.f39205d.getCountInRecent7days())});
        }
        textView.setText(str);
        if (this.f39205d.getTotal() == 1) {
            textView2 = fVar.I.f49382e;
            str2 = this.f39202a.getString(c.k.home_care_antivirus_time_num, new Object[]{Integer.valueOf(this.f39205d.getTotal())});
        } else {
            textView2 = fVar.I.f49382e;
            str2 = this.f39202a.getString(c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf(this.f39205d.getTotal())});
        }
        textView2.setText(str2);
        n(fVar);
        fVar.I.f49389l.setVisibility(8);
        fVar.I.f49393p.setVisibility(8);
        fVar.I.f49397t.setVisibility(0);
        g.g(fVar.I.f49384g).t();
        g.g(fVar.I.f49379b).r(new q0(this, fVar));
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: r */
    public void onBindViewHolder(@NonNull f fVar, int i10) {
        if (this.f39205d != null) {
            fVar.I.f49394q.setVisibility(this.f39204c ? 0 : 8);
            int total = this.f39205d.getTotal();
            if (this.f39205d.getCountInRecent7days() != 0) {
                x(fVar);
            } else if (total != 0) {
                u(fVar);
            } else {
                t(fVar);
            }
            fVar.I.f49394q.setOnClickListener(this.f39206e);
            g.g(fVar.I.f49394q).g().r(new r0(this));
            g.g(fVar.I.f49388k).r(new s0(fVar));
        }
    }

    @NonNull
    /* renamed from: s */
    public f onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new f(n.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void v(View.OnClickListener onClickListener) {
        this.f39206e = onClickListener;
    }

    public void w(boolean z10) {
        this.f39204c = z10;
        notifyDataSetChanged();
    }

    public void y(AntivirusModelDetail antivirusModelDetail) {
        this.f39205d = antivirusModelDetail;
        notifyDataSetChanged();
    }
}
