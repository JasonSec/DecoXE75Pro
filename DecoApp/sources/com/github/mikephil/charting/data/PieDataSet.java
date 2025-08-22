package com.github.mikephil.charting.data;

import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;
import m2.i;

public class PieDataSet extends DataSet<PieEntry> implements i {
    private ValuePosition A;
    private ValuePosition B;
    private boolean C;
    private int D;
    private float E;
    private float F;
    private float G;
    private float H;
    private boolean I;

    /* renamed from: x  reason: collision with root package name */
    private float f20568x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private boolean f20569y;

    /* renamed from: z  reason: collision with root package name */
    private float f20570z = 18.0f;

    public enum ValuePosition {
        INSIDE_SLICE,
        OUTSIDE_SLICE
    }

    public PieDataSet(List<PieEntry> list, String str) {
        super(list, str);
        ValuePosition valuePosition = ValuePosition.INSIDE_SLICE;
        this.A = valuePosition;
        this.B = valuePosition;
        this.C = false;
        this.D = -16777216;
        this.E = 1.0f;
        this.F = 75.0f;
        this.G = 0.3f;
        this.H = 0.4f;
        this.I = true;
    }

    public int D0() {
        return this.D;
    }

    public ValuePosition G0() {
        return this.A;
    }

    public float K() {
        return this.H;
    }

    public DataSet<PieEntry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((PieEntry) this.f20562s.get(i10)).m());
        }
        PieDataSet pieDataSet = new PieDataSet(arrayList, o());
        R1(pieDataSet);
        return pieDataSet;
    }

    public float Q() {
        return this.f20570z;
    }

    public ValuePosition Q0() {
        return this.B;
    }

    /* access modifiers changed from: protected */
    /* renamed from: Q1 */
    public void I1(PieEntry pieEntry) {
        if (pieEntry != null) {
            K1(pieEntry);
        }
    }

    public boolean R0() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    public void R1(PieDataSet pieDataSet) {
        super.M1(pieDataSet);
    }

    public void S1(boolean z10) {
        this.f20569y = z10;
    }

    public void T1(float f10) {
        this.f20570z = k.e(f10);
    }

    public void U1(float f10) {
        if (f10 > 20.0f) {
            f10 = 20.0f;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.f20568x = k.e(f10);
    }

    public boolean V0() {
        return this.C;
    }

    public void V1(boolean z10) {
        this.C = z10;
    }

    public void W1(int i10) {
        this.D = i10;
    }

    public void X1(float f10) {
        this.G = f10;
    }

    public void Y1(float f10) {
        this.F = f10;
    }

    public void Z1(float f10) {
        this.H = f10;
    }

    public float a1() {
        return this.F;
    }

    public void a2(boolean z10) {
        this.I = z10;
    }

    public void b2(float f10) {
        this.E = f10;
    }

    public void c2(ValuePosition valuePosition) {
        this.A = valuePosition;
    }

    public void d2(ValuePosition valuePosition) {
        this.B = valuePosition;
    }

    public float f0() {
        return this.f20568x;
    }

    public boolean v() {
        return this.f20569y;
    }

    public float y() {
        return this.E;
    }

    public float z() {
        return this.G;
    }
}
