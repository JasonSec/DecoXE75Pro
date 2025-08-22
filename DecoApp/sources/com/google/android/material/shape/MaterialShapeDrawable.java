package com.google.android.material.shape;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.p;
import androidx.core.util.m;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import com.google.android.material.shape.p;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;
import v2.a;

public class MaterialShapeDrawable extends Drawable implements p, r {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    private static final Paint D;

    /* renamed from: x  reason: collision with root package name */
    private static final String f24666x = "MaterialShapeDrawable";

    /* renamed from: y  reason: collision with root package name */
    private static final float f24667y = 0.75f;

    /* renamed from: z  reason: collision with root package name */
    private static final float f24668z = 0.25f;

    /* renamed from: a  reason: collision with root package name */
    private c f24669a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final p.j[] f24670b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final p.j[] f24671c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final BitSet f24672d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f24673e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f24674f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f24675g;

    /* renamed from: h  reason: collision with root package name */
    private final Path f24676h;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f24677i;

    /* renamed from: j  reason: collision with root package name */
    private final RectF f24678j;

    /* renamed from: k  reason: collision with root package name */
    private final Region f24679k;

    /* renamed from: l  reason: collision with root package name */
    private final Region f24680l;

    /* renamed from: m  reason: collision with root package name */
    private n f24681m;

    /* renamed from: n  reason: collision with root package name */
    private final Paint f24682n;

    /* renamed from: o  reason: collision with root package name */
    private final Paint f24683o;

    /* renamed from: p  reason: collision with root package name */
    private final com.google.android.material.shadow.a f24684p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private final o.b f24685q;

    /* renamed from: r  reason: collision with root package name */
    private final o f24686r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private PorterDuffColorFilter f24687s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private PorterDuffColorFilter f24688t;

    /* renamed from: u  reason: collision with root package name */
    private int f24689u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    private final RectF f24690v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f24691w;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CompatibilityShadowMode {
    }

    class a implements o.b {
        a() {
        }

        public void a(@NonNull p pVar, Matrix matrix, int i10) {
            MaterialShapeDrawable.this.f24672d.set(i10, pVar.e());
            MaterialShapeDrawable.this.f24670b[i10] = pVar.f(matrix);
        }

        public void b(@NonNull p pVar, Matrix matrix, int i10) {
            MaterialShapeDrawable.this.f24672d.set(i10 + 4, pVar.e());
            MaterialShapeDrawable.this.f24671c[i10] = pVar.f(matrix);
        }
    }

    class b implements n.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f24693a;

        b(float f10) {
            this.f24693a = f10;
        }

        @NonNull
        public d a(@NonNull d dVar) {
            return dVar instanceof l ? dVar : new b(this.f24693a, dVar);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static class c extends Drawable.ConstantState {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        n f24695a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        z2.a f24696b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        ColorFilter f24697c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        ColorStateList f24698d = null;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        ColorStateList f24699e = null;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        ColorStateList f24700f = null;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f24701g = null;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f24702h = PorterDuff.Mode.SRC_IN;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        Rect f24703i = null;

        /* renamed from: j  reason: collision with root package name */
        float f24704j = 1.0f;

        /* renamed from: k  reason: collision with root package name */
        float f24705k = 1.0f;

        /* renamed from: l  reason: collision with root package name */
        float f24706l;

        /* renamed from: m  reason: collision with root package name */
        int f24707m = 255;

        /* renamed from: n  reason: collision with root package name */
        float f24708n = 0.0f;

        /* renamed from: o  reason: collision with root package name */
        float f24709o = 0.0f;

        /* renamed from: p  reason: collision with root package name */
        float f24710p = 0.0f;

        /* renamed from: q  reason: collision with root package name */
        int f24711q = 0;

        /* renamed from: r  reason: collision with root package name */
        int f24712r = 0;

        /* renamed from: s  reason: collision with root package name */
        int f24713s = 0;

        /* renamed from: t  reason: collision with root package name */
        int f24714t = 0;

        /* renamed from: u  reason: collision with root package name */
        boolean f24715u = false;

        /* renamed from: v  reason: collision with root package name */
        Paint.Style f24716v = Paint.Style.FILL_AND_STROKE;

        public c(@NonNull c cVar) {
            this.f24695a = cVar.f24695a;
            this.f24696b = cVar.f24696b;
            this.f24706l = cVar.f24706l;
            this.f24697c = cVar.f24697c;
            this.f24698d = cVar.f24698d;
            this.f24699e = cVar.f24699e;
            this.f24702h = cVar.f24702h;
            this.f24701g = cVar.f24701g;
            this.f24707m = cVar.f24707m;
            this.f24704j = cVar.f24704j;
            this.f24713s = cVar.f24713s;
            this.f24711q = cVar.f24711q;
            this.f24715u = cVar.f24715u;
            this.f24705k = cVar.f24705k;
            this.f24708n = cVar.f24708n;
            this.f24709o = cVar.f24709o;
            this.f24710p = cVar.f24710p;
            this.f24712r = cVar.f24712r;
            this.f24714t = cVar.f24714t;
            this.f24700f = cVar.f24700f;
            this.f24716v = cVar.f24716v;
            if (cVar.f24703i != null) {
                this.f24703i = new Rect(cVar.f24703i);
            }
        }

        public c(@NonNull n nVar, @Nullable z2.a aVar) {
            this.f24695a = nVar;
            this.f24696b = aVar;
        }

        public int getChangingConfigurations() {
            return 0;
        }

        @NonNull
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            boolean unused = materialShapeDrawable.f24673e = true;
            return materialShapeDrawable;
        }
    }

    static {
        Paint paint = new Paint(1);
        D = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public MaterialShapeDrawable() {
        this(new n());
    }

    public MaterialShapeDrawable(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        this(n.e(context, attributeSet, i10, i11).m());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected MaterialShapeDrawable(@NonNull c cVar) {
        this.f24670b = new p.j[4];
        this.f24671c = new p.j[4];
        this.f24672d = new BitSet(8);
        this.f24674f = new Matrix();
        this.f24675g = new Path();
        this.f24676h = new Path();
        this.f24677i = new RectF();
        this.f24678j = new RectF();
        this.f24679k = new Region();
        this.f24680l = new Region();
        Paint paint = new Paint(1);
        this.f24682n = paint;
        Paint paint2 = new Paint(1);
        this.f24683o = paint2;
        this.f24684p = new com.google.android.material.shadow.a();
        this.f24686r = Looper.getMainLooper().getThread() == Thread.currentThread() ? o.k() : new o();
        this.f24690v = new RectF();
        this.f24691w = true;
        this.f24669a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        N0();
        M0(getState());
        this.f24685q = new a();
    }

    public MaterialShapeDrawable(@NonNull n nVar) {
        this(new c(nVar, (z2.a) null));
    }

    @Deprecated
    public MaterialShapeDrawable(@NonNull q qVar) {
        this((n) qVar);
    }

    private boolean M0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f24669a.f24698d == null || (color2 = this.f24682n.getColor()) == (colorForState2 = this.f24669a.f24698d.getColorForState(iArr, color2))) {
            z10 = false;
        } else {
            this.f24682n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f24669a.f24699e == null || (color = this.f24683o.getColor()) == (colorForState = this.f24669a.f24699e.getColorForState(iArr, color))) {
            return z10;
        }
        this.f24683o.setColor(colorForState);
        return true;
    }

    private boolean N0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f24687s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f24688t;
        c cVar = this.f24669a;
        this.f24687s = k(cVar.f24701g, cVar.f24702h, this.f24682n, true);
        c cVar2 = this.f24669a;
        this.f24688t = k(cVar2.f24700f, cVar2.f24702h, this.f24683o, false);
        c cVar3 = this.f24669a;
        if (cVar3.f24715u) {
            this.f24684p.e(cVar3.f24701g.getColorForState(getState(), 0));
        }
        return !m.a(porterDuffColorFilter, this.f24687s) || !m.a(porterDuffColorFilter2, this.f24688t);
    }

    private float O() {
        if (Y()) {
            return this.f24683o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private void O0() {
        float V = V();
        this.f24669a.f24712r = (int) Math.ceil((double) (0.75f * V));
        this.f24669a.f24713s = (int) Math.ceil((double) (V * 0.25f));
        N0();
        a0();
    }

    private boolean W() {
        c cVar = this.f24669a;
        int i10 = cVar.f24711q;
        return i10 != 1 && cVar.f24712r > 0 && (i10 == 2 || j0());
    }

    private boolean X() {
        Paint.Style style = this.f24669a.f24716v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean Y() {
        Paint.Style style = this.f24669a.f24716v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f24683o.getStrokeWidth() > 0.0f;
    }

    private void a0() {
        super.invalidateSelf();
    }

    @Nullable
    private PorterDuffColorFilter f(@NonNull Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int l10 = l(color);
        this.f24689u = l10;
        if (l10 != color) {
            return new PorterDuffColorFilter(l10, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(@NonNull RectF rectF, @NonNull Path path) {
        h(rectF, path);
        if (this.f24669a.f24704j != 1.0f) {
            this.f24674f.reset();
            Matrix matrix = this.f24674f;
            float f10 = this.f24669a.f24704j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f24674f);
        }
        path.computeBounds(this.f24690v, true);
    }

    private void g0(@NonNull Canvas canvas) {
        if (W()) {
            canvas.save();
            i0(canvas);
            if (!this.f24691w) {
                o(canvas);
            } else {
                int width = (int) (this.f24690v.width() - ((float) getBounds().width()));
                int height = (int) (this.f24690v.height() - ((float) getBounds().height()));
                if (width < 0 || height < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap createBitmap = Bitmap.createBitmap(((int) this.f24690v.width()) + (this.f24669a.f24712r * 2) + width, ((int) this.f24690v.height()) + (this.f24669a.f24712r * 2) + height, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f10 = (float) ((getBounds().left - this.f24669a.f24712r) - width);
                float f11 = (float) ((getBounds().top - this.f24669a.f24712r) - height);
                canvas2.translate(-f10, -f11);
                o(canvas2);
                canvas.drawBitmap(createBitmap, f10, f11, (Paint) null);
                createBitmap.recycle();
            }
            canvas.restore();
        }
    }

    private static int h0(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void i() {
        n y10 = getShapeAppearanceModel().y(new b(-O()));
        this.f24681m = y10;
        this.f24686r.d(y10, this.f24669a.f24705k, w(), this.f24676h);
    }

    private void i0(@NonNull Canvas canvas) {
        canvas.translate((float) I(), (float) J());
    }

    @NonNull
    private PorterDuffColorFilter j(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f24689u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @NonNull
    private PorterDuffColorFilter k(@Nullable ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, @NonNull Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    @NonNull
    public static MaterialShapeDrawable m(Context context) {
        return n(context, 0.0f);
    }

    @NonNull
    public static MaterialShapeDrawable n(Context context, float f10) {
        int c10 = com.google.android.material.color.n.c(context, a.c.colorSurface, MaterialShapeDrawable.class.getSimpleName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.Z(context);
        materialShapeDrawable.o0(ColorStateList.valueOf(c10));
        materialShapeDrawable.n0(f10);
        return materialShapeDrawable;
    }

    private void o(@NonNull Canvas canvas) {
        if (this.f24672d.cardinality() > 0) {
            Log.w(f24666x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f24669a.f24713s != 0) {
            canvas.drawPath(this.f24675g, this.f24684p.d());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f24670b[i10].b(this.f24684p, this.f24669a.f24712r, canvas);
            this.f24671c[i10].b(this.f24684p, this.f24669a.f24712r, canvas);
        }
        if (this.f24691w) {
            int I = I();
            int J = J();
            canvas.translate((float) (-I), (float) (-J));
            canvas.drawPath(this.f24675g, D);
            canvas.translate((float) I, (float) J);
        }
    }

    private void p(@NonNull Canvas canvas) {
        r(canvas, this.f24682n, this.f24675g, this.f24669a.f24695a, v());
    }

    private void r(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull n nVar, @NonNull RectF rectF) {
        if (nVar.u(rectF)) {
            float a10 = nVar.t().a(rectF) * this.f24669a.f24705k;
            canvas.drawRoundRect(rectF, a10, a10, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    @NonNull
    private RectF w() {
        this.f24678j.set(v());
        float O = O();
        this.f24678j.inset(O, O);
        return this.f24678j;
    }

    public Paint.Style A() {
        return this.f24669a.f24716v;
    }

    @Deprecated
    public void A0(int i10) {
        this.f24669a.f24712r = i10;
    }

    public float B() {
        return this.f24669a.f24708n;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void B0(int i10) {
        c cVar = this.f24669a;
        if (cVar.f24713s != i10) {
            cVar.f24713s = i10;
            a0();
        }
    }

    @Deprecated
    public void C(int i10, int i11, @NonNull Path path) {
        h(new RectF(0.0f, 0.0f, (float) i10, (float) i11), path);
    }

    @Deprecated
    public void C0(@NonNull q qVar) {
        setShapeAppearanceModel(qVar);
    }

    @ColorInt
    public int D() {
        return this.f24689u;
    }

    public void D0(float f10, @ColorInt int i10) {
        I0(f10);
        F0(ColorStateList.valueOf(i10));
    }

    public float E() {
        return this.f24669a.f24704j;
    }

    public void E0(float f10, @Nullable ColorStateList colorStateList) {
        I0(f10);
        F0(colorStateList);
    }

    public int F() {
        return this.f24669a.f24714t;
    }

    public void F0(@Nullable ColorStateList colorStateList) {
        c cVar = this.f24669a;
        if (cVar.f24699e != colorStateList) {
            cVar.f24699e = colorStateList;
            onStateChange(getState());
        }
    }

    public int G() {
        return this.f24669a.f24711q;
    }

    public void G0(@ColorInt int i10) {
        H0(ColorStateList.valueOf(i10));
    }

    @Deprecated
    public int H() {
        return (int) x();
    }

    public void H0(ColorStateList colorStateList) {
        this.f24669a.f24700f = colorStateList;
        N0();
        a0();
    }

    public int I() {
        c cVar = this.f24669a;
        return (int) (((double) cVar.f24713s) * Math.sin(Math.toRadians((double) cVar.f24714t)));
    }

    public void I0(float f10) {
        this.f24669a.f24706l = f10;
        invalidateSelf();
    }

    public int J() {
        c cVar = this.f24669a;
        return (int) (((double) cVar.f24713s) * Math.cos(Math.toRadians((double) cVar.f24714t)));
    }

    public void J0(float f10) {
        c cVar = this.f24669a;
        if (cVar.f24710p != f10) {
            cVar.f24710p = f10;
            O0();
        }
    }

    public int K() {
        return this.f24669a.f24712r;
    }

    public void K0(boolean z10) {
        c cVar = this.f24669a;
        if (cVar.f24715u != z10) {
            cVar.f24715u = z10;
            invalidateSelf();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int L() {
        return this.f24669a.f24713s;
    }

    public void L0(float f10) {
        J0(f10 - x());
    }

    @Deprecated
    @Nullable
    public q M() {
        n shapeAppearanceModel = getShapeAppearanceModel();
        if (shapeAppearanceModel instanceof q) {
            return (q) shapeAppearanceModel;
        }
        return null;
    }

    @Nullable
    public ColorStateList N() {
        return this.f24669a.f24699e;
    }

    @Nullable
    public ColorStateList P() {
        return this.f24669a.f24700f;
    }

    public float Q() {
        return this.f24669a.f24706l;
    }

    @Nullable
    public ColorStateList R() {
        return this.f24669a.f24701g;
    }

    public float S() {
        return this.f24669a.f24695a.r().a(v());
    }

    public float T() {
        return this.f24669a.f24695a.t().a(v());
    }

    public float U() {
        return this.f24669a.f24710p;
    }

    public float V() {
        return x() + U();
    }

    public void Z(Context context) {
        this.f24669a.f24696b = new z2.a(context);
        O0();
    }

    public boolean b0() {
        z2.a aVar = this.f24669a.f24696b;
        return aVar != null && aVar.l();
    }

    public boolean c0() {
        return this.f24669a.f24696b != null;
    }

    public boolean d0(int i10, int i11) {
        return getTransparentRegion().contains(i10, i11);
    }

    public void draw(@NonNull Canvas canvas) {
        this.f24682n.setColorFilter(this.f24687s);
        int alpha = this.f24682n.getAlpha();
        this.f24682n.setAlpha(h0(alpha, this.f24669a.f24707m));
        this.f24683o.setColorFilter(this.f24688t);
        this.f24683o.setStrokeWidth(this.f24669a.f24706l);
        int alpha2 = this.f24683o.getAlpha();
        this.f24683o.setAlpha(h0(alpha2, this.f24669a.f24707m));
        if (this.f24673e) {
            i();
            g(v(), this.f24675g);
            this.f24673e = false;
        }
        g0(canvas);
        if (X()) {
            p(canvas);
        }
        if (Y()) {
            s(canvas);
        }
        this.f24682n.setAlpha(alpha);
        this.f24683o.setAlpha(alpha2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean e0() {
        return this.f24669a.f24695a.u(v());
    }

    @Deprecated
    public boolean f0() {
        int i10 = this.f24669a.f24711q;
        return i10 == 0 || i10 == 2;
    }

    public int getAlpha() {
        return this.f24669a.f24707m;
    }

    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f24669a;
    }

    public int getOpacity() {
        return -3;
    }

    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f24669a.f24711q != 2) {
            if (e0()) {
                outline.setRoundRect(getBounds(), S() * this.f24669a.f24705k);
                return;
            }
            g(v(), this.f24675g);
            y2.a.h(outline, this.f24675g);
        }
    }

    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f24669a.f24703i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f24669a.f24695a;
    }

    public Region getTransparentRegion() {
        this.f24679k.set(getBounds());
        g(v(), this.f24675g);
        this.f24680l.setPath(this.f24675g, this.f24679k);
        this.f24679k.op(this.f24680l, Region.Op.DIFFERENCE);
        return this.f24679k;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void h(@NonNull RectF rectF, @NonNull Path path) {
        o oVar = this.f24686r;
        c cVar = this.f24669a;
        n nVar = cVar.f24695a;
        float f10 = cVar.f24705k;
        oVar.e(nVar, f10, rectF, this.f24685q, path);
    }

    public void invalidateSelf() {
        this.f24673e = true;
        super.invalidateSelf();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r0 = r1.f24669a.f24699e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        r0 = r1.f24669a.f24698d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f24669a.f24701g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = r1.f24669a.f24700f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            boolean r0 = super.isStateful()
            if (r0 != 0) goto L_0x0039
            com.google.android.material.shape.MaterialShapeDrawable$c r0 = r1.f24669a
            android.content.res.ColorStateList r0 = r0.f24701g
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x0012:
            com.google.android.material.shape.MaterialShapeDrawable$c r0 = r1.f24669a
            android.content.res.ColorStateList r0 = r0.f24700f
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x001e:
            com.google.android.material.shape.MaterialShapeDrawable$c r0 = r1.f24669a
            android.content.res.ColorStateList r0 = r0.f24699e
            if (r0 == 0) goto L_0x002a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x002a:
            com.google.android.material.shape.MaterialShapeDrawable$c r0 = r1.f24669a
            android.content.res.ColorStateList r0 = r0.f24698d
            if (r0 == 0) goto L_0x0037
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r0 = 0
            goto L_0x003a
        L_0x0039:
            r0 = 1
        L_0x003a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.MaterialShapeDrawable.isStateful():boolean");
    }

    public boolean j0() {
        return !e0() && !this.f24675g.isConvex() && Build.VERSION.SDK_INT < 29;
    }

    public void k0(float f10) {
        setShapeAppearanceModel(this.f24669a.f24695a.w(f10));
    }

    /* access modifiers changed from: protected */
    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int l(@ColorInt int i10) {
        float V = V() + B();
        z2.a aVar = this.f24669a.f24696b;
        return aVar != null ? aVar.e(i10, V) : i10;
    }

    public void l0(@NonNull d dVar) {
        setShapeAppearanceModel(this.f24669a.f24695a.x(dVar));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void m0(boolean z10) {
        this.f24686r.n(z10);
    }

    @NonNull
    public Drawable mutate() {
        this.f24669a = new c(this.f24669a);
        return this;
    }

    public void n0(float f10) {
        c cVar = this.f24669a;
        if (cVar.f24709o != f10) {
            cVar.f24709o = f10;
            O0();
        }
    }

    public void o0(@Nullable ColorStateList colorStateList) {
        c cVar = this.f24669a;
        if (cVar.f24698d != colorStateList) {
            cVar.f24698d = colorStateList;
            onStateChange(getState());
        }
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        this.f24673e = true;
        super.onBoundsChange(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        boolean z10 = M0(iArr) || N0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void p0(float f10) {
        c cVar = this.f24669a;
        if (cVar.f24705k != f10) {
            cVar.f24705k = f10;
            this.f24673e = true;
            invalidateSelf();
        }
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void q(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        r(canvas, paint, path, this.f24669a.f24695a, rectF);
    }

    public void q0(int i10, int i11, int i12, int i13) {
        c cVar = this.f24669a;
        if (cVar.f24703i == null) {
            cVar.f24703i = new Rect();
        }
        this.f24669a.f24703i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void r0(Paint.Style style) {
        this.f24669a.f24716v = style;
        a0();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void s(@NonNull Canvas canvas) {
        r(canvas, this.f24683o, this.f24676h, this.f24681m, w());
    }

    public void s0(float f10) {
        c cVar = this.f24669a;
        if (cVar.f24708n != f10) {
            cVar.f24708n = f10;
            O0();
        }
    }

    public void setAlpha(@IntRange(from = 0, to = 255) int i10) {
        c cVar = this.f24669a;
        if (cVar.f24707m != i10) {
            cVar.f24707m = i10;
            a0();
        }
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f24669a.f24697c = colorFilter;
        a0();
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        this.f24669a.f24695a = nVar;
        invalidateSelf();
    }

    public void setTint(@ColorInt int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f24669a.f24701g = colorStateList;
        N0();
        a0();
    }

    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        c cVar = this.f24669a;
        if (cVar.f24702h != mode) {
            cVar.f24702h = mode;
            N0();
            a0();
        }
    }

    public float t() {
        return this.f24669a.f24695a.j().a(v());
    }

    public void t0(float f10) {
        c cVar = this.f24669a;
        if (cVar.f24704j != f10) {
            cVar.f24704j = f10;
            invalidateSelf();
        }
    }

    public float u() {
        return this.f24669a.f24695a.l().a(v());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void u0(boolean z10) {
        this.f24691w = z10;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public RectF v() {
        this.f24677i.set(getBounds());
        return this.f24677i;
    }

    public void v0(int i10) {
        this.f24684p.e(i10);
        this.f24669a.f24715u = false;
        a0();
    }

    public void w0(int i10) {
        c cVar = this.f24669a;
        if (cVar.f24714t != i10) {
            cVar.f24714t = i10;
            a0();
        }
    }

    public float x() {
        return this.f24669a.f24709o;
    }

    public void x0(int i10) {
        c cVar = this.f24669a;
        if (cVar.f24711q != i10) {
            cVar.f24711q = i10;
            a0();
        }
    }

    @Nullable
    public ColorStateList y() {
        return this.f24669a.f24698d;
    }

    @Deprecated
    public void y0(int i10) {
        n0((float) i10);
    }

    public float z() {
        return this.f24669a.f24705k;
    }

    @Deprecated
    public void z0(boolean z10) {
        x0(z10 ^ true ? 1 : 0);
    }
}
