package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.a;
import com.github.mikephil.charting.data.g;
import com.github.mikephil.charting.data.i;
import com.github.mikephil.charting.data.l;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.data.s;
import com.github.mikephil.charting.highlight.c;
import com.github.mikephil.charting.highlight.d;
import l2.f;
import m2.b;

public class CombinedChart extends BarLineChartBase<l> implements f {

    /* renamed from: ad  reason: collision with root package name */
    private boolean f20449ad = true;

    /* renamed from: ed  reason: collision with root package name */
    protected boolean f20450ed = false;

    /* renamed from: fd  reason: collision with root package name */
    private boolean f20451fd = false;

    /* renamed from: gd  reason: collision with root package name */
    protected DrawOrder[] f20452gd;

    public enum DrawOrder {
        BAR,
        BUBBLE,
        LINE,
        CANDLE,
        SCATTER
    }

    public CombinedChart(Context context) {
        super(context);
    }

    public CombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CombinedChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20452gd = new DrawOrder[]{DrawOrder.BAR, DrawOrder.BUBBLE, DrawOrder.LINE, DrawOrder.CANDLE, DrawOrder.SCATTER};
        setHighlighter(new c(this, this));
        setHighlightFullBarEnabled(true);
        this.f20438r = new com.github.mikephil.charting.renderer.f(this, this.f20441u, this.f20440t);
    }

    public boolean b() {
        return this.f20449ad;
    }

    public boolean c() {
        return this.f20450ed;
    }

    public boolean e() {
        return this.f20451fd;
    }

    public a getBarData() {
        T t10 = this.f20422b;
        if (t10 == null) {
            return null;
        }
        return ((l) t10).R();
    }

    public g getBubbleData() {
        T t10 = this.f20422b;
        if (t10 == null) {
            return null;
        }
        return ((l) t10).S();
    }

    public i getCandleData() {
        T t10 = this.f20422b;
        if (t10 == null) {
            return null;
        }
        return ((l) t10).T();
    }

    public l getCombinedData() {
        return (l) this.f20422b;
    }

    public DrawOrder[] getDrawOrder() {
        return this.f20452gd;
    }

    public m getLineData() {
        T t10 = this.f20422b;
        if (t10 == null) {
            return null;
        }
        return ((l) t10).X();
    }

    public s getScatterData() {
        T t10 = this.f20422b;
        if (t10 == null) {
            return null;
        }
        return ((l) t10).Y();
    }

    public void setData(l lVar) {
        super.setData(lVar);
        setHighlighter(new c(this, this));
        ((com.github.mikephil.charting.renderer.f) this.f20438r).l();
        this.f20438r.j();
    }

    public void setDrawBarShadow(boolean z10) {
        this.f20451fd = z10;
    }

    public void setDrawOrder(DrawOrder[] drawOrderArr) {
        if (drawOrderArr != null && drawOrderArr.length > 0) {
            this.f20452gd = drawOrderArr;
        }
    }

    public void setDrawValueAboveBar(boolean z10) {
        this.f20449ad = z10;
    }

    public void setHighlightFullBarEnabled(boolean z10) {
        this.f20450ed = z10;
    }

    /* access modifiers changed from: protected */
    public void v(Canvas canvas) {
        if (this.D != null && K() && W()) {
            int i10 = 0;
            while (true) {
                d[] dVarArr = this.A;
                if (i10 < dVarArr.length) {
                    d dVar = dVarArr[i10];
                    b<? extends Entry> W = ((l) this.f20422b).W(dVar);
                    Entry s10 = ((l) this.f20422b).s(dVar);
                    if (s10 != null && ((float) W.g(s10)) <= ((float) W.f1()) * this.f20441u.h()) {
                        float[] y10 = y(dVar);
                        if (this.f20440t.G(y10[0], y10[1])) {
                            this.D.c(s10, dVar);
                            this.D.a(canvas, y10[0], y10[1]);
                        }
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public d x(float f10, float f11) {
        if (this.f20422b == null) {
            Log.e(Chart.G, "Can't select by touch. No data set.");
            return null;
        }
        d a10 = getHighlighter().a(f10, f11);
        return (a10 == null || !c()) ? a10 : new d(a10.h(), a10.j(), a10.i(), a10.k(), a10.d(), -1, a10.b());
    }
}
