package com.github.mikephil.charting.data;

import android.annotation.TargetApi;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.k;
import java.util.List;
import m2.g;

public abstract class n<T extends Entry> extends o<T> implements g<T> {
    private int C = Color.rgb(140, 234, 255);
    protected Drawable D;
    private int E = 85;
    private float F = 2.5f;
    private boolean G = false;

    public n(List<T> list, String str) {
        super(list, str);
    }

    public boolean C0() {
        return this.G;
    }

    public void M0(boolean z10) {
        this.G = z10;
    }

    /* access modifiers changed from: protected */
    public void a2(n nVar) {
        super.S1(nVar);
        nVar.G = this.G;
        nVar.E = this.E;
        nVar.C = this.C;
        nVar.D = this.D;
        nVar.F = this.F;
    }

    public void b2(int i10) {
        this.E = i10;
    }

    public void c2(int i10) {
        this.C = i10;
        this.D = null;
    }

    @TargetApi(18)
    public void d2(Drawable drawable) {
        this.D = drawable;
    }

    public int e() {
        return this.E;
    }

    public int e0() {
        return this.C;
    }

    public void e2(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.F = k.e(f10);
    }

    public float i() {
        return this.F;
    }

    public Drawable t() {
        return this.D;
    }
}
