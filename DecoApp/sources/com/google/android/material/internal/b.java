package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.text.c0;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import com.google.android.material.color.n;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.google.android.material.resources.a;
import com.google.android.material.resources.d;
import com.google.android.material.resources.i;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {

    /* renamed from: u0  reason: collision with root package name */
    private static final boolean f24026u0 = false;

    /* renamed from: v0  reason: collision with root package name */
    private static final String f24027v0 = "CollapsingTextHelper";

    /* renamed from: w0  reason: collision with root package name */
    private static final String f24028w0 = "…";

    /* renamed from: x0  reason: collision with root package name */
    private static final float f24029x0 = 0.5f;

    /* renamed from: y0  reason: collision with root package name */
    private static final boolean f24030y0 = false;
    @NonNull

    /* renamed from: z0  reason: collision with root package name */
    private static final Paint f24031z0 = null;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private com.google.android.material.resources.a D;
    private com.google.android.material.resources.a E;
    private TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    @Nullable
    private CharSequence G;
    @Nullable
    private CharSequence H;
    private boolean I;
    private boolean J = true;
    private boolean K;
    @Nullable
    private Bitmap L;
    private Paint M;
    private float N;
    private float O;
    private float P;
    private float Q;
    private float R;
    private int S;
    private int[] T;
    private boolean U;
    @NonNull
    private final TextPaint V;
    @NonNull
    private final TextPaint W;
    private TimeInterpolator X;
    private TimeInterpolator Y;
    private float Z;

    /* renamed from: a  reason: collision with root package name */
    private final View f24032a;

    /* renamed from: a0  reason: collision with root package name */
    private float f24033a0;

    /* renamed from: b  reason: collision with root package name */
    private float f24034b;

    /* renamed from: b0  reason: collision with root package name */
    private float f24035b0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24036c;

    /* renamed from: c0  reason: collision with root package name */
    private ColorStateList f24037c0;

    /* renamed from: d  reason: collision with root package name */
    private float f24038d;

    /* renamed from: d0  reason: collision with root package name */
    private float f24039d0;

    /* renamed from: e  reason: collision with root package name */
    private float f24040e;

    /* renamed from: e0  reason: collision with root package name */
    private float f24041e0;

    /* renamed from: f  reason: collision with root package name */
    private int f24042f;

    /* renamed from: f0  reason: collision with root package name */
    private float f24043f0;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final Rect f24044g;

    /* renamed from: g0  reason: collision with root package name */
    private ColorStateList f24045g0;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final Rect f24046h;

    /* renamed from: h0  reason: collision with root package name */
    private float f24047h0;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final RectF f24048i;

    /* renamed from: i0  reason: collision with root package name */
    private float f24049i0;

    /* renamed from: j  reason: collision with root package name */
    private int f24050j = 16;

    /* renamed from: j0  reason: collision with root package name */
    private float f24051j0;

    /* renamed from: k  reason: collision with root package name */
    private int f24052k = 16;

    /* renamed from: k0  reason: collision with root package name */
    private StaticLayout f24053k0;

    /* renamed from: l  reason: collision with root package name */
    private float f24054l = 15.0f;

    /* renamed from: l0  reason: collision with root package name */
    private float f24055l0;

    /* renamed from: m  reason: collision with root package name */
    private float f24056m = 15.0f;

    /* renamed from: m0  reason: collision with root package name */
    private float f24057m0;

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f24058n;

    /* renamed from: n0  reason: collision with root package name */
    private float f24059n0;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f24060o;

    /* renamed from: o0  reason: collision with root package name */
    private CharSequence f24061o0;

    /* renamed from: p  reason: collision with root package name */
    private int f24062p;

    /* renamed from: p0  reason: collision with root package name */
    private int f24063p0 = 1;

    /* renamed from: q  reason: collision with root package name */
    private float f24064q;

    /* renamed from: q0  reason: collision with root package name */
    private float f24065q0 = 0.0f;

    /* renamed from: r  reason: collision with root package name */
    private float f24066r;

    /* renamed from: r0  reason: collision with root package name */
    private float f24067r0 = 1.0f;

    /* renamed from: s  reason: collision with root package name */
    private float f24068s;

    /* renamed from: s0  reason: collision with root package name */
    private int f24069s0 = StaticLayoutBuilderCompat.f23994o;

    /* renamed from: t  reason: collision with root package name */
    private float f24070t;
    @Nullable

    /* renamed from: t0  reason: collision with root package name */
    private x f24071t0;

    /* renamed from: u  reason: collision with root package name */
    private float f24072u;

    /* renamed from: v  reason: collision with root package name */
    private float f24073v;

    /* renamed from: w  reason: collision with root package name */
    private Typeface f24074w;

    /* renamed from: x  reason: collision with root package name */
    private Typeface f24075x;

    /* renamed from: y  reason: collision with root package name */
    private Typeface f24076y;

    /* renamed from: z  reason: collision with root package name */
    private Typeface f24077z;

    class a implements a.C0265a {
        a() {
        }

        public void a(Typeface typeface) {
            b.this.n0(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.b$b  reason: collision with other inner class name */
    class C0263b implements a.C0265a {
        C0263b() {
        }

        public void a(Typeface typeface) {
            b.this.y0(typeface);
        }
    }

    public b(View view) {
        this.f24032a = view;
        TextPaint textPaint = new TextPaint(129);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.f24046h = new Rect();
        this.f24044g = new Rect();
        this.f24048i = new RectF();
        this.f24040e = e();
        a0(view.getContext().getResources().getConfiguration());
    }

    private void E0(float f10) {
        h(f10);
        boolean z10 = f24026u0 && this.N != 1.0f;
        this.K = z10;
        if (z10) {
            n();
        }
        ViewCompat.n1(this.f24032a);
    }

    private Layout.Alignment N() {
        int d10 = d0.d(this.f24050j, this.I ? 1 : 0) & 7;
        return d10 != 1 ? d10 != 5 ? this.I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    private void Q(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f24056m);
        textPaint.setTypeface(this.f24074w);
        textPaint.setLetterSpacing(this.f24047h0);
    }

    private boolean Q0() {
        return this.f24063p0 > 1 && (!this.I || this.f24036c) && !this.K;
    }

    private void R(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f24054l);
        textPaint.setTypeface(this.f24077z);
        textPaint.setLetterSpacing(this.f24049i0);
    }

    private void T(float f10) {
        if (this.f24036c) {
            this.f24048i.set(f10 < this.f24040e ? this.f24044g : this.f24046h);
            return;
        }
        this.f24048i.left = Z((float) this.f24044g.left, (float) this.f24046h.left, f10, this.X);
        this.f24048i.top = Z(this.f24064q, this.f24066r, f10, this.X);
        this.f24048i.right = Z((float) this.f24044g.right, (float) this.f24046h.right, f10, this.X);
        this.f24048i.bottom = Z((float) this.f24044g.bottom, (float) this.f24046h.bottom, f10, this.X);
    }

    private static boolean U(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean V() {
        return ViewCompat.Z(this.f24032a) == 1;
    }

    private boolean Y(@NonNull CharSequence charSequence, boolean z10) {
        return (z10 ? c0.f9338d : c0.f9337c).a(charSequence, 0, charSequence.length());
    }

    private static float Z(float f10, float f11, float f12, @Nullable TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return com.google.android.material.animation.b.a(f10, f11, f12);
    }

    @ColorInt
    private static int a(@ColorInt int i10, @ColorInt int i11, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((((float) Color.alpha(i10)) * f11) + (((float) Color.alpha(i11)) * f10)), Math.round((((float) Color.red(i10)) * f11) + (((float) Color.red(i11)) * f10)), Math.round((((float) Color.green(i10)) * f11) + (((float) Color.green(i11)) * f10)), Math.round((((float) Color.blue(i10)) * f11) + (((float) Color.blue(i11)) * f10)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0105  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(boolean r10) {
        /*
            r9 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r9.i(r0, r10)
            java.lang.CharSequence r0 = r9.H
            if (r0 == 0) goto L_0x001c
            android.text.StaticLayout r1 = r9.f24053k0
            if (r1 == 0) goto L_0x001c
            android.text.TextPaint r2 = r9.V
            int r1 = r1.getWidth()
            float r1 = (float) r1
            android.text.TextUtils$TruncateAt r3 = r9.F
            java.lang.CharSequence r0 = android.text.TextUtils.ellipsize(r0, r2, r1, r3)
            r9.f24061o0 = r0
        L_0x001c:
            java.lang.CharSequence r0 = r9.f24061o0
            r1 = 0
            if (r0 == 0) goto L_0x002a
            android.text.TextPaint r2 = r9.V
            float r0 = r9.b0(r2, r0)
            r9.f24055l0 = r0
            goto L_0x002c
        L_0x002a:
            r9.f24055l0 = r1
        L_0x002c:
            int r0 = r9.f24052k
            boolean r2 = r9.I
            int r0 = androidx.core.view.d0.d(r0, r2)
            r2 = r0 & 112(0x70, float:1.57E-43)
            r3 = 80
            r4 = 48
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 == r4) goto L_0x0066
            if (r2 == r3) goto L_0x0059
            android.text.TextPaint r2 = r9.V
            float r2 = r2.descent()
            android.text.TextPaint r6 = r9.V
            float r6 = r6.ascent()
            float r2 = r2 - r6
            float r2 = r2 / r5
            android.graphics.Rect r6 = r9.f24046h
            int r6 = r6.centerY()
            float r6 = (float) r6
            float r6 = r6 - r2
            r9.f24066r = r6
            goto L_0x006d
        L_0x0059:
            android.graphics.Rect r2 = r9.f24046h
            int r2 = r2.bottom
            float r2 = (float) r2
            android.text.TextPaint r6 = r9.V
            float r6 = r6.ascent()
            float r2 = r2 + r6
            goto L_0x006b
        L_0x0066:
            android.graphics.Rect r2 = r9.f24046h
            int r2 = r2.top
            float r2 = (float) r2
        L_0x006b:
            r9.f24066r = r2
        L_0x006d:
            r2 = 8388615(0x800007, float:1.1754953E-38)
            r0 = r0 & r2
            r6 = 5
            r7 = 1
            if (r0 == r7) goto L_0x0085
            if (r0 == r6) goto L_0x007d
            android.graphics.Rect r0 = r9.f24046h
            int r0 = r0.left
            float r0 = (float) r0
            goto L_0x0090
        L_0x007d:
            android.graphics.Rect r0 = r9.f24046h
            int r0 = r0.right
            float r0 = (float) r0
            float r8 = r9.f24055l0
            goto L_0x008f
        L_0x0085:
            android.graphics.Rect r0 = r9.f24046h
            int r0 = r0.centerX()
            float r0 = (float) r0
            float r8 = r9.f24055l0
            float r8 = r8 / r5
        L_0x008f:
            float r0 = r0 - r8
        L_0x0090:
            r9.f24070t = r0
            r9.i(r1, r10)
            android.text.StaticLayout r10 = r9.f24053k0
            if (r10 == 0) goto L_0x009f
            int r10 = r10.getHeight()
            float r10 = (float) r10
            goto L_0x00a0
        L_0x009f:
            r10 = r1
        L_0x00a0:
            android.text.StaticLayout r0 = r9.f24053k0
            if (r0 == 0) goto L_0x00ae
            int r8 = r9.f24063p0
            if (r8 <= r7) goto L_0x00ae
            int r0 = r0.getWidth()
            float r1 = (float) r0
            goto L_0x00b8
        L_0x00ae:
            java.lang.CharSequence r0 = r9.H
            if (r0 == 0) goto L_0x00b8
            android.text.TextPaint r1 = r9.V
            float r1 = r9.b0(r1, r0)
        L_0x00b8:
            android.text.StaticLayout r0 = r9.f24053k0
            if (r0 == 0) goto L_0x00c1
            int r0 = r0.getLineCount()
            goto L_0x00c2
        L_0x00c1:
            r0 = 0
        L_0x00c2:
            r9.f24062p = r0
            int r0 = r9.f24050j
            boolean r8 = r9.I
            int r0 = androidx.core.view.d0.d(r0, r8)
            r8 = r0 & 112(0x70, float:1.57E-43)
            if (r8 == r4) goto L_0x00ec
            if (r8 == r3) goto L_0x00de
            float r10 = r10 / r5
            android.graphics.Rect r3 = r9.f24044g
            int r3 = r3.centerY()
            float r3 = (float) r3
            float r3 = r3 - r10
        L_0x00db:
            r9.f24064q = r3
            goto L_0x00f3
        L_0x00de:
            android.graphics.Rect r3 = r9.f24044g
            int r3 = r3.bottom
            float r3 = (float) r3
            float r3 = r3 - r10
            android.text.TextPaint r10 = r9.V
            float r10 = r10.descent()
            float r3 = r3 + r10
            goto L_0x00db
        L_0x00ec:
            android.graphics.Rect r10 = r9.f24044g
            int r10 = r10.top
            float r10 = (float) r10
            r9.f24064q = r10
        L_0x00f3:
            r10 = r0 & r2
            if (r10 == r7) goto L_0x0105
            if (r10 == r6) goto L_0x00ff
            android.graphics.Rect r10 = r9.f24044g
            int r10 = r10.left
            float r10 = (float) r10
            goto L_0x010e
        L_0x00ff:
            android.graphics.Rect r10 = r9.f24044g
            int r10 = r10.right
            float r10 = (float) r10
            goto L_0x010d
        L_0x0105:
            android.graphics.Rect r10 = r9.f24044g
            int r10 = r10.centerX()
            float r10 = (float) r10
            float r1 = r1 / r5
        L_0x010d:
            float r10 = r10 - r1
        L_0x010e:
            r9.f24068s = r10
            r9.j()
            float r10 = r9.f24034b
            r9.E0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.b.b(boolean):void");
    }

    private float b0(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private void c() {
        g(this.f24034b);
    }

    private float d(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        float f11 = this.f24040e;
        return f10 <= f11 ? com.google.android.material.animation.b.b(1.0f, 0.0f, this.f24038d, f11, f10) : com.google.android.material.animation.b.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private float e() {
        float f10 = this.f24038d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private static boolean e0(@NonNull Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private boolean f(@NonNull CharSequence charSequence) {
        boolean V2 = V();
        return this.J ? Y(charSequence, V2) : V2;
    }

    private void g(float f10) {
        float f11;
        T(f10);
        if (!this.f24036c) {
            this.f24072u = Z(this.f24068s, this.f24070t, f10, this.X);
            this.f24073v = Z(this.f24064q, this.f24066r, f10, this.X);
            E0(f10);
            f11 = f10;
        } else if (f10 < this.f24040e) {
            this.f24072u = this.f24068s;
            this.f24073v = this.f24064q;
            E0(0.0f);
            f11 = 0.0f;
        } else {
            this.f24072u = this.f24070t;
            this.f24073v = this.f24066r - ((float) Math.max(0, this.f24042f));
            E0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = com.google.android.material.animation.b.f22512b;
        j0(1.0f - Z(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        u0(Z(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f24060o != this.f24058n) {
            this.V.setColor(a(y(), w(), f11));
        } else {
            this.V.setColor(w());
        }
        float f12 = this.f24047h0;
        float f13 = this.f24049i0;
        if (f12 != f13) {
            this.V.setLetterSpacing(Z(f13, f12, f10, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f12);
        }
        this.P = Z(this.f24039d0, this.Z, f10, (TimeInterpolator) null);
        this.Q = Z(this.f24041e0, this.f24033a0, f10, (TimeInterpolator) null);
        this.R = Z(this.f24043f0, this.f24035b0, f10, (TimeInterpolator) null);
        int a10 = a(x(this.f24045g0), x(this.f24037c0), f10);
        this.S = a10;
        this.V.setShadowLayer(this.P, this.Q, this.R, a10);
        if (this.f24036c) {
            this.V.setAlpha((int) (d(f10) * ((float) this.V.getAlpha())));
        }
        ViewCompat.n1(this.f24032a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.G != null) {
            float width = (float) this.f24046h.width();
            float width2 = (float) this.f24044g.width();
            if (U(f10, 1.0f)) {
                f12 = this.f24056m;
                f11 = this.f24047h0;
                this.N = 1.0f;
                typeface = this.f24074w;
            } else {
                float f13 = this.f24054l;
                float f14 = this.f24049i0;
                Typeface typeface2 = this.f24077z;
                if (U(f10, 0.0f)) {
                    this.N = 1.0f;
                } else {
                    this.N = Z(this.f24054l, this.f24056m, f10, this.Y) / this.f24054l;
                }
                float f15 = this.f24056m / this.f24054l;
                width = (!z10 && width2 * f15 > width) ? Math.min(width / f15, width2) : width2;
                f12 = f13;
                f11 = f14;
                typeface = typeface2;
            }
            int i10 = 1;
            boolean z11 = false;
            if (width > 0.0f) {
                boolean z12 = this.O != f12;
                boolean z13 = this.f24051j0 != f11;
                boolean z14 = this.C != typeface;
                StaticLayout staticLayout = this.f24053k0;
                boolean z15 = z12 || z13 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.U;
                this.O = f12;
                this.f24051j0 = f11;
                this.C = typeface;
                this.U = false;
                TextPaint textPaint = this.V;
                if (this.N != 1.0f) {
                    z11 = true;
                }
                textPaint.setLinearText(z11);
                z11 = z15;
            }
            if (this.H == null || z11) {
                this.V.setTextSize(this.O);
                this.V.setTypeface(this.C);
                this.V.setLetterSpacing(this.f24051j0);
                this.I = f(this.G);
                if (Q0()) {
                    i10 = this.f24063p0;
                }
                StaticLayout k10 = k(i10, width, this.I);
                this.f24053k0 = k10;
                this.H = k10.getText();
            }
        }
    }

    private void j() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private void j0(float f10) {
        this.f24057m0 = f10;
        ViewCompat.n1(this.f24032a);
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        StaticLayout staticLayout;
        Layout.Alignment alignment;
        if (i10 == 1) {
            try {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e10) {
                Log.e(f24027v0, e10.getCause().getMessage(), e10);
                staticLayout = null;
            }
        } else {
            alignment = N();
        }
        staticLayout = StaticLayoutBuilderCompat.c(this.G, this.V, (int) f10).e(this.F).i(z10).d(alignment).h(false).k(i10).j(this.f24065q0, this.f24067r0).g(this.f24069s0).m(this.f24071t0).a();
        return (StaticLayout) r.l(staticLayout);
    }

    private void m(@NonNull Canvas canvas, float f10, float f11) {
        int alpha = this.V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f24036c) {
            this.V.setAlpha((int) (this.f24059n0 * ((float) alpha)));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.V;
                textPaint.setShadowLayer(this.P, this.Q, this.R, n.a(this.S, textPaint.getAlpha()));
            }
            Canvas canvas2 = canvas;
            this.f24053k0.draw(canvas);
        } else {
            Canvas canvas3 = canvas;
        }
        if (!this.f24036c) {
            this.V.setAlpha((int) (this.f24057m0 * ((float) alpha)));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, n.a(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f24053k0.getLineBaseline(0);
        CharSequence charSequence = this.f24061o0;
        float f12 = (float) lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.V);
        if (i10 >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (!this.f24036c) {
            String trim = this.f24061o0.toString().trim();
            if (trim.endsWith(f24028w0)) {
                trim = trim.substring(0, trim.length() - 1);
            }
            String str = trim;
            this.V.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.f24053k0.getLineEnd(0), str.length()), 0.0f, f12, this.V);
        }
    }

    private void n() {
        if (this.L == null && !this.f24044g.isEmpty() && !TextUtils.isEmpty(this.H)) {
            g(0.0f);
            int width = this.f24053k0.getWidth();
            int height = this.f24053k0.getHeight();
            if (width > 0 && height > 0) {
                this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.f24053k0.draw(new Canvas(this.L));
                if (this.M == null) {
                    this.M = new Paint(3);
                }
            }
        }
    }

    private boolean o0(Typeface typeface) {
        com.google.android.material.resources.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f24076y == typeface) {
            return false;
        }
        this.f24076y = typeface;
        Typeface b10 = i.b(this.f24032a.getContext().getResources().getConfiguration(), typeface);
        this.f24075x = b10;
        if (b10 == null) {
            b10 = this.f24076y;
        }
        this.f24074w = b10;
        return true;
    }

    private float s(int i10, int i11) {
        return (i11 == 17 || (i11 & 7) == 1) ? (((float) i10) / 2.0f) - (this.f24055l0 / 2.0f) : ((i11 & d0.f9815c) == 8388613 || (i11 & 5) == 5) ? this.I ? (float) this.f24046h.left : ((float) this.f24046h.right) - this.f24055l0 : this.I ? ((float) this.f24046h.right) - this.f24055l0 : (float) this.f24046h.left;
    }

    private float t(@NonNull RectF rectF, int i10, int i11) {
        return (i11 == 17 || (i11 & 7) == 1) ? (((float) i10) / 2.0f) + (this.f24055l0 / 2.0f) : ((i11 & d0.f9815c) == 8388613 || (i11 & 5) == 5) ? this.I ? rectF.left + this.f24055l0 : (float) this.f24046h.right : this.I ? (float) this.f24046h.right : rectF.left + this.f24055l0;
    }

    private void u0(float f10) {
        this.f24059n0 = f10;
        ViewCompat.n1(this.f24032a);
    }

    @ColorInt
    private int x(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    @ColorInt
    private int y() {
        return x(this.f24058n);
    }

    private boolean z0(Typeface typeface) {
        com.google.android.material.resources.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.B == typeface) {
            return false;
        }
        this.B = typeface;
        Typeface b10 = i.b(this.f24032a.getContext().getResources().getConfiguration(), typeface);
        this.A = b10;
        if (b10 == null) {
            b10 = this.B;
        }
        this.f24077z = b10;
        return true;
    }

    public ColorStateList A() {
        return this.f24058n;
    }

    public void A0(float f10) {
        float d10 = x.a.d(f10, 0.0f, 1.0f);
        if (d10 != this.f24034b) {
            this.f24034b = d10;
            c();
        }
    }

    public float B() {
        R(this.W);
        return (-this.W.ascent()) + this.W.descent();
    }

    public void B0(boolean z10) {
        this.f24036c = z10;
    }

    public int C() {
        return this.f24050j;
    }

    public void C0(float f10) {
        this.f24038d = f10;
        this.f24040e = e();
    }

    public float D() {
        R(this.W);
        return -this.W.ascent();
    }

    @RequiresApi(23)
    public void D0(int i10) {
        this.f24069s0 = i10;
    }

    public float E() {
        return this.f24054l;
    }

    public Typeface F() {
        Typeface typeface = this.f24077z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @RequiresApi(23)
    public void F0(float f10) {
        this.f24065q0 = f10;
    }

    public float G() {
        return this.f24034b;
    }

    @RequiresApi(23)
    public void G0(@FloatRange(from = 0.0d) float f10) {
        this.f24067r0 = f10;
    }

    public float H() {
        return this.f24040e;
    }

    public void H0(int i10) {
        if (i10 != this.f24063p0) {
            this.f24063p0 = i10;
            j();
            c0();
        }
    }

    @RequiresApi(23)
    public int I() {
        return this.f24069s0;
    }

    public void I0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        c0();
    }

    public int J() {
        StaticLayout staticLayout = this.f24053k0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public void J0(boolean z10) {
        this.J = z10;
    }

    @RequiresApi(23)
    public float K() {
        return this.f24053k0.getSpacingAdd();
    }

    public final boolean K0(int[] iArr) {
        this.T = iArr;
        if (!X()) {
            return false;
        }
        c0();
        return true;
    }

    @RequiresApi(23)
    public float L() {
        return this.f24053k0.getSpacingMultiplier();
    }

    @RequiresApi(23)
    public void L0(@Nullable x xVar) {
        if (this.f24071t0 != xVar) {
            this.f24071t0 = xVar;
            d0(true);
        }
    }

    public int M() {
        return this.f24063p0;
    }

    public void M0(@Nullable CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.H = null;
            j();
            c0();
        }
    }

    public void N0(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        c0();
    }

    @Nullable
    public TimeInterpolator O() {
        return this.X;
    }

    public void O0(@NonNull TextUtils.TruncateAt truncateAt) {
        this.F = truncateAt;
        c0();
    }

    @Nullable
    public CharSequence P() {
        return this.G;
    }

    public void P0(Typeface typeface) {
        boolean o02 = o0(typeface);
        boolean z02 = z0(typeface);
        if (o02 || z02) {
            c0();
        }
    }

    @NonNull
    public TextUtils.TruncateAt S() {
        return this.F;
    }

    public boolean W() {
        return this.J;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f24058n;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X() {
        /*
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f24060o
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0014
        L_0x000a:
            android.content.res.ColorStateList r0 = r1.f24058n
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0016
        L_0x0014:
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.b.X():boolean");
    }

    public void a0(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f24076y;
            if (typeface != null) {
                this.f24075x = i.b(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = i.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f24075x;
            if (typeface3 == null) {
                typeface3 = this.f24076y;
            }
            this.f24074w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f24077z = typeface4;
            d0(true);
        }
    }

    public void c0() {
        d0(false);
    }

    public void d0(boolean z10) {
        if ((this.f24032a.getHeight() > 0 && this.f24032a.getWidth() > 0) || z10) {
            b(z10);
            c();
        }
    }

    public void f0(@Nullable ColorStateList colorStateList) {
        if (this.f24060o != colorStateList || this.f24058n != colorStateList) {
            this.f24060o = colorStateList;
            this.f24058n = colorStateList;
            c0();
        }
    }

    public void g0(int i10, int i11, int i12, int i13) {
        if (!e0(this.f24046h, i10, i11, i12, i13)) {
            this.f24046h.set(i10, i11, i12, i13);
            this.U = true;
        }
    }

    public void h0(@NonNull Rect rect) {
        g0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void i0(int i10) {
        d dVar = new d(this.f24032a.getContext(), i10);
        if (dVar.i() != null) {
            this.f24060o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f24056m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f24462c;
        if (colorStateList != null) {
            this.f24037c0 = colorStateList;
        }
        this.f24033a0 = dVar.f24467h;
        this.f24035b0 = dVar.f24468i;
        this.Z = dVar.f24469j;
        this.f24047h0 = dVar.f24471l;
        com.google.android.material.resources.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new com.google.android.material.resources.a(new a(), dVar.e());
        dVar.h(this.f24032a.getContext(), this.E);
        c0();
    }

    public void k0(ColorStateList colorStateList) {
        if (this.f24060o != colorStateList) {
            this.f24060o = colorStateList;
            c0();
        }
    }

    public void l(@NonNull Canvas canvas) {
        int save = canvas.save();
        if (this.H != null && this.f24048i.width() > 0.0f && this.f24048i.height() > 0.0f) {
            this.V.setTextSize(this.O);
            float f10 = this.f24072u;
            float f11 = this.f24073v;
            boolean z10 = this.K && this.L != null;
            float f12 = this.N;
            if (f12 != 1.0f && !this.f24036c) {
                canvas.scale(f12, f12, f10, f11);
            }
            if (z10) {
                canvas.drawBitmap(this.L, f10, f11, this.M);
                canvas.restoreToCount(save);
                return;
            }
            if (!Q0() || (this.f24036c && this.f24034b <= this.f24040e)) {
                canvas.translate(f10, f11);
                this.f24053k0.draw(canvas);
            } else {
                m(canvas, this.f24072u - ((float) this.f24053k0.getLineStart(0)), f11);
            }
            canvas.restoreToCount(save);
        }
    }

    public void l0(int i10) {
        if (this.f24052k != i10) {
            this.f24052k = i10;
            c0();
        }
    }

    public void m0(float f10) {
        if (this.f24056m != f10) {
            this.f24056m = f10;
            c0();
        }
    }

    public void n0(Typeface typeface) {
        if (o0(typeface)) {
            c0();
        }
    }

    public void o(@NonNull RectF rectF, int i10, int i11) {
        this.I = f(this.G);
        rectF.left = Math.max(s(i10, i11), (float) this.f24046h.left);
        rectF.top = (float) this.f24046h.top;
        rectF.right = Math.min(t(rectF, i10, i11), (float) this.f24046h.right);
        rectF.bottom = ((float) this.f24046h.top) + r();
    }

    public ColorStateList p() {
        return this.f24060o;
    }

    public void p0(int i10) {
        this.f24042f = i10;
    }

    public int q() {
        return this.f24052k;
    }

    public void q0(int i10, int i11, int i12, int i13) {
        if (!e0(this.f24044g, i10, i11, i12, i13)) {
            this.f24044g.set(i10, i11, i12, i13);
            this.U = true;
        }
    }

    public float r() {
        Q(this.W);
        return -this.W.ascent();
    }

    public void r0(@NonNull Rect rect) {
        q0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void s0(float f10) {
        if (this.f24049i0 != f10) {
            this.f24049i0 = f10;
            c0();
        }
    }

    public void t0(int i10) {
        d dVar = new d(this.f24032a.getContext(), i10);
        if (dVar.i() != null) {
            this.f24058n = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f24054l = dVar.j();
        }
        ColorStateList colorStateList = dVar.f24462c;
        if (colorStateList != null) {
            this.f24045g0 = colorStateList;
        }
        this.f24041e0 = dVar.f24467h;
        this.f24043f0 = dVar.f24468i;
        this.f24039d0 = dVar.f24469j;
        this.f24049i0 = dVar.f24471l;
        com.google.android.material.resources.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        this.D = new com.google.android.material.resources.a(new C0263b(), dVar.e());
        dVar.h(this.f24032a.getContext(), this.D);
        c0();
    }

    public float u() {
        return this.f24056m;
    }

    public Typeface v() {
        Typeface typeface = this.f24074w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void v0(ColorStateList colorStateList) {
        if (this.f24058n != colorStateList) {
            this.f24058n = colorStateList;
            c0();
        }
    }

    @ColorInt
    public int w() {
        return x(this.f24060o);
    }

    public void w0(int i10) {
        if (this.f24050j != i10) {
            this.f24050j = i10;
            c0();
        }
    }

    public void x0(float f10) {
        if (this.f24054l != f10) {
            this.f24054l = f10;
            c0();
        }
    }

    public void y0(Typeface typeface) {
        if (z0(typeface)) {
            c0();
        }
    }

    public int z() {
        return this.f24062p;
    }
}
