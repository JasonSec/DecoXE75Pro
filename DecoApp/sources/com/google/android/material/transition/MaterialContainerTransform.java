package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.e0;
import androidx.transition.Transition;
import androidx.transition.p0;
import androidx.transition.z;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;
import w2.a;

public final class MaterialContainerTransform extends Transition {

    /* renamed from: ad  reason: collision with root package name */
    public static final int f25481ad = 1;

    /* renamed from: cc  reason: collision with root package name */
    public static final int f25482cc = 1;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f25483dc = 2;

    /* renamed from: ed  reason: collision with root package name */
    public static final int f25484ed = 2;

    /* renamed from: fd  reason: collision with root package name */
    public static final int f25485fd = 3;

    /* renamed from: gd  reason: collision with root package name */
    public static final int f25486gd = 0;

    /* renamed from: hd  reason: collision with root package name */
    public static final int f25487hd = 1;

    /* renamed from: id  reason: collision with root package name */
    public static final int f25488id = 2;

    /* renamed from: jd  reason: collision with root package name */
    private static final String f25489jd = "MaterialContainerTransform";

    /* renamed from: kd  reason: collision with root package name */
    private static final String f25490kd = "materialContainerTransition:bounds";

    /* renamed from: ld  reason: collision with root package name */
    private static final String f25491ld = "materialContainerTransition:shapeAppearance";

    /* renamed from: md  reason: collision with root package name */
    private static final String[] f25492md = {f25490kd, f25491ld};

    /* renamed from: nd  reason: collision with root package name */
    private static final d f25493nd = new d(new c(0.0f, 0.25f), new c(0.0f, 1.0f), new c(0.0f, 1.0f), new c(0.0f, 0.75f), (a) null);

    /* renamed from: od  reason: collision with root package name */
    private static final d f25494od = new d(new c(0.6f, 0.9f), new c(0.0f, 1.0f), new c(0.0f, 0.9f), new c(0.3f, 0.9f), (a) null);

    /* renamed from: pc  reason: collision with root package name */
    public static final int f25495pc = 0;

    /* renamed from: pd  reason: collision with root package name */
    private static final d f25496pd = new d(new c(0.1f, 0.4f), new c(0.1f, 1.0f), new c(0.1f, 1.0f), new c(0.1f, 0.9f), (a) null);

    /* renamed from: qd  reason: collision with root package name */
    private static final d f25497qd = new d(new c(0.6f, 0.9f), new c(0.0f, 0.9f), new c(0.0f, 0.9f), new c(0.2f, 0.9f), (a) null);

    /* renamed from: rd  reason: collision with root package name */
    private static final float f25498rd = -1.0f;

    /* renamed from: sa  reason: collision with root package name */
    public static final int f25499sa = 0;
    @Nullable
    private View E3;
    @Nullable
    private n E4;
    @Nullable
    private c G5;
    @Nullable
    private c G6;
    @Nullable
    private View M3;
    @Nullable
    private n M4;
    @Nullable
    private c M5;
    private int O2 = 0;
    private boolean P7;
    private float P9;
    @Nullable
    private c S4;
    private float S7;
    @IdRes
    private int V1 = 16908290;
    private int V2 = 0;
    @IdRes

    /* renamed from: b2  reason: collision with root package name */
    private int f25500b2 = -1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f25501i1 = false;
    @IdRes

    /* renamed from: i2  reason: collision with root package name */
    private int f25502i2 = -1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public boolean f25503v1 = false;
    @ColorInt

    /* renamed from: v2  reason: collision with root package name */
    private int f25504v2 = 0;
    @ColorInt

    /* renamed from: w2  reason: collision with root package name */
    private int f25505w2 = 0;

    /* renamed from: w3  reason: collision with root package name */
    private int f25506w3 = 0;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f25507x1 = false;
    @ColorInt

    /* renamed from: x2  reason: collision with root package name */
    private int f25508x2 = 0;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f25509y1 = false;
    @ColorInt

    /* renamed from: y2  reason: collision with root package name */
    private int f25510y2 = 1375731712;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FadeMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FitMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TransitionDirection {
    }

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f25511a;

        a(e eVar) {
            this.f25511a = eVar;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25511a.o(valueAnimator.getAnimatedFraction());
        }
    }

    class b extends q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25513a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f25514b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f25515c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f25516d;

        b(View view, e eVar, View view2, View view3) {
            this.f25513a = view;
            this.f25514b = eVar;
            this.f25515c = view2;
            this.f25516d = view3;
        }

        public void b(@NonNull Transition transition) {
            j0.m(this.f25513a).a(this.f25514b);
            this.f25515c.setAlpha(0.0f);
            this.f25516d.setAlpha(0.0f);
        }

        public void d(@NonNull Transition transition) {
            MaterialContainerTransform.this.l0(this);
            if (!MaterialContainerTransform.this.f25503v1) {
                this.f25515c.setAlpha(1.0f);
                this.f25516d.setAlpha(1.0f);
                j0.m(this.f25513a).b(this.f25514b);
            }
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        @FloatRange(from = 0.0d, to = 1.0d)

        /* renamed from: a  reason: collision with root package name */
        public final float f25518a;
        /* access modifiers changed from: private */
        @FloatRange(from = 0.0d, to = 1.0d)

        /* renamed from: b  reason: collision with root package name */
        public final float f25519b;

        public c(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
            this.f25518a = f10;
            this.f25519b = f11;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float c() {
            return this.f25519b;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float d() {
            return this.f25518a;
        }
    }

    private static class d {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final c f25520a;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final c f25521b;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public final c f25522c;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        public final c f25523d;

        private d(@NonNull c cVar, @NonNull c cVar2, @NonNull c cVar3, @NonNull c cVar4) {
            this.f25520a = cVar;
            this.f25521b = cVar2;
            this.f25522c = cVar3;
            this.f25523d = cVar4;
        }

        /* synthetic */ d(c cVar, c cVar2, c cVar3, c cVar4, a aVar) {
            this(cVar, cVar2, cVar3, cVar4);
        }
    }

    private static final class e extends Drawable {
        private static final int M = 754974720;
        private static final int N = -7829368;
        private static final float O = 0.3f;
        private static final float P = 1.5f;
        private final d A;
        private final a B;
        private final f C;
        private final boolean D;
        private final Paint E;
        private final Path F;
        private c G;
        private h H;
        private RectF I;
        private float J;
        private float K;
        private float L;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final View f25524a;

        /* renamed from: b  reason: collision with root package name */
        private final RectF f25525b;

        /* renamed from: c  reason: collision with root package name */
        private final n f25526c;

        /* renamed from: d  reason: collision with root package name */
        private final float f25527d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public final View f25528e;

        /* renamed from: f  reason: collision with root package name */
        private final RectF f25529f;

        /* renamed from: g  reason: collision with root package name */
        private final n f25530g;

        /* renamed from: h  reason: collision with root package name */
        private final float f25531h;

        /* renamed from: i  reason: collision with root package name */
        private final Paint f25532i;

        /* renamed from: j  reason: collision with root package name */
        private final Paint f25533j;

        /* renamed from: k  reason: collision with root package name */
        private final Paint f25534k;

        /* renamed from: l  reason: collision with root package name */
        private final Paint f25535l;

        /* renamed from: m  reason: collision with root package name */
        private final Paint f25536m;

        /* renamed from: n  reason: collision with root package name */
        private final j f25537n;

        /* renamed from: o  reason: collision with root package name */
        private final PathMeasure f25538o;

        /* renamed from: p  reason: collision with root package name */
        private final float f25539p;

        /* renamed from: q  reason: collision with root package name */
        private final float[] f25540q;

        /* renamed from: r  reason: collision with root package name */
        private final boolean f25541r;

        /* renamed from: s  reason: collision with root package name */
        private final float f25542s;

        /* renamed from: t  reason: collision with root package name */
        private final float f25543t;

        /* renamed from: u  reason: collision with root package name */
        private final boolean f25544u;

        /* renamed from: v  reason: collision with root package name */
        private final MaterialShapeDrawable f25545v;

        /* renamed from: w  reason: collision with root package name */
        private final RectF f25546w;

        /* renamed from: x  reason: collision with root package name */
        private final RectF f25547x;

        /* renamed from: y  reason: collision with root package name */
        private final RectF f25548y;

        /* renamed from: z  reason: collision with root package name */
        private final RectF f25549z;

        class a implements a.C0322a {
            a() {
            }

            public void a(Canvas canvas) {
                e.this.f25524a.draw(canvas);
            }
        }

        class b implements a.C0322a {
            b() {
            }

            public void a(Canvas canvas) {
                e.this.f25528e.draw(canvas);
            }
        }

        private e(z zVar, View view, RectF rectF, n nVar, float f10, View view2, RectF rectF2, n nVar2, float f11, @ColorInt int i10, @ColorInt int i11, @ColorInt int i12, int i13, boolean z10, boolean z11, a aVar, f fVar, d dVar, boolean z12) {
            RectF rectF3 = rectF;
            Paint paint = new Paint();
            this.f25532i = paint;
            Paint paint2 = new Paint();
            this.f25533j = paint2;
            Paint paint3 = new Paint();
            this.f25534k = paint3;
            this.f25535l = new Paint();
            Paint paint4 = new Paint();
            this.f25536m = paint4;
            this.f25537n = new j();
            float[] fArr = new float[2];
            this.f25540q = fArr;
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            this.f25545v = materialShapeDrawable;
            Paint paint5 = new Paint();
            this.E = paint5;
            this.F = new Path();
            this.f25524a = view;
            this.f25525b = rectF3;
            this.f25526c = nVar;
            this.f25527d = f10;
            this.f25528e = view2;
            this.f25529f = rectF2;
            this.f25530g = nVar2;
            this.f25531h = f11;
            this.f25541r = z10;
            this.f25544u = z11;
            this.B = aVar;
            this.C = fVar;
            this.A = dVar;
            this.D = z12;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.f25542s = (float) displayMetrics.widthPixels;
            this.f25543t = (float) displayMetrics.heightPixels;
            paint.setColor(i10);
            paint2.setColor(i11);
            paint3.setColor(i12);
            materialShapeDrawable.o0(ColorStateList.valueOf(0));
            materialShapeDrawable.x0(2);
            materialShapeDrawable.u0(false);
            materialShapeDrawable.v0(N);
            RectF rectF4 = new RectF(rectF3);
            this.f25546w = rectF4;
            this.f25547x = new RectF(rectF4);
            RectF rectF5 = new RectF(rectF4);
            this.f25548y = rectF5;
            this.f25549z = new RectF(rectF5);
            PointF m10 = m(rectF);
            PointF m11 = m(rectF2);
            z zVar2 = zVar;
            PathMeasure pathMeasure = new PathMeasure(zVar.a(m10.x, m10.y, m11.x, m11.y), false);
            this.f25538o = pathMeasure;
            this.f25539p = pathMeasure.getLength();
            fArr[0] = rectF.centerX();
            fArr[1] = rectF3.top;
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(s.d(i13));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            p(0.0f);
        }

        /* synthetic */ e(z zVar, View view, RectF rectF, n nVar, float f10, View view2, RectF rectF2, n nVar2, float f11, int i10, int i11, int i12, int i13, boolean z10, boolean z11, a aVar, f fVar, d dVar, boolean z12, a aVar2) {
            this(zVar, view, rectF, nVar, f10, view2, rectF2, nVar2, f11, i10, i11, i12, i13, z10, z11, aVar, fVar, dVar, z12);
        }

        private static float d(RectF rectF, float f10) {
            return ((rectF.centerX() / (f10 / 2.0f)) - 1.0f) * 0.3f;
        }

        private static float e(RectF rectF, float f10) {
            return (rectF.centerY() / f10) * 1.5f;
        }

        private void f(Canvas canvas, RectF rectF, Path path, @ColorInt int i10) {
            PointF m10 = m(rectF);
            if (this.L == 0.0f) {
                path.reset();
                path.moveTo(m10.x, m10.y);
                return;
            }
            path.lineTo(m10.x, m10.y);
            this.E.setColor(i10);
            canvas.drawPath(path, this.E);
        }

        private void g(Canvas canvas, RectF rectF, @ColorInt int i10) {
            this.E.setColor(i10);
            canvas.drawRect(rectF, this.E);
        }

        private void h(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f25537n.d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                j(canvas);
            } else {
                i(canvas);
            }
            canvas.restore();
        }

        private void i(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f25545v;
            RectF rectF = this.I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f25545v.n0(this.J);
            this.f25545v.B0((int) this.K);
            this.f25545v.setShapeAppearanceModel(this.f25537n.c());
            this.f25545v.draw(canvas);
        }

        private void j(Canvas canvas) {
            n c10 = this.f25537n.c();
            if (c10.u(this.I)) {
                float a10 = c10.r().a(this.I);
                canvas.drawRoundRect(this.I, a10, a10, this.f25535l);
                return;
            }
            canvas.drawPath(this.f25537n.d(), this.f25535l);
        }

        private void k(Canvas canvas) {
            n(canvas, this.f25534k);
            Rect bounds = getBounds();
            RectF rectF = this.f25548y;
            s.y(canvas, bounds, rectF.left, rectF.top, this.H.f25588b, this.G.f25566b, new b());
        }

        private void l(Canvas canvas) {
            n(canvas, this.f25533j);
            Rect bounds = getBounds();
            RectF rectF = this.f25546w;
            s.y(canvas, bounds, rectF.left, rectF.top, this.H.f25587a, this.G.f25565a, new a());
        }

        private static PointF m(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        private void n(Canvas canvas, Paint paint) {
            if (paint.getColor() != 0 && paint.getAlpha() > 0) {
                canvas.drawRect(getBounds(), paint);
            }
        }

        /* access modifiers changed from: private */
        public void o(float f10) {
            if (this.L != f10) {
                p(f10);
            }
        }

        private void p(float f10) {
            float f11;
            float f12;
            this.L = f10;
            this.f25536m.setAlpha((int) (this.f25541r ? s.m(0.0f, 255.0f, f10) : s.m(255.0f, 0.0f, f10)));
            this.f25538o.getPosTan(this.f25539p * f10, this.f25540q, (float[]) null);
            float[] fArr = this.f25540q;
            float f13 = fArr[0];
            float f14 = fArr[1];
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
            if (i10 > 0 || f10 < 0.0f) {
                if (i10 > 0) {
                    f12 = (f10 - 1.0f) / 0.00999999f;
                    f11 = 0.99f;
                } else {
                    f11 = 0.01f;
                    f12 = (f10 / 0.01f) * -1.0f;
                }
                this.f25538o.getPosTan(this.f25539p * f11, fArr, (float[]) null);
                float[] fArr2 = this.f25540q;
                f13 += (f13 - fArr2[0]) * f12;
                f14 += (f14 - fArr2[1]) * f12;
            }
            float f15 = f13;
            float f16 = f14;
            h a10 = this.C.a(f10, ((Float) r.l(Float.valueOf(this.A.f25521b.f25518a))).floatValue(), ((Float) r.l(Float.valueOf(this.A.f25521b.f25519b))).floatValue(), this.f25525b.width(), this.f25525b.height(), this.f25529f.width(), this.f25529f.height());
            this.H = a10;
            RectF rectF = this.f25546w;
            float f17 = a10.f25589c;
            rectF.set(f15 - (f17 / 2.0f), f16, (f17 / 2.0f) + f15, a10.f25590d + f16);
            RectF rectF2 = this.f25548y;
            h hVar = this.H;
            float f18 = hVar.f25591e;
            rectF2.set(f15 - (f18 / 2.0f), f16, f15 + (f18 / 2.0f), hVar.f25592f + f16);
            this.f25547x.set(this.f25546w);
            this.f25549z.set(this.f25548y);
            float floatValue = ((Float) r.l(Float.valueOf(this.A.f25522c.f25518a))).floatValue();
            float floatValue2 = ((Float) r.l(Float.valueOf(this.A.f25522c.f25519b))).floatValue();
            boolean b10 = this.C.b(this.H);
            RectF rectF3 = b10 ? this.f25547x : this.f25549z;
            float n10 = s.n(0.0f, 1.0f, floatValue, floatValue2, f10);
            if (!b10) {
                n10 = 1.0f - n10;
            }
            this.C.c(rectF3, n10, this.H);
            this.I = new RectF(Math.min(this.f25547x.left, this.f25549z.left), Math.min(this.f25547x.top, this.f25549z.top), Math.max(this.f25547x.right, this.f25549z.right), Math.max(this.f25547x.bottom, this.f25549z.bottom));
            this.f25537n.b(f10, this.f25526c, this.f25530g, this.f25546w, this.f25547x, this.f25549z, this.A.f25523d);
            this.J = s.m(this.f25527d, this.f25531h, f10);
            float d10 = d(this.I, this.f25542s);
            float e10 = e(this.I, this.f25543t);
            float f19 = this.J;
            float f20 = (float) ((int) (e10 * f19));
            this.K = f20;
            this.f25535l.setShadowLayer(f19, (float) ((int) (d10 * f19)), f20, M);
            this.G = this.B.a(f10, ((Float) r.l(Float.valueOf(this.A.f25520a.f25518a))).floatValue(), ((Float) r.l(Float.valueOf(this.A.f25520a.f25519b))).floatValue(), 0.35f);
            if (this.f25533j.getColor() != 0) {
                this.f25533j.setAlpha(this.G.f25565a);
            }
            if (this.f25534k.getColor() != 0) {
                this.f25534k.setAlpha(this.G.f25566b);
            }
            invalidateSelf();
        }

        public void draw(@NonNull Canvas canvas) {
            if (this.f25536m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f25536m);
            }
            int save = this.D ? canvas.save() : -1;
            if (this.f25544u && this.J > 0.0f) {
                h(canvas);
            }
            this.f25537n.a(canvas);
            n(canvas, this.f25532i);
            if (this.G.f25567c) {
                l(canvas);
                k(canvas);
            } else {
                k(canvas);
                l(canvas);
            }
            if (this.D) {
                canvas.restoreToCount(save);
                f(canvas, this.f25546w, this.F, -65281);
                g(canvas, this.f25547x, e0.f9840u);
                g(canvas, this.f25546w, -16711936);
                g(canvas, this.f25549z, -16711681);
                g(canvas, this.f25548y, -16776961);
            }
        }

        public int getOpacity() {
            return -3;
        }

        public void setAlpha(int i10) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }
    }

    public MaterialContainerTransform() {
        boolean z10 = false;
        this.P7 = Build.VERSION.SDK_INT >= 28 ? true : z10;
        this.S7 = -1.0f;
        this.P9 = -1.0f;
    }

    public MaterialContainerTransform(@NonNull Context context, boolean z10) {
        boolean z11 = false;
        this.P7 = Build.VERSION.SDK_INT >= 28 ? true : z11;
        this.S7 = -1.0f;
        this.P9 = -1.0f;
        n1(context, z10);
        this.f25509y1 = true;
    }

    private d F0(boolean z10) {
        d dVar;
        d dVar2;
        z N = N();
        if ((N instanceof androidx.transition.b) || (N instanceof k)) {
            dVar = f25496pd;
            dVar2 = f25497qd;
        } else {
            dVar = f25493nd;
            dVar2 = f25494od;
        }
        return e1(z10, dVar, dVar2);
    }

    private static RectF G0(View view, @Nullable View view2, float f10, float f11) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        }
        RectF h10 = s.h(view2);
        h10.offset(f10, f11);
        return h10;
    }

    private static n H0(@NonNull View view, @NonNull RectF rectF, @Nullable n nVar) {
        return s.c(X0(view, nVar), rectF);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void I0(@androidx.annotation.NonNull androidx.transition.p0 r2, @androidx.annotation.Nullable android.view.View r3, @androidx.annotation.IdRes int r4, @androidx.annotation.Nullable com.google.android.material.shape.n r5) {
        /*
            r0 = -1
            if (r4 == r0) goto L_0x000c
            android.view.View r3 = r2.f14719b
            android.view.View r3 = com.google.android.material.transition.s.g(r3, r4)
        L_0x0009:
            r2.f14719b = r3
            goto L_0x002a
        L_0x000c:
            if (r3 == 0) goto L_0x000f
            goto L_0x0009
        L_0x000f:
            android.view.View r3 = r2.f14719b
            int r4 = v2.a.h.mtrl_motion_snapshot_view
            java.lang.Object r3 = r3.getTag(r4)
            boolean r3 = r3 instanceof android.view.View
            if (r3 == 0) goto L_0x002a
            android.view.View r3 = r2.f14719b
            java.lang.Object r3 = r3.getTag(r4)
            android.view.View r3 = (android.view.View) r3
            android.view.View r0 = r2.f14719b
            r1 = 0
            r0.setTag(r4, r1)
            goto L_0x0009
        L_0x002a:
            android.view.View r3 = r2.f14719b
            boolean r4 = androidx.core.view.ViewCompat.U0(r3)
            if (r4 != 0) goto L_0x003e
            int r4 = r3.getWidth()
            if (r4 != 0) goto L_0x003e
            int r4 = r3.getHeight()
            if (r4 == 0) goto L_0x005f
        L_0x003e:
            android.view.ViewParent r4 = r3.getParent()
            if (r4 != 0) goto L_0x0049
            android.graphics.RectF r4 = com.google.android.material.transition.s.i(r3)
            goto L_0x004d
        L_0x0049:
            android.graphics.RectF r4 = com.google.android.material.transition.s.h(r3)
        L_0x004d:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.f14718a
            java.lang.String r1 = "materialContainerTransition:bounds"
            r0.put(r1, r4)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.f14718a
            java.lang.String r0 = "materialContainerTransition:shapeAppearance"
            com.google.android.material.shape.n r3 = H0(r3, r4, r5)
            r2.put(r0, r3)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transition.MaterialContainerTransform.I0(androidx.transition.p0, android.view.View, int, com.google.android.material.shape.n):void");
    }

    private static float L0(float f10, View view) {
        return f10 != -1.0f ? f10 : ViewCompat.R(view);
    }

    private static n X0(@NonNull View view, @Nullable n nVar) {
        if (nVar != null) {
            return nVar;
        }
        int i10 = a.h.mtrl_motion_snapshot_view;
        if (view.getTag(i10) instanceof n) {
            return (n) view.getTag(i10);
        }
        Context context = view.getContext();
        int h12 = h1(context);
        return h12 != -1 ? n.b(context, h12, 0).m() : view instanceof com.google.android.material.shape.r ? ((com.google.android.material.shape.r) view).getShapeAppearanceModel() : n.a().m();
    }

    private d e1(boolean z10, d dVar, d dVar2) {
        if (!z10) {
            dVar = dVar2;
        }
        return new d((c) s.e(this.S4, dVar.f25520a), (c) s.e(this.G5, dVar.f25521b), (c) s.e(this.M5, dVar.f25522c), (c) s.e(this.G6, dVar.f25523d), (a) null);
    }

    @StyleRes
    private static int h1(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{a.c.transitionShapeAppearance});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private boolean k1(@NonNull RectF rectF, @NonNull RectF rectF2) {
        int i10 = this.O2;
        if (i10 == 0) {
            return s.b(rectF2) > s.b(rectF);
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.O2);
    }

    private void n1(Context context, boolean z10) {
        s.t(this, context, a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22512b);
        s.s(this, context, z10 ? a.c.motionDurationLong2 : a.c.motionDurationMedium4);
        if (!this.f25507x1) {
            s.u(this, context, a.c.motionPath);
        }
    }

    public void A1(@Nullable c cVar) {
        this.S4 = cVar;
    }

    public void B1(int i10) {
        this.f25506w3 = i10;
    }

    public void C1(boolean z10) {
        this.f25503v1 = z10;
    }

    public void D1(@Nullable c cVar) {
        this.M5 = cVar;
    }

    public void E1(@Nullable c cVar) {
        this.G5 = cVar;
    }

    public void F1(@ColorInt int i10) {
        this.f25510y2 = i10;
    }

    public void G1(@Nullable c cVar) {
        this.G6 = cVar;
    }

    public void H1(@ColorInt int i10) {
        this.f25505w2 = i10;
    }

    public void I1(float f10) {
        this.S7 = f10;
    }

    @ColorInt
    public int J0() {
        return this.f25504v2;
    }

    public void J1(@Nullable n nVar) {
        this.E4 = nVar;
    }

    @IdRes
    public int K0() {
        return this.V1;
    }

    public void K1(@Nullable View view) {
        this.E3 = view;
    }

    @ColorInt
    public int M0() {
        return this.f25508x2;
    }

    public void M1(@IdRes int i10) {
        this.f25500b2 = i10;
    }

    public float N0() {
        return this.P9;
    }

    public void N1(int i10) {
        this.O2 = i10;
    }

    @Nullable
    public n O0() {
        return this.M4;
    }

    @Nullable
    public View P0() {
        return this.M3;
    }

    @IdRes
    public int Q0() {
        return this.f25502i2;
    }

    public int R0() {
        return this.V2;
    }

    @Nullable
    public c S0() {
        return this.S4;
    }

    public int T0() {
        return this.f25506w3;
    }

    @Nullable
    public c U0() {
        return this.M5;
    }

    @Nullable
    public String[] V() {
        return f25492md;
    }

    @Nullable
    public c V0() {
        return this.G5;
    }

    @ColorInt
    public int W0() {
        return this.f25510y2;
    }

    @Nullable
    public c Y0() {
        return this.G6;
    }

    @ColorInt
    public int Z0() {
        return this.f25505w2;
    }

    public float a1() {
        return this.S7;
    }

    @Nullable
    public n b1() {
        return this.E4;
    }

    @Nullable
    public View c1() {
        return this.E3;
    }

    @IdRes
    public int d1() {
        return this.f25500b2;
    }

    public int f1() {
        return this.O2;
    }

    public boolean i1() {
        return this.f25501i1;
    }

    public boolean j1() {
        return this.P7;
    }

    public void k(@NonNull p0 p0Var) {
        I0(p0Var, this.M3, this.f25502i2, this.M4);
    }

    public boolean m1() {
        return this.f25503v1;
    }

    public void o(@NonNull p0 p0Var) {
        I0(p0Var, this.E3, this.f25500b2, this.E4);
    }

    public void o1(@ColorInt int i10) {
        this.f25504v2 = i10;
        this.f25505w2 = i10;
        this.f25508x2 = i10;
    }

    public void p1(@ColorInt int i10) {
        this.f25504v2 = i10;
    }

    public void q1(boolean z10) {
        this.f25501i1 = z10;
    }

    public void r1(@IdRes int i10) {
        this.V1 = i10;
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        String str;
        String str2;
        View view;
        View view2;
        p0 p0Var3 = p0Var;
        p0 p0Var4 = p0Var2;
        if (p0Var3 == null || p0Var4 == null) {
            return null;
        }
        RectF rectF = (RectF) p0Var3.f14718a.get(f25490kd);
        n nVar = (n) p0Var3.f14718a.get(f25491ld);
        if (rectF == null || nVar == null) {
            str = f25489jd;
            str2 = "Skipping due to null start bounds. Ensure start view is laid out and measured.";
        } else {
            RectF rectF2 = (RectF) p0Var4.f14718a.get(f25490kd);
            n nVar2 = (n) p0Var4.f14718a.get(f25491ld);
            if (rectF2 == null || nVar2 == null) {
                str = f25489jd;
                str2 = "Skipping due to null end bounds. Ensure end view is laid out and measured.";
            } else {
                View view3 = p0Var3.f14719b;
                View view4 = p0Var4.f14719b;
                View view5 = view4.getParent() != null ? view4 : view3;
                if (this.V1 == view5.getId()) {
                    view = (View) view5.getParent();
                    view2 = view5;
                } else {
                    view = s.f(view5, this.V1);
                    view2 = null;
                }
                RectF h10 = s.h(view);
                float f10 = -h10.left;
                float f11 = -h10.top;
                RectF G0 = G0(view, view2, f10, f11);
                rectF.offset(f10, f11);
                rectF2.offset(f10, f11);
                boolean k12 = k1(rectF, rectF2);
                if (!this.f25509y1) {
                    n1(view5.getContext(), k12);
                }
                e eVar = new e(N(), view3, rectF, nVar, L0(this.S7, view3), view4, rectF2, nVar2, L0(this.P9, view4), this.f25504v2, this.f25505w2, this.f25508x2, this.f25510y2, k12, this.P7, b.a(this.V2, k12), g.a(this.f25506w3, k12, rectF, rectF2), F0(k12), this.f25501i1, (a) null);
                eVar.setBounds(Math.round(G0.left), Math.round(G0.top), Math.round(G0.right), Math.round(G0.bottom));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                ofFloat.addUpdateListener(new a(eVar));
                a(new b(view, eVar, view3, view4));
                return ofFloat;
            }
        }
        Log.w(str, str2);
        return null;
    }

    public void s1(boolean z10) {
        this.P7 = z10;
    }

    public void t1(@ColorInt int i10) {
        this.f25508x2 = i10;
    }

    public void u1(float f10) {
        this.P9 = f10;
    }

    public void w1(@Nullable n nVar) {
        this.M4 = nVar;
    }

    public void x1(@Nullable View view) {
        this.M3 = view;
    }

    public void y1(@IdRes int i10) {
        this.f25502i2 = i10;
    }

    public void z0(@Nullable z zVar) {
        super.z0(zVar);
        this.f25507x1 = true;
    }

    public void z1(int i10) {
        this.V2 = i10;
    }
}
