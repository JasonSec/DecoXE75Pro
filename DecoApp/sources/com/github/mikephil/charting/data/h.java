package com.github.mikephil.charting.data;

import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;
import m2.c;

public class h extends d<BubbleEntry> implements c {
    private float A = 2.5f;

    /* renamed from: y  reason: collision with root package name */
    protected float f20604y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f20605z = true;

    public h(List<BubbleEntry> list, String str) {
        super(list, str);
    }

    public void F0(float f10) {
        this.A = k.e(f10);
    }

    public DataSet<BubbleEntry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((BubbleEntry) this.f20562s.get(i10)).m());
        }
        h hVar = new h(arrayList, o());
        T1(hVar);
        return hVar;
    }

    public float R() {
        return this.A;
    }

    /* access modifiers changed from: protected */
    /* renamed from: S1 */
    public void I1(BubbleEntry bubbleEntry) {
        super.I1(bubbleEntry);
        float t10 = bubbleEntry.t();
        if (t10 > this.f20604y) {
            this.f20604y = t10;
        }
    }

    /* access modifiers changed from: protected */
    public void T1(h hVar) {
        hVar.A = this.A;
        hVar.f20605z = this.f20605z;
    }

    public void U1(boolean z10) {
        this.f20605z = z10;
    }

    public boolean c0() {
        return this.f20605z;
    }

    public float getMaxSize() {
        return this.f20604y;
    }
}
