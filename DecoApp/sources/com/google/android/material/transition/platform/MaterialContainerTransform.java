package com.google.android.material.transition.platform;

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
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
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
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.e0;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;
import w2.a;

@RequiresApi(21)
public final class MaterialContainerTransform extends Transition {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 3;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    private static final String J = "MaterialContainerTransform";
    private static final String K = "materialContainerTransition:bounds";
    private static final String L = "materialContainerTransition:shapeAppearance";
    private static final String[] M = {K, L};
    private static final d P = new d(new c(0.0f, 0.25f), new c(0.0f, 1.0f), new c(0.0f, 1.0f), new c(0.0f, 0.75f), (a) null);
    private static final d Q = new d(new c(0.6f, 0.9f), new c(0.0f, 1.0f), new c(0.0f, 0.9f), new c(0.3f, 0.9f), (a) null);
    private static final d S = new d(new c(0.1f, 0.4f), new c(0.1f, 1.0f), new c(0.1f, 1.0f), new c(0.1f, 0.9f), (a) null);
    private static final d W = new d(new c(0.6f, 0.9f), new c(0.0f, 0.9f), new c(0.0f, 0.9f), new c(0.2f, 0.9f), (a) null);
    private static final float X = -1.0f;

    /* renamed from: z  reason: collision with root package name */
    public static final int f25614z = 0;

    /* renamed from: a  reason: collision with root package name */
    private boolean f25615a = false;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f25616b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25617c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25618d = false;
    @IdRes

    /* renamed from: e  reason: collision with root package name */
    private int f25619e = 16908290;
    @IdRes

    /* renamed from: f  reason: collision with root package name */
    private int f25620f = -1;
    @IdRes

    /* renamed from: g  reason: collision with root package name */
    private int f25621g = -1;
    @ColorInt

    /* renamed from: h  reason: collision with root package name */
    private int f25622h = 0;
    @ColorInt

    /* renamed from: i  reason: collision with root package name */
    private int f25623i = 0;
    @ColorInt

    /* renamed from: j  reason: collision with root package name */
    private int f25624j = 0;
    @ColorInt

    /* renamed from: k  reason: collision with root package name */
    private int f25625k = 1375731712;

    /* renamed from: l  reason: collision with root package name */
    private int f25626l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f25627m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f25628n = 0;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private View f25629o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private View f25630p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private n f25631q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private n f25632r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private c f25633s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private c f25634t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private c f25635u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private c f25636v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f25637w;

    /* renamed from: x  reason: collision with root package name */
    private float f25638x;

    /* renamed from: y  reason: collision with root package name */
    private float f25639y;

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
        final /* synthetic */ e f25640a;

        a(e eVar) {
            this.f25640a = eVar;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25640a.o(valueAnimator.getAnimatedFraction());
        }
    }

    class b extends r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25642a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f25643b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f25644c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f25645d;

        b(View view, e eVar, View view2, View view3) {
            this.f25642a = view;
            this.f25643b = eVar;
            this.f25644c = view2;
            this.f25645d = view3;
        }

        public void onTransitionEnd(@NonNull Transition transition) {
            MaterialContainerTransform.this.removeListener(this);
            if (!MaterialContainerTransform.this.f25616b) {
                this.f25644c.setAlpha(1.0f);
                this.f25645d.setAlpha(1.0f);
                j0.m(this.f25642a).b(this.f25643b);
            }
        }

        public void onTransitionStart(@NonNull Transition transition) {
            j0.m(this.f25642a).a(this.f25643b);
            this.f25644c.setAlpha(0.0f);
            this.f25645d.setAlpha(0.0f);
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        @FloatRange(from = 0.0d, to = 1.0d)

        /* renamed from: a  reason: collision with root package name */
        public final float f25647a;
        /* access modifiers changed from: private */
        @FloatRange(from = 0.0d, to = 1.0d)

        /* renamed from: b  reason: collision with root package name */
        public final float f25648b;

        public c(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
            this.f25647a = f10;
            this.f25648b = f11;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float c() {
            return this.f25648b;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float d() {
            return this.f25647a;
        }
    }

    private static class d {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final c f25649a;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final c f25650b;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public final c f25651c;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        public final c f25652d;

        private d(@NonNull c cVar, @NonNull c cVar2, @NonNull c cVar3, @NonNull c cVar4) {
            this.f25649a = cVar;
            this.f25650b = cVar2;
            this.f25651c = cVar3;
            this.f25652d = cVar4;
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
        public final View f25653a;

        /* renamed from: b  reason: collision with root package name */
        private final RectF f25654b;

        /* renamed from: c  reason: collision with root package name */
        private final n f25655c;

        /* renamed from: d  reason: collision with root package name */
        private final float f25656d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public final View f25657e;

        /* renamed from: f  reason: collision with root package name */
        private final RectF f25658f;

        /* renamed from: g  reason: collision with root package name */
        private final n f25659g;

        /* renamed from: h  reason: collision with root package name */
        private final float f25660h;

        /* renamed from: i  reason: collision with root package name */
        private final Paint f25661i;

        /* renamed from: j  reason: collision with root package name */
        private final Paint f25662j;

        /* renamed from: k  reason: collision with root package name */
        private final Paint f25663k;

        /* renamed from: l  reason: collision with root package name */
        private final Paint f25664l;

        /* renamed from: m  reason: collision with root package name */
        private final Paint f25665m;

        /* renamed from: n  reason: collision with root package name */
        private final j f25666n;

        /* renamed from: o  reason: collision with root package name */
        private final PathMeasure f25667o;

        /* renamed from: p  reason: collision with root package name */
        private final float f25668p;

        /* renamed from: q  reason: collision with root package name */
        private final float[] f25669q;

        /* renamed from: r  reason: collision with root package name */
        private final boolean f25670r;

        /* renamed from: s  reason: collision with root package name */
        private final float f25671s;

        /* renamed from: t  reason: collision with root package name */
        private final float f25672t;

        /* renamed from: u  reason: collision with root package name */
        private final boolean f25673u;

        /* renamed from: v  reason: collision with root package name */
        private final MaterialShapeDrawable f25674v;

        /* renamed from: w  reason: collision with root package name */
        private final RectF f25675w;

        /* renamed from: x  reason: collision with root package name */
        private final RectF f25676x;

        /* renamed from: y  reason: collision with root package name */
        private final RectF f25677y;

        /* renamed from: z  reason: collision with root package name */
        private final RectF f25678z;

        class a implements a.C0322a {
            a() {
            }

            public void a(Canvas canvas) {
                e.this.f25653a.draw(canvas);
            }
        }

        class b implements a.C0322a {
            b() {
            }

            public void a(Canvas canvas) {
                e.this.f25657e.draw(canvas);
            }
        }

        private e(PathMotion pathMotion, View view, RectF rectF, n nVar, float f10, View view2, RectF rectF2, n nVar2, float f11, @ColorInt int i10, @ColorInt int i11, @ColorInt int i12, int i13, boolean z10, boolean z11, a aVar, f fVar, d dVar, boolean z12) {
            RectF rectF3 = rectF;
            Paint paint = new Paint();
            this.f25661i = paint;
            Paint paint2 = new Paint();
            this.f25662j = paint2;
            Paint paint3 = new Paint();
            this.f25663k = paint3;
            this.f25664l = new Paint();
            Paint paint4 = new Paint();
            this.f25665m = paint4;
            this.f25666n = new j();
            float[] fArr = new float[2];
            this.f25669q = fArr;
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            this.f25674v = materialShapeDrawable;
            Paint paint5 = new Paint();
            this.E = paint5;
            this.F = new Path();
            this.f25653a = view;
            this.f25654b = rectF3;
            this.f25655c = nVar;
            this.f25656d = f10;
            this.f25657e = view2;
            this.f25658f = rectF2;
            this.f25659g = nVar2;
            this.f25660h = f11;
            this.f25670r = z10;
            this.f25673u = z11;
            this.B = aVar;
            this.C = fVar;
            this.A = dVar;
            this.D = z12;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.f25671s = (float) displayMetrics.widthPixels;
            this.f25672t = (float) displayMetrics.heightPixels;
            paint.setColor(i10);
            paint2.setColor(i11);
            paint3.setColor(i12);
            materialShapeDrawable.o0(ColorStateList.valueOf(0));
            materialShapeDrawable.x0(2);
            materialShapeDrawable.u0(false);
            materialShapeDrawable.v0(N);
            RectF rectF4 = new RectF(rectF3);
            this.f25675w = rectF4;
            this.f25676x = new RectF(rectF4);
            RectF rectF5 = new RectF(rectF4);
            this.f25677y = rectF5;
            this.f25678z = new RectF(rectF5);
            PointF m10 = m(rectF);
            PointF m11 = m(rectF2);
            PathMotion pathMotion2 = pathMotion;
            PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(m10.x, m10.y, m11.x, m11.y), false);
            this.f25667o = pathMeasure;
            this.f25668p = pathMeasure.getLength();
            fArr[0] = rectF.centerX();
            fArr[1] = rectF3.top;
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(t.d(i13));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            p(0.0f);
        }

        /* synthetic */ e(PathMotion pathMotion, View view, RectF rectF, n nVar, float f10, View view2, RectF rectF2, n nVar2, float f11, int i10, int i11, int i12, int i13, boolean z10, boolean z11, a aVar, f fVar, d dVar, boolean z12, a aVar2) {
            this(pathMotion, view, rectF, nVar, f10, view2, rectF2, nVar2, f11, i10, i11, i12, i13, z10, z11, aVar, fVar, dVar, z12);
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
            canvas.clipPath(this.f25666n.d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                j(canvas);
            } else {
                i(canvas);
            }
            canvas.restore();
        }

        private void i(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f25674v;
            RectF rectF = this.I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f25674v.n0(this.J);
            this.f25674v.B0((int) this.K);
            this.f25674v.setShapeAppearanceModel(this.f25666n.c());
            this.f25674v.draw(canvas);
        }

        private void j(Canvas canvas) {
            n c10 = this.f25666n.c();
            if (c10.u(this.I)) {
                float a10 = c10.r().a(this.I);
                canvas.drawRoundRect(this.I, a10, a10, this.f25664l);
                return;
            }
            canvas.drawPath(this.f25666n.d(), this.f25664l);
        }

        private void k(Canvas canvas) {
            n(canvas, this.f25663k);
            Rect bounds = getBounds();
            RectF rectF = this.f25677y;
            t.y(canvas, bounds, rectF.left, rectF.top, this.H.f25722b, this.G.f25700b, new b());
        }

        private void l(Canvas canvas) {
            n(canvas, this.f25662j);
            Rect bounds = getBounds();
            RectF rectF = this.f25675w;
            t.y(canvas, bounds, rectF.left, rectF.top, this.H.f25721a, this.G.f25699a, new a());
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
            this.f25665m.setAlpha((int) (this.f25670r ? t.m(0.0f, 255.0f, f10) : t.m(255.0f, 0.0f, f10)));
            this.f25667o.getPosTan(this.f25668p * f10, this.f25669q, (float[]) null);
            float[] fArr = this.f25669q;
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
                this.f25667o.getPosTan(this.f25668p * f11, fArr, (float[]) null);
                float[] fArr2 = this.f25669q;
                f13 += (f13 - fArr2[0]) * f12;
                f14 += (f14 - fArr2[1]) * f12;
            }
            float f15 = f13;
            float f16 = f14;
            h a10 = this.C.a(f10, ((Float) r.l(Float.valueOf(this.A.f25650b.f25647a))).floatValue(), ((Float) r.l(Float.valueOf(this.A.f25650b.f25648b))).floatValue(), this.f25654b.width(), this.f25654b.height(), this.f25658f.width(), this.f25658f.height());
            this.H = a10;
            RectF rectF = this.f25675w;
            float f17 = a10.f25723c;
            rectF.set(f15 - (f17 / 2.0f), f16, (f17 / 2.0f) + f15, a10.f25724d + f16);
            RectF rectF2 = this.f25677y;
            h hVar = this.H;
            float f18 = hVar.f25725e;
            rectF2.set(f15 - (f18 / 2.0f), f16, f15 + (f18 / 2.0f), hVar.f25726f + f16);
            this.f25676x.set(this.f25675w);
            this.f25678z.set(this.f25677y);
            float floatValue = ((Float) r.l(Float.valueOf(this.A.f25651c.f25647a))).floatValue();
            float floatValue2 = ((Float) r.l(Float.valueOf(this.A.f25651c.f25648b))).floatValue();
            boolean b10 = this.C.b(this.H);
            RectF rectF3 = b10 ? this.f25676x : this.f25678z;
            float n10 = t.n(0.0f, 1.0f, floatValue, floatValue2, f10);
            if (!b10) {
                n10 = 1.0f - n10;
            }
            this.C.c(rectF3, n10, this.H);
            this.I = new RectF(Math.min(this.f25676x.left, this.f25678z.left), Math.min(this.f25676x.top, this.f25678z.top), Math.max(this.f25676x.right, this.f25678z.right), Math.max(this.f25676x.bottom, this.f25678z.bottom));
            this.f25666n.b(f10, this.f25655c, this.f25659g, this.f25675w, this.f25676x, this.f25678z, this.A.f25652d);
            this.J = t.m(this.f25656d, this.f25660h, f10);
            float d10 = d(this.I, this.f25671s);
            float e10 = e(this.I, this.f25672t);
            float f19 = this.J;
            float f20 = (float) ((int) (e10 * f19));
            this.K = f20;
            this.f25664l.setShadowLayer(f19, (float) ((int) (d10 * f19)), f20, M);
            this.G = this.B.a(f10, ((Float) r.l(Float.valueOf(this.A.f25649a.f25647a))).floatValue(), ((Float) r.l(Float.valueOf(this.A.f25649a.f25648b))).floatValue(), 0.35f);
            if (this.f25662j.getColor() != 0) {
                this.f25662j.setAlpha(this.G.f25699a);
            }
            if (this.f25663k.getColor() != 0) {
                this.f25663k.setAlpha(this.G.f25700b);
            }
            invalidateSelf();
        }

        public void draw(@NonNull Canvas canvas) {
            if (this.f25665m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f25665m);
            }
            int save = this.D ? canvas.save() : -1;
            if (this.f25673u && this.J > 0.0f) {
                h(canvas);
            }
            this.f25666n.a(canvas);
            n(canvas, this.f25661i);
            if (this.G.f25701c) {
                l(canvas);
                k(canvas);
            } else {
                k(canvas);
                l(canvas);
            }
            if (this.D) {
                canvas.restoreToCount(save);
                f(canvas, this.f25675w, this.F, -65281);
                g(canvas, this.f25676x, e0.f9840u);
                g(canvas, this.f25675w, -16711936);
                g(canvas, this.f25678z, -16711681);
                g(canvas, this.f25677y, -16776961);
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
        this.f25637w = Build.VERSION.SDK_INT >= 28 ? true : z10;
        this.f25638x = -1.0f;
        this.f25639y = -1.0f;
    }

    public MaterialContainerTransform(@NonNull Context context, boolean z10) {
        boolean z11 = false;
        this.f25637w = Build.VERSION.SDK_INT >= 28 ? true : z11;
        this.f25638x = -1.0f;
        this.f25639y = -1.0f;
        J(context, z10);
        this.f25618d = true;
    }

    private d C(boolean z10, d dVar, d dVar2) {
        if (!z10) {
            dVar = dVar2;
        }
        return new d((c) t.e(this.f25633s, dVar.f25649a), (c) t.e(this.f25634t, dVar.f25650b), (c) t.e(this.f25635u, dVar.f25651c), (c) t.e(this.f25636v, dVar.f25652d), (a) null);
    }

    @StyleRes
    private static int E(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{a.c.transitionShapeAppearance});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private boolean H(@NonNull RectF rectF, @NonNull RectF rectF2) {
        int i10 = this.f25626l;
        if (i10 == 0) {
            return t.b(rectF2) > t.b(rectF);
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f25626l);
    }

    private void J(Context context, boolean z10) {
        t.t(this, context, a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22512b);
        t.s(this, context, z10 ? a.c.motionDurationLong2 : a.c.motionDurationMedium4);
        if (!this.f25617c) {
            t.u(this, context, a.c.motionPath);
        }
    }

    private d b(boolean z10) {
        d dVar;
        d dVar2;
        PathMotion pathMotion = getPathMotion();
        if ((pathMotion instanceof ArcMotion) || (pathMotion instanceof k)) {
            dVar = S;
            dVar2 = W;
        } else {
            dVar = P;
            dVar2 = Q;
        }
        return C(z10, dVar, dVar2);
    }

    private static RectF d(View view, @Nullable View view2, float f10, float f11) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        }
        RectF h10 = t.h(view2);
        h10.offset(f10, f11);
        return h10;
    }

    private static n e(@NonNull View view, @NonNull RectF rectF, @Nullable n nVar) {
        return t.c(v(view, nVar), rectF);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(@androidx.annotation.NonNull android.transition.TransitionValues r2, @androidx.annotation.Nullable android.view.View r3, @androidx.annotation.IdRes int r4, @androidx.annotation.Nullable com.google.android.material.shape.n r5) {
        /*
            r0 = -1
            if (r4 == r0) goto L_0x000c
            android.view.View r3 = r2.view
            android.view.View r3 = com.google.android.material.transition.platform.t.g(r3, r4)
        L_0x0009:
            r2.view = r3
            goto L_0x002a
        L_0x000c:
            if (r3 == 0) goto L_0x000f
            goto L_0x0009
        L_0x000f:
            android.view.View r3 = r2.view
            int r4 = v2.a.h.mtrl_motion_snapshot_view
            java.lang.Object r3 = r3.getTag(r4)
            boolean r3 = r3 instanceof android.view.View
            if (r3 == 0) goto L_0x002a
            android.view.View r3 = r2.view
            java.lang.Object r3 = r3.getTag(r4)
            android.view.View r3 = (android.view.View) r3
            android.view.View r0 = r2.view
            r1 = 0
            r0.setTag(r4, r1)
            goto L_0x0009
        L_0x002a:
            android.view.View r3 = r2.view
            boolean r4 = androidx.core.view.ViewCompat.U0(r3)
            if (r4 != 0) goto L_0x003e
            int r4 = r3.getWidth()
            if (r4 != 0) goto L_0x003e
            int r4 = r3.getHeight()
            if (r4 == 0) goto L_0x005f
        L_0x003e:
            android.view.ViewParent r4 = r3.getParent()
            if (r4 != 0) goto L_0x0049
            android.graphics.RectF r4 = com.google.android.material.transition.platform.t.i(r3)
            goto L_0x004d
        L_0x0049:
            android.graphics.RectF r4 = com.google.android.material.transition.platform.t.h(r3)
        L_0x004d:
            java.util.Map r0 = r2.values
            java.lang.String r1 = "materialContainerTransition:bounds"
            r0.put(r1, r4)
            java.util.Map r2 = r2.values
            java.lang.String r0 = "materialContainerTransition:shapeAppearance"
            com.google.android.material.shape.n r3 = e(r3, r4, r5)
            r2.put(r0, r3)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transition.platform.MaterialContainerTransform.f(android.transition.TransitionValues, android.view.View, int, com.google.android.material.shape.n):void");
    }

    private static float i(float f10, View view) {
        return f10 != -1.0f ? f10 : ViewCompat.R(view);
    }

    private static n v(@NonNull View view, @Nullable n nVar) {
        if (nVar != null) {
            return nVar;
        }
        int i10 = a.h.mtrl_motion_snapshot_view;
        if (view.getTag(i10) instanceof n) {
            return (n) view.getTag(i10);
        }
        Context context = view.getContext();
        int E2 = E(context);
        return E2 != -1 ? n.b(context, E2, 0).m() : view instanceof com.google.android.material.shape.r ? ((com.google.android.material.shape.r) view).getShapeAppearanceModel() : n.a().m();
    }

    @Nullable
    public View A() {
        return this.f25629o;
    }

    @IdRes
    public int B() {
        return this.f25620f;
    }

    public int D() {
        return this.f25626l;
    }

    public boolean F() {
        return this.f25615a;
    }

    public boolean G() {
        return this.f25637w;
    }

    public boolean I() {
        return this.f25616b;
    }

    public void K(@ColorInt int i10) {
        this.f25622h = i10;
        this.f25623i = i10;
        this.f25624j = i10;
    }

    public void L(@ColorInt int i10) {
        this.f25622h = i10;
    }

    public void M(boolean z10) {
        this.f25615a = z10;
    }

    public void N(@IdRes int i10) {
        this.f25619e = i10;
    }

    public void O(boolean z10) {
        this.f25637w = z10;
    }

    public void P(@ColorInt int i10) {
        this.f25624j = i10;
    }

    public void Q(float f10) {
        this.f25639y = f10;
    }

    public void R(@Nullable n nVar) {
        this.f25632r = nVar;
    }

    public void S(@Nullable View view) {
        this.f25630p = view;
    }

    public void T(@IdRes int i10) {
        this.f25621g = i10;
    }

    public void U(int i10) {
        this.f25627m = i10;
    }

    public void V(@Nullable c cVar) {
        this.f25633s = cVar;
    }

    public void W(int i10) {
        this.f25628n = i10;
    }

    public void X(boolean z10) {
        this.f25616b = z10;
    }

    public void Y(@Nullable c cVar) {
        this.f25635u = cVar;
    }

    public void Z(@Nullable c cVar) {
        this.f25634t = cVar;
    }

    public void a0(@ColorInt int i10) {
        this.f25625k = i10;
    }

    public void c0(@Nullable c cVar) {
        this.f25636v = cVar;
    }

    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        f(transitionValues, this.f25630p, this.f25621g, this.f25632r);
    }

    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        f(transitionValues, this.f25629o, this.f25620f, this.f25631q);
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        String str;
        String str2;
        View view;
        View view2;
        TransitionValues transitionValues3 = transitionValues;
        TransitionValues transitionValues4 = transitionValues2;
        if (transitionValues3 == null || transitionValues4 == null) {
            return null;
        }
        RectF rectF = (RectF) transitionValues3.values.get(K);
        n nVar = (n) transitionValues3.values.get(L);
        if (rectF == null || nVar == null) {
            str = J;
            str2 = "Skipping due to null start bounds. Ensure start view is laid out and measured.";
        } else {
            RectF rectF2 = (RectF) transitionValues4.values.get(K);
            n nVar2 = (n) transitionValues4.values.get(L);
            if (rectF2 == null || nVar2 == null) {
                str = J;
                str2 = "Skipping due to null end bounds. Ensure end view is laid out and measured.";
            } else {
                View view3 = transitionValues3.view;
                View view4 = transitionValues4.view;
                View view5 = view4.getParent() != null ? view4 : view3;
                if (this.f25619e == view5.getId()) {
                    view = (View) view5.getParent();
                    view2 = view5;
                } else {
                    view = t.f(view5, this.f25619e);
                    view2 = null;
                }
                RectF h10 = t.h(view);
                float f10 = -h10.left;
                float f11 = -h10.top;
                RectF d10 = d(view, view2, f10, f11);
                rectF.offset(f10, f11);
                rectF2.offset(f10, f11);
                boolean H2 = H(rectF, rectF2);
                if (!this.f25618d) {
                    J(view5.getContext(), H2);
                }
                e eVar = new e(getPathMotion(), view3, rectF, nVar, i(this.f25638x, view3), view4, rectF2, nVar2, i(this.f25639y, view4), this.f25622h, this.f25623i, this.f25624j, this.f25625k, H2, this.f25637w, b.a(this.f25627m, H2), g.a(this.f25628n, H2, rectF, rectF2), b(H2), this.f25615a, (a) null);
                eVar.setBounds(Math.round(d10.left), Math.round(d10.top), Math.round(d10.right), Math.round(d10.bottom));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                ofFloat.addUpdateListener(new a(eVar));
                addListener(new b(view, eVar, view3, view4));
                return ofFloat;
            }
        }
        Log.w(str, str2);
        return null;
    }

    public void e0(@ColorInt int i10) {
        this.f25623i = i10;
    }

    public void f0(float f10) {
        this.f25638x = f10;
    }

    @ColorInt
    public int g() {
        return this.f25622h;
    }

    public void g0(@Nullable n nVar) {
        this.f25631q = nVar;
    }

    @Nullable
    public String[] getTransitionProperties() {
        return M;
    }

    @IdRes
    public int h() {
        return this.f25619e;
    }

    public void h0(@Nullable View view) {
        this.f25629o = view;
    }

    public void i0(@IdRes int i10) {
        this.f25620f = i10;
    }

    @ColorInt
    public int j() {
        return this.f25624j;
    }

    public void j0(int i10) {
        this.f25626l = i10;
    }

    public float k() {
        return this.f25639y;
    }

    @Nullable
    public n l() {
        return this.f25632r;
    }

    @Nullable
    public View n() {
        return this.f25630p;
    }

    @IdRes
    public int o() {
        return this.f25621g;
    }

    public int p() {
        return this.f25627m;
    }

    @Nullable
    public c q() {
        return this.f25633s;
    }

    public int r() {
        return this.f25628n;
    }

    @Nullable
    public c s() {
        return this.f25635u;
    }

    public void setPathMotion(@Nullable PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f25617c = true;
    }

    @Nullable
    public c t() {
        return this.f25634t;
    }

    @ColorInt
    public int u() {
        return this.f25625k;
    }

    @Nullable
    public c w() {
        return this.f25636v;
    }

    @ColorInt
    public int x() {
        return this.f25623i;
    }

    public float y() {
        return this.f25638x;
    }

    @Nullable
    public n z() {
        return this.f25631q;
    }
}
