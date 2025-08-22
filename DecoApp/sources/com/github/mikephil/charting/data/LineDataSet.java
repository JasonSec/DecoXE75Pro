package com.github.mikephil.charting.data;

import android.content.Context;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.util.Log;
import com.github.mikephil.charting.formatter.c;
import com.github.mikephil.charting.utils.a;
import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;
import m2.f;

public class LineDataSet extends n<Entry> implements f {
    private Mode H = Mode.LINEAR;
    private List<Integer> I = null;
    private int J = -1;
    private float K = 8.0f;
    private float L = 4.0f;
    private float M = 0.2f;
    private DashPathEffect N = null;
    private com.github.mikephil.charting.formatter.f O = new c();
    private boolean P = true;
    private boolean Q = true;

    public enum Mode {
        LINEAR,
        STEPPED,
        CUBIC_BEZIER,
        HORIZONTAL_BEZIER
    }

    public LineDataSet(List<Entry> list, String str) {
        super(list, str);
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.clear();
        this.I.add(Integer.valueOf(Color.rgb(140, 234, 255)));
    }

    public float B0() {
        return this.K;
    }

    public DataSet<Entry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((Entry) this.f20562s.get(i10)).m());
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, o());
        f2(lineDataSet);
        return lineDataSet;
    }

    @Deprecated
    public boolean Z() {
        return this.H == Mode.STEPPED;
    }

    public Mode a() {
        return this.H;
    }

    public int d0() {
        return this.I.size();
    }

    public int e1(int i10) {
        return this.I.get(i10).intValue();
    }

    /* access modifiers changed from: protected */
    public void f2(LineDataSet lineDataSet) {
        super.a2(lineDataSet);
        lineDataSet.I = this.I;
        lineDataSet.J = this.J;
        lineDataSet.L = this.L;
        lineDataSet.K = this.K;
        lineDataSet.M = this.M;
        lineDataSet.N = this.N;
        lineDataSet.Q = this.Q;
        lineDataSet.P = this.Q;
        lineDataSet.O = this.O;
        lineDataSet.H = this.H;
    }

    public void g2() {
        this.N = null;
    }

    public boolean h1() {
        return this.P;
    }

    public void h2(float f10, float f11, float f12) {
        this.N = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    public List<Integer> i2() {
        return this.I;
    }

    public com.github.mikephil.charting.formatter.f j0() {
        return this.O;
    }

    public float j1() {
        return this.L;
    }

    @Deprecated
    public float j2() {
        return B0();
    }

    @Deprecated
    public boolean k() {
        return this.H == Mode.CUBIC_BEZIER;
    }

    public void k2() {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.clear();
    }

    public boolean l() {
        return this.N != null;
    }

    public void l2(int i10) {
        k2();
        this.I.add(Integer.valueOf(i10));
    }

    public void m2(List<Integer> list) {
        this.I = list;
    }

    public int n() {
        return this.J;
    }

    public void n2(int... iArr) {
        this.I = a.c(iArr);
    }

    public void o2(int[] iArr, Context context) {
        List<Integer> list = this.I;
        if (list == null) {
            list = new ArrayList<>();
        }
        list.clear();
        for (int color : iArr) {
            list.add(Integer.valueOf(context.getResources().getColor(color)));
        }
        this.I = list;
    }

    public void p2(int i10) {
        this.J = i10;
    }

    public boolean q1() {
        return this.Q;
    }

    public void q2(float f10) {
        if (f10 >= 0.5f) {
            this.L = k.e(f10);
        } else {
            Log.e("LineDataSet", "Circle radius cannot be < 0.5");
        }
    }

    public float r() {
        return this.M;
    }

    public void r2(float f10) {
        if (f10 >= 1.0f) {
            this.K = k.e(f10);
        } else {
            Log.e("LineDataSet", "Circle radius cannot be < 1");
        }
    }

    @Deprecated
    public void s2(float f10) {
        r2(f10);
    }

    public void t2(float f10) {
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f10 < 0.05f) {
            f10 = 0.05f;
        }
        this.M = f10;
    }

    public void u2(boolean z10) {
        this.Q = z10;
    }

    public DashPathEffect v0() {
        return this.N;
    }

    public void v2(boolean z10) {
        this.P = z10;
    }

    public void w2(com.github.mikephil.charting.formatter.f fVar) {
        if (fVar == null) {
            fVar = new c();
        }
        this.O = fVar;
    }

    public void x2(Mode mode) {
        this.H = mode;
    }
}
