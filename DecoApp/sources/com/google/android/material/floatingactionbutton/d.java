package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.w;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import com.zyyoona7.wheel.WheelView;
import java.util.ArrayList;
import java.util.Iterator;
import v2.a;

class d {
    static final TimeInterpolator D = com.google.android.material.animation.b.f22513c;
    static final long E = 100;
    static final long F = 100;
    static final int G = 0;
    static final int H = 1;
    static final int I = 2;
    static final float J = 1.5f;
    private static final float K = 0.0f;
    private static final float L = 0.4f;
    private static final float M = 0.4f;
    private static final float N = 1.0f;
    private static final float O = 1.0f;
    private static final float P = 1.0f;
    private static final float Q = 0.0f;
    private static final float R = 0.0f;
    private static final int S = a.c.motionDurationLong2;
    private static final int T = a.c.motionEasingEmphasizedInterpolator;
    private static final int U = a.c.motionDurationMedium1;
    private static final int V = a.c.motionEasingEmphasizedAccelerateInterpolator;
    static final int[] W = {16842919, 16842910};
    static final int[] X = {16843623, 16842908, 16842910};
    static final int[] Y = {16842908, 16842910};
    static final int[] Z = {16843623, 16842910};

    /* renamed from: a0  reason: collision with root package name */
    static final int[] f23893a0 = {16842910};

    /* renamed from: b0  reason: collision with root package name */
    static final int[] f23894b0 = new int[0];
    private final RectF A = new RectF();
    private final Matrix B = new Matrix();
    @Nullable
    private ViewTreeObserver.OnPreDrawListener C;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    n f23895a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    MaterialShapeDrawable f23896b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    Drawable f23897c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    c f23898d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    Drawable f23899e;

    /* renamed from: f  reason: collision with root package name */
    boolean f23900f;

    /* renamed from: g  reason: collision with root package name */
    boolean f23901g = true;

    /* renamed from: h  reason: collision with root package name */
    float f23902h;

    /* renamed from: i  reason: collision with root package name */
    float f23903i;

    /* renamed from: j  reason: collision with root package name */
    float f23904j;

    /* renamed from: k  reason: collision with root package name */
    int f23905k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private final w f23906l;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public Animator f23907m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private com.google.android.material.animation.i f23908n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private com.google.android.material.animation.i f23909o;

    /* renamed from: p  reason: collision with root package name */
    private float f23910p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public float f23911q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    private int f23912r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public int f23913s = 0;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f23914t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f23915u;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<j> f23916v;

    /* renamed from: w  reason: collision with root package name */
    final FloatingActionButton f23917w;

    /* renamed from: x  reason: collision with root package name */
    final com.google.android.material.shadow.b f23918x;

    /* renamed from: y  reason: collision with root package name */
    private final Rect f23919y = new Rect();

    /* renamed from: z  reason: collision with root package name */
    private final RectF f23920z = new RectF();

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f23921a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f23922b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f23923c;

        a(boolean z10, k kVar) {
            this.f23922b = z10;
            this.f23923c = kVar;
        }

        public void onAnimationCancel(Animator animator) {
            this.f23921a = true;
        }

        public void onAnimationEnd(Animator animator) {
            int unused = d.this.f23913s = 0;
            Animator unused2 = d.this.f23907m = null;
            if (!this.f23921a) {
                FloatingActionButton floatingActionButton = d.this.f23917w;
                boolean z10 = this.f23922b;
                floatingActionButton.c(z10 ? 8 : 4, z10);
                k kVar = this.f23923c;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }

        public void onAnimationStart(Animator animator) {
            d.this.f23917w.c(0, this.f23922b);
            int unused = d.this.f23913s = 1;
            Animator unused2 = d.this.f23907m = animator;
            this.f23921a = false;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f23925a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f23926b;

        b(boolean z10, k kVar) {
            this.f23925a = z10;
            this.f23926b = kVar;
        }

        public void onAnimationEnd(Animator animator) {
            int unused = d.this.f23913s = 0;
            Animator unused2 = d.this.f23907m = null;
            k kVar = this.f23926b;
            if (kVar != null) {
                kVar.a();
            }
        }

        public void onAnimationStart(Animator animator) {
            d.this.f23917w.c(0, this.f23925a);
            int unused = d.this.f23913s = 2;
            Animator unused2 = d.this.f23907m = animator;
        }
    }

    class c extends com.google.android.material.animation.h {
        c() {
        }

        /* renamed from: a */
        public Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            float unused = d.this.f23911q = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d  reason: collision with other inner class name */
    class C0261d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f23929a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f23930b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f23931c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f23932d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f23933e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ float f23934f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ float f23935g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Matrix f23936h;

        C0261d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f23929a = f10;
            this.f23930b = f11;
            this.f23931c = f12;
            this.f23932d = f13;
            this.f23933e = f14;
            this.f23934f = f15;
            this.f23935g = f16;
            this.f23936h = matrix;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            d.this.f23917w.setAlpha(com.google.android.material.animation.b.b(this.f23929a, this.f23930b, 0.0f, 0.2f, floatValue));
            d.this.f23917w.setScaleX(com.google.android.material.animation.b.a(this.f23931c, this.f23932d, floatValue));
            d.this.f23917w.setScaleY(com.google.android.material.animation.b.a(this.f23933e, this.f23932d, floatValue));
            float unused = d.this.f23911q = com.google.android.material.animation.b.a(this.f23934f, this.f23935g, floatValue);
            d.this.h(com.google.android.material.animation.b.a(this.f23934f, this.f23935g, floatValue), this.f23936h);
            d.this.f23917w.setImageMatrix(this.f23936h);
        }
    }

    class e implements TypeEvaluator<Float> {

        /* renamed from: a  reason: collision with root package name */
        FloatEvaluator f23938a = new FloatEvaluator();

        e() {
        }

        /* renamed from: a */
        public Float evaluate(float f10, Float f11, Float f12) {
            float floatValue = this.f23938a.evaluate(f10, f11, f12).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        public boolean onPreDraw() {
            d.this.H();
            return true;
        }
    }

    private class g extends m {
        g() {
            super(d.this, (a) null);
        }

        /* access modifiers changed from: protected */
        public float a() {
            return 0.0f;
        }
    }

    private class h extends m {
        h() {
            super(d.this, (a) null);
        }

        /* access modifiers changed from: protected */
        public float a() {
            d dVar = d.this;
            return dVar.f23902h + dVar.f23903i;
        }
    }

    private class i extends m {
        i() {
            super(d.this, (a) null);
        }

        /* access modifiers changed from: protected */
        public float a() {
            d dVar = d.this;
            return dVar.f23902h + dVar.f23904j;
        }
    }

    interface j {
        void a();

        void b();
    }

    interface k {
        void a();

        void b();
    }

    private class l extends m {
        l() {
            super(d.this, (a) null);
        }

        /* access modifiers changed from: protected */
        public float a() {
            return d.this.f23902h;
        }
    }

    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f23945a;

        /* renamed from: b  reason: collision with root package name */
        private float f23946b;

        /* renamed from: c  reason: collision with root package name */
        private float f23947c;

        private m() {
        }

        /* synthetic */ m(d dVar, a aVar) {
            this();
        }

        /* access modifiers changed from: protected */
        public abstract float a();

        public void onAnimationEnd(Animator animator) {
            d.this.j0((float) ((int) this.f23947c));
            this.f23945a = false;
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.f23945a) {
                MaterialShapeDrawable materialShapeDrawable = d.this.f23896b;
                this.f23946b = materialShapeDrawable == null ? 0.0f : materialShapeDrawable.x();
                this.f23947c = a();
                this.f23945a = true;
            }
            d dVar = d.this;
            float f10 = this.f23946b;
            dVar.j0((float) ((int) (f10 + ((this.f23947c - f10) * valueAnimator.getAnimatedFraction()))));
        }
    }

    d(FloatingActionButton floatingActionButton, com.google.android.material.shadow.b bVar) {
        this.f23917w = floatingActionButton;
        this.f23918x = bVar;
        w wVar = new w();
        this.f23906l = wVar;
        wVar.a(W, k(new i()));
        wVar.a(X, k(new h()));
        wVar.a(Y, k(new h()));
        wVar.a(Z, k(new h()));
        wVar.a(f23893a0, k(new l()));
        wVar.a(f23894b0, k(new g()));
        this.f23910p = floatingActionButton.getRotation();
    }

    private boolean d0() {
        return ViewCompat.U0(this.f23917w) && !this.f23917w.isInEditMode();
    }

    /* access modifiers changed from: private */
    public void h(float f10, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f23917w.getDrawable();
        if (drawable != null && this.f23912r != 0) {
            RectF rectF = this.f23920z;
            RectF rectF2 = this.A;
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            int i10 = this.f23912r;
            rectF2.set(0.0f, 0.0f, (float) i10, (float) i10);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i11 = this.f23912r;
            matrix.postScale(f10, f10, ((float) i11) / 2.0f, ((float) i11) / 2.0f);
        }
    }

    @NonNull
    private AnimatorSet i(@NonNull com.google.android.material.animation.i iVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f23917w, View.ALPHA, new float[]{f10});
        iVar.h("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f23917w, View.SCALE_X, new float[]{f11});
        iVar.h("scale").a(ofFloat2);
        k0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f23917w, View.SCALE_Y, new float[]{f11});
        iVar.h("scale").a(ofFloat3);
        k0(ofFloat3);
        arrayList.add(ofFloat3);
        h(f12, this.B);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f23917w, new com.google.android.material.animation.g(), new c(), new Matrix[]{new Matrix(this.B)});
        iVar.h("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.animation.c.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new C0261d(this.f23917w.getAlpha(), f10, this.f23917w.getScaleX(), f11, this.f23917w.getScaleY(), this.f23911q, f12, new Matrix(this.B)));
        arrayList.add(ofFloat);
        com.google.android.material.animation.c.a(animatorSet, arrayList);
        animatorSet.setDuration((long) c3.a.f(this.f23917w.getContext(), i10, this.f23917w.getContext().getResources().getInteger(a.i.material_motion_duration_long_1)));
        animatorSet.setInterpolator(c3.a.g(this.f23917w.getContext(), i11, com.google.android.material.animation.b.f22512b));
        return animatorSet;
    }

    @NonNull
    private ValueAnimator k(@NonNull m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
        return valueAnimator;
    }

    private void k0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT == 26) {
            objectAnimator.setEvaluator(new e());
        }
    }

    @NonNull
    private ViewTreeObserver.OnPreDrawListener r() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    /* access modifiers changed from: package-private */
    public void A() {
        this.f23906l.c();
    }

    /* access modifiers changed from: package-private */
    public void B() {
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            com.google.android.material.shape.j.f(this.f23917w, materialShapeDrawable);
        }
        if (N()) {
            this.f23917w.getViewTreeObserver().addOnPreDrawListener(r());
        }
    }

    /* access modifiers changed from: package-private */
    public void C() {
    }

    /* access modifiers changed from: package-private */
    public void D() {
        ViewTreeObserver viewTreeObserver = this.f23917w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void E(int[] iArr) {
        this.f23906l.d(iArr);
    }

    /* access modifiers changed from: package-private */
    public void F(float f10, float f11, float f12) {
        i0();
        j0(f10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: android.graphics.drawable.InsetDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: android.graphics.drawable.InsetDrawable} */
    /* JADX WARNING: type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G(@androidx.annotation.NonNull android.graphics.Rect r8) {
        /*
            r7 = this;
            android.graphics.drawable.Drawable r0 = r7.f23899e
            java.lang.String r1 = "Didn't initialize content background"
            androidx.core.util.r.m(r0, r1)
            boolean r0 = r7.c0()
            if (r0 == 0) goto L_0x0020
            android.graphics.drawable.InsetDrawable r0 = new android.graphics.drawable.InsetDrawable
            android.graphics.drawable.Drawable r2 = r7.f23899e
            int r3 = r8.left
            int r4 = r8.top
            int r5 = r8.right
            int r6 = r8.bottom
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            com.google.android.material.shadow.b r8 = r7.f23918x
            goto L_0x0024
        L_0x0020:
            com.google.android.material.shadow.b r8 = r7.f23918x
            android.graphics.drawable.Drawable r0 = r7.f23899e
        L_0x0024:
            r8.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.d.G(android.graphics.Rect):void");
    }

    /* access modifiers changed from: package-private */
    public void H() {
        float rotation = this.f23917w.getRotation();
        if (this.f23910p != rotation) {
            this.f23910p = rotation;
            g0();
        }
    }

    /* access modifiers changed from: package-private */
    public void I() {
        ArrayList<j> arrayList = this.f23916v;
        if (arrayList != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void J() {
        ArrayList<j> arrayList = this.f23916v;
        if (arrayList != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    public void K(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f23915u;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* access modifiers changed from: package-private */
    public void L(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f23914t;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* access modifiers changed from: package-private */
    public void M(@NonNull j jVar) {
        ArrayList<j> arrayList = this.f23916v;
        if (arrayList != null) {
            arrayList.remove(jVar);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean N() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public void O(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        c cVar = this.f23898d;
        if (cVar != null) {
            cVar.d(colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public void P(@Nullable PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* access modifiers changed from: package-private */
    public final void Q(float f10) {
        if (this.f23902h != f10) {
            this.f23902h = f10;
            F(f10, this.f23903i, this.f23904j);
        }
    }

    /* access modifiers changed from: package-private */
    public void R(boolean z10) {
        this.f23900f = z10;
    }

    /* access modifiers changed from: package-private */
    public final void S(@Nullable com.google.android.material.animation.i iVar) {
        this.f23909o = iVar;
    }

    /* access modifiers changed from: package-private */
    public final void T(float f10) {
        if (this.f23903i != f10) {
            this.f23903i = f10;
            F(this.f23902h, f10, this.f23904j);
        }
    }

    /* access modifiers changed from: package-private */
    public final void U(float f10) {
        this.f23911q = f10;
        Matrix matrix = this.B;
        h(f10, matrix);
        this.f23917w.setImageMatrix(matrix);
    }

    /* access modifiers changed from: package-private */
    public final void V(int i10) {
        if (this.f23912r != i10) {
            this.f23912r = i10;
            h0();
        }
    }

    /* access modifiers changed from: package-private */
    public void W(int i10) {
        this.f23905k = i10;
    }

    /* access modifiers changed from: package-private */
    public final void X(float f10) {
        if (this.f23904j != f10) {
            this.f23904j = f10;
            F(this.f23902h, this.f23903i, f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.f23897c;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.o(drawable, com.google.android.material.ripple.b.e(colorStateList));
        }
    }

    /* access modifiers changed from: package-private */
    public void Z(boolean z10) {
        this.f23901g = z10;
        i0();
    }

    /* access modifiers changed from: package-private */
    public final void a0(@NonNull n nVar) {
        this.f23895a = nVar;
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(nVar);
        }
        Drawable drawable = this.f23897c;
        if (drawable instanceof r) {
            ((r) drawable).setShapeAppearanceModel(nVar);
        }
        c cVar = this.f23898d;
        if (cVar != null) {
            cVar.g(nVar);
        }
    }

    /* access modifiers changed from: package-private */
    public final void b0(@Nullable com.google.android.material.animation.i iVar) {
        this.f23908n = iVar;
    }

    /* access modifiers changed from: package-private */
    public boolean c0() {
        return true;
    }

    public void e(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f23915u == null) {
            this.f23915u = new ArrayList<>();
        }
        this.f23915u.add(animatorListener);
    }

    /* access modifiers changed from: package-private */
    public final boolean e0() {
        return !this.f23900f || this.f23917w.getSizeDimension() >= this.f23905k;
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f23914t == null) {
            this.f23914t = new ArrayList<>();
        }
        this.f23914t.add(animatorListener);
    }

    /* access modifiers changed from: package-private */
    public void f0(@Nullable k kVar, boolean z10) {
        if (!z()) {
            Animator animator = this.f23907m;
            if (animator != null) {
                animator.cancel();
            }
            boolean z11 = this.f23908n == null;
            if (d0()) {
                if (this.f23917w.getVisibility() != 0) {
                    float f10 = 0.0f;
                    this.f23917w.setAlpha(0.0f);
                    this.f23917w.setScaleY(z11 ? 0.4f : 0.0f);
                    this.f23917w.setScaleX(z11 ? 0.4f : 0.0f);
                    if (z11) {
                        f10 = 0.4f;
                    }
                    U(f10);
                }
                com.google.android.material.animation.i iVar = this.f23908n;
                AnimatorSet i10 = iVar != null ? i(iVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f, S, T);
                i10.addListener(new b(z10, kVar));
                ArrayList<Animator.AnimatorListener> arrayList = this.f23914t;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        i10.addListener(it2.next());
                    }
                }
                i10.start();
                return;
            }
            this.f23917w.c(0, z10);
            this.f23917w.setAlpha(1.0f);
            this.f23917w.setScaleY(1.0f);
            this.f23917w.setScaleX(1.0f);
            U(1.0f);
            if (kVar != null) {
                kVar.a();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull j jVar) {
        if (this.f23916v == null) {
            this.f23916v = new ArrayList<>();
        }
        this.f23916v.add(jVar);
    }

    /* access modifiers changed from: package-private */
    public void g0() {
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.w0((int) this.f23910p);
        }
    }

    /* access modifiers changed from: package-private */
    public final void h0() {
        U(this.f23911q);
    }

    /* access modifiers changed from: package-private */
    public final void i0() {
        Rect rect = this.f23919y;
        s(rect);
        G(rect);
        this.f23918x.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* access modifiers changed from: package-private */
    public void j0(float f10) {
        MaterialShapeDrawable materialShapeDrawable = this.f23896b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.n0(f10);
        }
    }

    /* access modifiers changed from: package-private */
    public MaterialShapeDrawable l() {
        return new MaterialShapeDrawable((n) androidx.core.util.r.l(this.f23895a));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Drawable m() {
        return this.f23899e;
    }

    /* access modifiers changed from: package-private */
    public float n() {
        return this.f23902h;
    }

    /* access modifiers changed from: package-private */
    public boolean o() {
        return this.f23900f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final com.google.android.material.animation.i p() {
        return this.f23909o;
    }

    /* access modifiers changed from: package-private */
    public float q() {
        return this.f23903i;
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull Rect rect) {
        int sizeDimension = this.f23900f ? (this.f23905k - this.f23917w.getSizeDimension()) / 2 : 0;
        float n10 = this.f23901g ? n() + this.f23904j : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil((double) n10));
        int max2 = Math.max(sizeDimension, (int) Math.ceil((double) (n10 * 1.5f)));
        rect.set(max, max2, max, max2);
    }

    /* access modifiers changed from: package-private */
    public float t() {
        return this.f23904j;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final n u() {
        return this.f23895a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final com.google.android.material.animation.i v() {
        return this.f23908n;
    }

    /* access modifiers changed from: package-private */
    public void w(@Nullable k kVar, boolean z10) {
        if (!y()) {
            Animator animator = this.f23907m;
            if (animator != null) {
                animator.cancel();
            }
            if (d0()) {
                com.google.android.material.animation.i iVar = this.f23909o;
                AnimatorSet i10 = iVar != null ? i(iVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f, U, V);
                i10.addListener(new a(z10, kVar));
                ArrayList<Animator.AnimatorListener> arrayList = this.f23915u;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        i10.addListener(it2.next());
                    }
                }
                i10.start();
                return;
            }
            this.f23917w.c(z10 ? 8 : 4, z10);
            if (kVar != null) {
                kVar.b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void x(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        MaterialShapeDrawable l10 = l();
        this.f23896b = l10;
        l10.setTintList(colorStateList);
        if (mode != null) {
            this.f23896b.setTintMode(mode);
        }
        this.f23896b.v0(WheelView.DEFAULT_NORMAL_TEXT_COLOR);
        this.f23896b.Z(this.f23917w.getContext());
        com.google.android.material.ripple.a aVar = new com.google.android.material.ripple.a(this.f23896b.getShapeAppearanceModel());
        aVar.setTintList(com.google.android.material.ripple.b.e(colorStateList2));
        this.f23897c = aVar;
        this.f23899e = new LayerDrawable(new Drawable[]{(Drawable) androidx.core.util.r.l(this.f23896b), aVar});
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f23917w.getVisibility() == 0 ? this.f23913s == 1 : this.f23913s != 2;
    }

    /* access modifiers changed from: package-private */
    public boolean z() {
        return this.f23917w.getVisibility() != 0 ? this.f23913s == 2 : this.f23913s != 1;
    }
}
