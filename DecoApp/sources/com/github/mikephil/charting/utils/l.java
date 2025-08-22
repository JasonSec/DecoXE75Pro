package com.github.mikephil.charting.utils;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;

public class l {

    /* renamed from: a  reason: collision with root package name */
    protected final Matrix f20884a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    protected RectF f20885b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    protected float f20886c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    protected float f20887d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f20888e = 1.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f20889f = Float.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    private float f20890g = 1.0f;

    /* renamed from: h  reason: collision with root package name */
    private float f20891h = Float.MAX_VALUE;

    /* renamed from: i  reason: collision with root package name */
    private float f20892i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private float f20893j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f20894k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    private float f20895l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    private float f20896m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    private float f20897n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    protected float[] f20898o = new float[9];

    /* renamed from: p  reason: collision with root package name */
    protected Matrix f20899p = new Matrix();

    /* renamed from: q  reason: collision with root package name */
    protected final float[] f20900q = new float[9];

    public float A() {
        return this.f20895l;
    }

    public boolean B() {
        return this.f20887d > 0.0f && this.f20886c > 0.0f;
    }

    public boolean C() {
        return this.f20896m <= 0.0f && this.f20897n <= 0.0f;
    }

    public boolean D() {
        return E() && F();
    }

    public boolean E() {
        float f10 = this.f20892i;
        float f11 = this.f20890g;
        return f10 <= f11 && f11 <= 1.0f;
    }

    public boolean F() {
        float f10 = this.f20893j;
        float f11 = this.f20888e;
        return f10 <= f11 && f11 <= 1.0f;
    }

    public boolean G(float f10, float f11) {
        return L(f10) && M(f11);
    }

    public boolean H(float f10) {
        return this.f20885b.bottom >= ((float) ((int) (f10 * 100.0f))) / 100.0f;
    }

    public boolean I(float f10) {
        return this.f20885b.left <= f10 + 1.0f;
    }

    public boolean J(float f10) {
        return this.f20885b.right >= (((float) ((int) (f10 * 100.0f))) / 100.0f) - 1.0f;
    }

    public boolean K(float f10) {
        return this.f20885b.top <= f10;
    }

    public boolean L(float f10) {
        return I(f10) && J(f10);
    }

    public boolean M(float f10) {
        return K(f10) && H(f10);
    }

    public void N(Matrix matrix, RectF rectF) {
        float f10;
        float f11;
        matrix.getValues(this.f20900q);
        float[] fArr = this.f20900q;
        float f12 = fArr[2];
        float f13 = fArr[0];
        float f14 = fArr[5];
        float f15 = fArr[4];
        this.f20892i = Math.min(Math.max(this.f20890g, f13), this.f20891h);
        this.f20893j = Math.min(Math.max(this.f20888e, f15), this.f20889f);
        if (rectF != null) {
            f11 = rectF.width();
            f10 = rectF.height();
        } else {
            f11 = 0.0f;
            f10 = 0.0f;
        }
        this.f20894k = Math.min(Math.max(f12, ((-f11) * (this.f20892i - 1.0f)) - this.f20896m), this.f20896m);
        float max = Math.max(Math.min(f14, (f10 * (this.f20893j - 1.0f)) + this.f20897n), -this.f20897n);
        this.f20895l = max;
        float[] fArr2 = this.f20900q;
        fArr2[2] = this.f20894k;
        fArr2[0] = this.f20892i;
        fArr2[5] = max;
        fArr2[4] = this.f20893j;
        matrix.setValues(fArr2);
    }

    public float O() {
        return this.f20887d - this.f20885b.bottom;
    }

    public float P() {
        return this.f20885b.left;
    }

    public float Q() {
        return this.f20886c - this.f20885b.right;
    }

    public float R() {
        return this.f20885b.top;
    }

    public Matrix S(Matrix matrix, View view, boolean z10) {
        this.f20884a.set(matrix);
        N(this.f20884a, this.f20885b);
        if (z10) {
            view.invalidate();
        }
        matrix.set(this.f20884a);
        return matrix;
    }

    public void T(Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postScale(1.0f, 1.0f, 0.0f, 0.0f);
    }

    public void U(float f10, float f11, float f12, float f13) {
        this.f20885b.set(f10, f11, this.f20886c - f12, this.f20887d - f13);
    }

    public void V(float f10, float f11) {
        float P = P();
        float R = R();
        float Q = Q();
        float O = O();
        this.f20887d = f11;
        this.f20886c = f10;
        U(P, R, Q, O);
    }

    public void W(float f10) {
        this.f20896m = k.e(f10);
    }

    public void X(float f10) {
        this.f20897n = k.e(f10);
    }

    public void Y(float f10) {
        if (f10 == 0.0f) {
            f10 = Float.MAX_VALUE;
        }
        this.f20891h = f10;
        N(this.f20884a, this.f20885b);
    }

    public void Z(float f10) {
        if (f10 == 0.0f) {
            f10 = Float.MAX_VALUE;
        }
        this.f20889f = f10;
        N(this.f20884a, this.f20885b);
    }

    public boolean a() {
        return this.f20892i < this.f20891h;
    }

    public void a0(float f10, float f11) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f11 == 0.0f) {
            f11 = Float.MAX_VALUE;
        }
        this.f20890g = f10;
        this.f20891h = f11;
        N(this.f20884a, this.f20885b);
    }

    public boolean b() {
        return this.f20893j < this.f20889f;
    }

    public void b0(float f10, float f11) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f11 == 0.0f) {
            f11 = Float.MAX_VALUE;
        }
        this.f20888e = f10;
        this.f20889f = f11;
        N(this.f20884a, this.f20885b);
    }

    public boolean c() {
        return this.f20892i > this.f20890g;
    }

    public void c0(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        this.f20890g = f10;
        N(this.f20884a, this.f20885b);
    }

    public boolean d() {
        return this.f20893j > this.f20888e;
    }

    public void d0(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        this.f20888e = f10;
        N(this.f20884a, this.f20885b);
    }

    public void e(float[] fArr, View view) {
        Matrix matrix = this.f20899p;
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postTranslate(-(fArr[0] - P()), -(fArr[1] - R()));
        S(matrix, view, true);
    }

    public Matrix e0(float f10, float f11) {
        Matrix matrix = new Matrix();
        g0(f10, f11, matrix);
        return matrix;
    }

    public float f() {
        return this.f20885b.bottom;
    }

    public Matrix f0(float f10, float f11, float f12, float f13) {
        Matrix matrix = new Matrix();
        matrix.set(this.f20884a);
        matrix.setScale(f10, f11, f12, f13);
        return matrix;
    }

    public float g() {
        return this.f20885b.height();
    }

    public void g0(float f10, float f11, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.setScale(f10, f11);
    }

    public float h() {
        return this.f20885b.left;
    }

    public Matrix h0(float[] fArr) {
        Matrix matrix = new Matrix();
        i0(fArr, matrix);
        return matrix;
    }

    public float i() {
        return this.f20885b.right;
    }

    public void i0(float[] fArr, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postTranslate(-(fArr[0] - P()), -(fArr[1] - R()));
    }

    public float j() {
        return this.f20885b.top;
    }

    public Matrix j0(float f10, float f11) {
        Matrix matrix = new Matrix();
        m0(f10, f11, matrix);
        return matrix;
    }

    public float k() {
        return this.f20885b.width();
    }

    public Matrix k0(float f10, float f11, float f12, float f13) {
        Matrix matrix = new Matrix();
        l0(f10, f11, f12, f13, matrix);
        return matrix;
    }

    public Matrix l() {
        Matrix matrix = new Matrix();
        m(matrix);
        return matrix;
    }

    public void l0(float f10, float f11, float f12, float f13, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postScale(f10, f11, f12, f13);
    }

    public void m(Matrix matrix) {
        this.f20890g = 1.0f;
        this.f20888e = 1.0f;
        matrix.set(this.f20884a);
        float[] fArr = this.f20898o;
        for (int i10 = 0; i10 < 9; i10++) {
            fArr[i10] = 0.0f;
        }
        matrix.getValues(fArr);
        fArr[2] = 0.0f;
        fArr[5] = 0.0f;
        fArr[0] = 1.0f;
        fArr[4] = 1.0f;
        matrix.setValues(fArr);
    }

    public void m0(float f10, float f11, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postScale(f10, f11);
    }

    public float n() {
        return this.f20887d;
    }

    public Matrix n0(float f10, float f11) {
        Matrix matrix = new Matrix();
        o0(f10, f11, matrix);
        return matrix;
    }

    public float o() {
        return this.f20886c;
    }

    public void o0(float f10, float f11, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postScale(1.4f, 1.4f, f10, f11);
    }

    public g p() {
        return g.c(this.f20885b.centerX(), this.f20885b.centerY());
    }

    public Matrix p0(float f10, float f11) {
        Matrix matrix = new Matrix();
        q0(f10, f11, matrix);
        return matrix;
    }

    public RectF q() {
        return this.f20885b;
    }

    public void q0(float f10, float f11, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f20884a);
        matrix.postScale(0.7f, 0.7f, f10, f11);
    }

    public Matrix r() {
        return this.f20884a;
    }

    public float s() {
        return this.f20891h;
    }

    public float t() {
        return this.f20889f;
    }

    public float u() {
        return this.f20890g;
    }

    public float v() {
        return this.f20888e;
    }

    public float w() {
        return this.f20892i;
    }

    public float x() {
        return this.f20893j;
    }

    public float y() {
        return Math.min(this.f20885b.width(), this.f20885b.height());
    }

    public float z() {
        return this.f20894k;
    }
}
