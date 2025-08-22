package com.github.mikephil.charting.data;

import android.graphics.Color;
import com.github.mikephil.charting.data.Entry;
import java.util.List;
import m2.b;
import tj.a;

public abstract class d<T extends Entry> extends DataSet<T> implements b<T> {

    /* renamed from: x  reason: collision with root package name */
    protected int f20575x = Color.rgb(255, a.B, 115);

    public d(List<T> list, String str) {
        super(list, str);
    }

    /* access modifiers changed from: protected */
    public void Q1(d dVar) {
        super.M1(dVar);
        dVar.f20575x = this.f20575x;
    }

    public void R1(int i10) {
        this.f20575x = i10;
    }

    public int d1() {
        return this.f20575x;
    }
}
