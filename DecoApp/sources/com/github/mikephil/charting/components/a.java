package com.github.mikephil.charting.components;

import android.graphics.DashPathEffect;
import android.util.Log;
import com.github.mikephil.charting.formatter.b;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;

public abstract class a extends b {
    protected boolean A = false;
    protected boolean B = true;
    protected float C = 0.0f;
    protected float D = 0.0f;
    protected boolean E = false;
    protected boolean F = false;
    public float G = 0.0f;
    public float H = 0.0f;
    public float I = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    protected l f20511g;

    /* renamed from: h  reason: collision with root package name */
    private int f20512h = -7829368;

    /* renamed from: i  reason: collision with root package name */
    private float f20513i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f20514j = -7829368;

    /* renamed from: k  reason: collision with root package name */
    private float f20515k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    public float[] f20516l = new float[0];

    /* renamed from: m  reason: collision with root package name */
    public float[] f20517m = new float[0];

    /* renamed from: n  reason: collision with root package name */
    public int f20518n;

    /* renamed from: o  reason: collision with root package name */
    public int f20519o;

    /* renamed from: p  reason: collision with root package name */
    private int f20520p = 6;

    /* renamed from: q  reason: collision with root package name */
    protected float f20521q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f20522r = false;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f20523s = false;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f20524t = true;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f20525u = true;

    /* renamed from: v  reason: collision with root package name */
    protected boolean f20526v = true;

    /* renamed from: w  reason: collision with root package name */
    protected boolean f20527w = false;

    /* renamed from: x  reason: collision with root package name */
    private DashPathEffect f20528x = null;

    /* renamed from: y  reason: collision with root package name */
    private DashPathEffect f20529y = null;

    /* renamed from: z  reason: collision with root package name */
    protected List<LimitLine> f20530z;

    public a() {
        this.f20535e = k.e(10.0f);
        this.f20532b = k.e(5.0f);
        this.f20533c = k.e(5.0f);
        this.f20530z = new ArrayList();
    }

    public DashPathEffect A() {
        return this.f20529y;
    }

    public float B() {
        return this.f20513i;
    }

    public int C() {
        return this.f20520p;
    }

    public List<LimitLine> D() {
        return this.f20530z;
    }

    public String E() {
        String str = "";
        for (int i10 = 0; i10 < this.f20516l.length; i10++) {
            String x10 = x(i10);
            if (x10 != null && str.length() < x10.length()) {
                str = x10;
            }
        }
        return str;
    }

    public float F() {
        return this.D;
    }

    public float G() {
        return this.C;
    }

    public l H() {
        l lVar = this.f20511g;
        if (lVar == null || ((lVar instanceof b) && ((b) lVar).l() != this.f20519o)) {
            this.f20511g = new b(this.f20519o);
        }
        return this.f20511g;
    }

    public boolean I() {
        return this.f20528x != null;
    }

    public boolean J() {
        return this.F;
    }

    public boolean K() {
        return this.E;
    }

    public boolean L() {
        return this.f20527w && this.f20518n > 0;
    }

    public boolean M() {
        return this.f20525u;
    }

    public boolean N() {
        return this.B;
    }

    public boolean O() {
        return this.f20524t;
    }

    public boolean P() {
        return this.f20526v;
    }

    public boolean Q() {
        return this.A;
    }

    public boolean R() {
        return this.f20523s;
    }

    public boolean S() {
        return this.f20522r;
    }

    public boolean T() {
        return this.f20529y != null;
    }

    public void U() {
        this.f20530z.clear();
    }

    public void V(LimitLine limitLine) {
        this.f20530z.remove(limitLine);
    }

    public void W() {
        this.F = false;
    }

    public void X() {
        this.E = false;
    }

    public void Y(int i10) {
        this.f20514j = i10;
    }

    public void Z(DashPathEffect dashPathEffect) {
        this.f20528x = dashPathEffect;
    }

    public void a0(float f10) {
        this.f20515k = k.e(f10);
    }

    @Deprecated
    public void b0(float f10) {
        c0(f10);
    }

    public void c0(float f10) {
        this.F = true;
        this.G = f10;
        this.I = Math.abs(f10 - this.H);
    }

    @Deprecated
    public void d0(float f10) {
        e0(f10);
    }

    public void e0(float f10) {
        this.E = true;
        this.H = f10;
        this.I = Math.abs(this.G - f10);
    }

    public void f0(boolean z10) {
        this.f20527w = z10;
    }

    public void g0(boolean z10) {
        this.f20525u = z10;
    }

    public void h0(boolean z10) {
        this.f20524t = z10;
    }

    public void i0(boolean z10) {
        this.B = z10;
    }

    public void j0(boolean z10) {
        this.f20526v = z10;
    }

    public void k0(boolean z10) {
        this.A = z10;
    }

    public void l0(float f10) {
        this.f20521q = f10;
        this.f20522r = true;
    }

    public void m(LimitLine limitLine) {
        this.f20530z.add(limitLine);
        if (this.f20530z.size() > 6) {
            Log.e("MPAndroiChart", "Warning! You have more than 6 LimitLines on your axis, do you really want that?");
        }
    }

    public void m0(boolean z10) {
        this.f20522r = z10;
    }

    public void n(float f10, float f11) {
        float f12 = this.E ? this.H : f10 - this.C;
        float f13 = this.F ? this.G : f11 + this.D;
        if (Math.abs(f13 - f12) == 0.0f) {
            f13 += 1.0f;
            f12 -= 1.0f;
        }
        this.H = f12;
        this.G = f13;
        this.I = Math.abs(f13 - f12);
    }

    public void n0(int i10) {
        this.f20512h = i10;
    }

    public void o() {
        this.f20528x = null;
    }

    public void o0(DashPathEffect dashPathEffect) {
        this.f20529y = dashPathEffect;
    }

    public void p() {
        this.f20529y = null;
    }

    public void p0(float f10) {
        this.f20513i = k.e(f10);
    }

    public void q(float f10, float f11, float f12) {
        this.f20528x = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    public void q0(int i10) {
        if (i10 > 25) {
            i10 = 25;
        }
        if (i10 < 2) {
            i10 = 2;
        }
        this.f20520p = i10;
        this.f20523s = false;
    }

    public void r(float f10, float f11, float f12) {
        this.f20529y = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    public void r0(int i10, boolean z10) {
        q0(i10);
        this.f20523s = z10;
    }

    public int s() {
        return this.f20514j;
    }

    public void s0(float f10) {
        this.D = f10;
    }

    public DashPathEffect t() {
        return this.f20528x;
    }

    public void t0(float f10) {
        this.C = f10;
    }

    public float u() {
        return this.f20515k;
    }

    public void u0(l lVar) {
        if (lVar == null) {
            lVar = new b(this.f20519o);
        }
        this.f20511g = lVar;
    }

    public float v() {
        return this.G;
    }

    public float w() {
        return this.H;
    }

    public String x(int i10) {
        return (i10 < 0 || i10 >= this.f20516l.length) ? "" : H().c(this.f20516l[i10], this);
    }

    public float y() {
        return this.f20521q;
    }

    public int z() {
        return this.f20512h;
    }
}
