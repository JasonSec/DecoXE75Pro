package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.util.Log;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class f extends g {

    /* renamed from: g  reason: collision with root package name */
    protected List<g> f20742g = new ArrayList(5);

    /* renamed from: h  reason: collision with root package name */
    protected WeakReference<Chart> f20743h;

    /* renamed from: i  reason: collision with root package name */
    protected List<d> f20744i = new ArrayList();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20745a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder[] r0 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20745a = r0
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder r1 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.BAR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20745a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder r1 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.BUBBLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20745a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder r1 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.LINE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f20745a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder r1 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.CANDLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f20745a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.github.mikephil.charting.charts.CombinedChart$DrawOrder r1 = com.github.mikephil.charting.charts.CombinedChart.DrawOrder.SCATTER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.f.a.<clinit>():void");
        }
    }

    public f(CombinedChart combinedChart, com.github.mikephil.charting.animation.a aVar, l lVar) {
        super(aVar, lVar);
        this.f20743h = new WeakReference<>(combinedChart);
        l();
    }

    public void b(Canvas canvas) {
        for (g b10 : this.f20742g) {
            b10.b(canvas);
        }
    }

    public void c(Canvas canvas) {
        for (g c10 : this.f20742g) {
            c10.c(canvas);
        }
    }

    public void d(Canvas canvas, d[] dVarArr) {
        Chart chart = this.f20743h.get();
        if (chart != null) {
            for (g next : this.f20742g) {
                Object barData = next instanceof b ? ((b) next).f20721h.getBarData() : next instanceof j ? ((j) next).f20762i.getLineData() : next instanceof e ? ((e) next).f20736i.getCandleData() : next instanceof p ? ((p) next).f20801i.getScatterData() : next instanceof d ? ((d) next).f20732h.getBubbleData() : null;
                int indexOf = barData == null ? -1 : ((com.github.mikephil.charting.data.l) chart.getData()).Q().indexOf(barData);
                this.f20744i.clear();
                for (d dVar : dVarArr) {
                    if (dVar.c() == indexOf || dVar.c() == -1) {
                        this.f20744i.add(dVar);
                    }
                }
                List<d> list = this.f20744i;
                next.d(canvas, (d[]) list.toArray(new d[list.size()]));
            }
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        Log.e(Chart.G, "Erroneous call to drawValue() in CombinedChartRenderer!");
    }

    public void f(Canvas canvas) {
        for (g f10 : this.f20742g) {
            f10.f(canvas);
        }
    }

    public void j() {
        for (g j10 : this.f20742g) {
            j10.j();
        }
    }

    public void l() {
        Object obj;
        List<g> list;
        this.f20742g.clear();
        CombinedChart combinedChart = (CombinedChart) this.f20743h.get();
        if (combinedChart != null) {
            for (CombinedChart.DrawOrder ordinal : combinedChart.getDrawOrder()) {
                int i10 = a.f20745a[ordinal.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                if (i10 == 5 && combinedChart.getScatterData() != null) {
                                    list = this.f20742g;
                                    obj = new p(combinedChart, this.f20746b, this.f20800a);
                                }
                            } else if (combinedChart.getCandleData() != null) {
                                list = this.f20742g;
                                obj = new e(combinedChart, this.f20746b, this.f20800a);
                            }
                        } else if (combinedChart.getLineData() != null) {
                            list = this.f20742g;
                            obj = new j(combinedChart, this.f20746b, this.f20800a);
                        }
                    } else if (combinedChart.getBubbleData() != null) {
                        list = this.f20742g;
                        obj = new d(combinedChart, this.f20746b, this.f20800a);
                    }
                } else if (combinedChart.getBarData() != null) {
                    list = this.f20742g;
                    obj = new b(combinedChart, this.f20746b, this.f20800a);
                }
                list.add(obj);
            }
        }
    }

    public g m(int i10) {
        if (i10 >= this.f20742g.size() || i10 < 0) {
            return null;
        }
        return this.f20742g.get(i10);
    }

    public List<g> n() {
        return this.f20742g;
    }

    public void o(List<g> list) {
        this.f20742g = list;
    }
}
