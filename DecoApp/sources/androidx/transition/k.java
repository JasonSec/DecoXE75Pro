package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.q;
import androidx.core.view.ViewCompat;
import androidx.transition.d0;
import org.xmlpull.v1.XmlPullParser;

public class k extends Transition {
    private static final Property<e, PointF> O2 = new b(PointF.class, "translations");
    private static final String V1 = "android:changeTransform:transforms";
    private static final boolean V2 = true;

    /* renamed from: b2  reason: collision with root package name */
    private static final String f14621b2 = "android:changeTransform:parent";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f14622i2 = "android:changeTransform:parentMatrix";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f14623v2 = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f14624w2 = "android:changeTransform:intermediateMatrix";

    /* renamed from: x2  reason: collision with root package name */
    private static final String[] f14625x2 = {f14626y1, V1, f14622i2};

    /* renamed from: y1  reason: collision with root package name */
    private static final String f14626y1 = "android:changeTransform:matrix";

    /* renamed from: y2  reason: collision with root package name */
    private static final Property<e, float[]> f14627y2 = new a(float[].class, "nonTranslations");

    /* renamed from: i1  reason: collision with root package name */
    boolean f14628i1 = true;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f14629v1 = true;

    /* renamed from: x1  reason: collision with root package name */
    private Matrix f14630x1 = new Matrix();

    class a extends Property<e, float[]> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public float[] get(e eVar) {
            return null;
        }

        /* renamed from: b */
        public void set(e eVar, float[] fArr) {
            eVar.d(fArr);
        }
    }

    class b extends Property<e, PointF> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(e eVar) {
            return null;
        }

        /* renamed from: b */
        public void set(e eVar, PointF pointF) {
            eVar.c(pointF);
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f14631a;

        /* renamed from: b  reason: collision with root package name */
        private Matrix f14632b = new Matrix();

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f14633c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Matrix f14634d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f14635e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ f f14636f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e f14637g;

        c(boolean z10, Matrix matrix, View view, f fVar, e eVar) {
            this.f14633c = z10;
            this.f14634d = matrix;
            this.f14635e = view;
            this.f14636f = fVar;
            this.f14637g = eVar;
        }

        private void a(Matrix matrix) {
            this.f14632b.set(matrix);
            this.f14635e.setTag(d0.g.transition_transform, this.f14632b);
            this.f14636f.a(this.f14635e);
        }

        public void onAnimationCancel(Animator animator) {
            this.f14631a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f14631a) {
                if (!this.f14633c || !k.this.f14628i1) {
                    this.f14635e.setTag(d0.g.transition_transform, (Object) null);
                    this.f14635e.setTag(d0.g.parent_matrix, (Object) null);
                } else {
                    a(this.f14634d);
                }
            }
            c1.f(this.f14635e, (Matrix) null);
            this.f14636f.a(this.f14635e);
        }

        public void onAnimationPause(Animator animator) {
            a(this.f14637g.a());
        }

        public void onAnimationResume(Animator animator) {
            k.K0(this.f14635e);
        }
    }

    private static class d extends j0 {

        /* renamed from: a  reason: collision with root package name */
        private View f14639a;

        /* renamed from: b  reason: collision with root package name */
        private q f14640b;

        d(View view, q qVar) {
            this.f14639a = view;
            this.f14640b = qVar;
        }

        public void a(@NonNull Transition transition) {
            this.f14640b.setVisibility(0);
        }

        public void c(@NonNull Transition transition) {
            this.f14640b.setVisibility(4);
        }

        public void d(@NonNull Transition transition) {
            transition.l0(this);
            u.b(this.f14639a);
            this.f14639a.setTag(d0.g.transition_transform, (Object) null);
            this.f14639a.setTag(d0.g.parent_matrix, (Object) null);
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Matrix f14641a = new Matrix();

        /* renamed from: b  reason: collision with root package name */
        private final View f14642b;

        /* renamed from: c  reason: collision with root package name */
        private final float[] f14643c;

        /* renamed from: d  reason: collision with root package name */
        private float f14644d;

        /* renamed from: e  reason: collision with root package name */
        private float f14645e;

        e(View view, float[] fArr) {
            this.f14642b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f14643c = fArr2;
            this.f14644d = fArr2[2];
            this.f14645e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.f14643c;
            fArr[2] = this.f14644d;
            fArr[5] = this.f14645e;
            this.f14641a.setValues(fArr);
            c1.f(this.f14642b, this.f14641a);
        }

        /* access modifiers changed from: package-private */
        public Matrix a() {
            return this.f14641a;
        }

        /* access modifiers changed from: package-private */
        public void c(PointF pointF) {
            this.f14644d = pointF.x;
            this.f14645e = pointF.y;
            b();
        }

        /* access modifiers changed from: package-private */
        public void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f14643c, 0, fArr.length);
            b();
        }
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        final float f14646a;

        /* renamed from: b  reason: collision with root package name */
        final float f14647b;

        /* renamed from: c  reason: collision with root package name */
        final float f14648c;

        /* renamed from: d  reason: collision with root package name */
        final float f14649d;

        /* renamed from: e  reason: collision with root package name */
        final float f14650e;

        /* renamed from: f  reason: collision with root package name */
        final float f14651f;

        /* renamed from: g  reason: collision with root package name */
        final float f14652g;

        /* renamed from: h  reason: collision with root package name */
        final float f14653h;

        f(View view) {
            this.f14646a = view.getTranslationX();
            this.f14647b = view.getTranslationY();
            this.f14648c = ViewCompat.A0(view);
            this.f14649d = view.getScaleX();
            this.f14650e = view.getScaleY();
            this.f14651f = view.getRotationX();
            this.f14652g = view.getRotationY();
            this.f14653h = view.getRotation();
        }

        public void a(View view) {
            k.O0(view, this.f14646a, this.f14647b, this.f14648c, this.f14649d, this.f14650e, this.f14651f, this.f14652g, this.f14653h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.f14646a == this.f14646a && fVar.f14647b == this.f14647b && fVar.f14648c == this.f14648c && fVar.f14649d == this.f14649d && fVar.f14650e == this.f14650e && fVar.f14651f == this.f14651f && fVar.f14652g == this.f14652g && fVar.f14653h == this.f14653h;
        }

        public int hashCode() {
            float f10 = this.f14646a;
            int i10 = 0;
            int floatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
            float f11 = this.f14647b;
            int floatToIntBits2 = (floatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f14648c;
            int floatToIntBits3 = (floatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.f14649d;
            int floatToIntBits4 = (floatToIntBits3 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0)) * 31;
            float f14 = this.f14650e;
            int floatToIntBits5 = (floatToIntBits4 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.f14651f;
            int floatToIntBits6 = (floatToIntBits5 + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0)) * 31;
            float f16 = this.f14652g;
            int floatToIntBits7 = (floatToIntBits6 + (f16 != 0.0f ? Float.floatToIntBits(f16) : 0)) * 31;
            float f17 = this.f14653h;
            if (f17 != 0.0f) {
                i10 = Float.floatToIntBits(f17);
            }
            return floatToIntBits7 + i10;
        }
    }

    public k() {
    }

    @SuppressLint({"RestrictedApi"})
    public k(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14578g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f14628i1 = q.e(obtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f14629v1 = q.e(obtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        obtainStyledAttributes.recycle();
    }

    private void E0(p0 p0Var) {
        View view = p0Var.f14719b;
        if (view.getVisibility() != 8) {
            p0Var.f14718a.put(f14621b2, view.getParent());
            p0Var.f14718a.put(V1, new f(view));
            Matrix matrix = view.getMatrix();
            p0Var.f14718a.put(f14626y1, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f14629v1) {
                Matrix matrix2 = new Matrix();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                c1.j(viewGroup, matrix2);
                matrix2.preTranslate((float) (-viewGroup.getScrollX()), (float) (-viewGroup.getScrollY()));
                p0Var.f14718a.put(f14622i2, matrix2);
                p0Var.f14718a.put(f14624w2, view.getTag(d0.g.transition_transform));
                p0Var.f14718a.put(f14623v2, view.getTag(d0.g.parent_matrix));
            }
        }
    }

    private void F0(ViewGroup viewGroup, p0 p0Var, p0 p0Var2) {
        View view = p0Var2.f14719b;
        Matrix matrix = new Matrix((Matrix) p0Var2.f14718a.get(f14622i2));
        c1.k(viewGroup, matrix);
        q a10 = u.a(view, viewGroup, matrix);
        if (a10 != null) {
            a10.a((ViewGroup) p0Var.f14718a.get(f14621b2), p0Var.f14719b);
            Transition transition = this;
            while (true) {
                Transition transition2 = transition.f14454r;
                if (transition2 == null) {
                    break;
                }
                transition = transition2;
            }
            transition.a(new d(view, a10));
            if (V2) {
                View view2 = p0Var.f14719b;
                if (view2 != p0Var2.f14719b) {
                    c1.h(view2, 0.0f);
                }
                c1.h(view, 1.0f);
            }
        }
    }

    private ObjectAnimator G0(p0 p0Var, p0 p0Var2, boolean z10) {
        Matrix matrix = (Matrix) p0Var.f14718a.get(f14626y1);
        Matrix matrix2 = (Matrix) p0Var2.f14718a.get(f14626y1);
        if (matrix == null) {
            matrix = x.f14767a;
        }
        if (matrix2 == null) {
            matrix2 = x.f14767a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        View view = p0Var2.f14719b;
        K0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, new PropertyValuesHolder[]{PropertyValuesHolder.ofObject(f14627y2, new o(new float[9]), new float[][]{fArr, fArr2}), c0.a(O2, N().a(fArr[2], fArr[5], fArr2[2], fArr2[5]))});
        c cVar = new c(z10, matrix3, view, (f) p0Var2.f14718a.get(V1), eVar);
        ofPropertyValuesHolder.addListener(cVar);
        a.a(ofPropertyValuesHolder, cVar);
        return ofPropertyValuesHolder;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r5 == r4.f14719b) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        if (r4 == r5) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean J0(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            boolean r0 = r3.Z(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001a
            boolean r0 = r3.Z(r5)
            if (r0 != 0) goto L_0x000f
            goto L_0x001a
        L_0x000f:
            androidx.transition.p0 r4 = r3.L(r4, r1)
            if (r4 == 0) goto L_0x001f
            android.view.View r4 = r4.f14719b
            if (r5 != r4) goto L_0x001d
            goto L_0x001e
        L_0x001a:
            if (r4 != r5) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = r2
        L_0x001e:
            r2 = r1
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.k.J0(android.view.ViewGroup, android.view.ViewGroup):boolean");
    }

    static void K0(View view) {
        O0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void L0(p0 p0Var, p0 p0Var2) {
        Matrix matrix = (Matrix) p0Var2.f14718a.get(f14622i2);
        p0Var2.f14719b.setTag(d0.g.parent_matrix, matrix);
        Matrix matrix2 = this.f14630x1;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) p0Var.f14718a.get(f14626y1);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            p0Var.f14718a.put(f14626y1, matrix3);
        }
        matrix3.postConcat((Matrix) p0Var.f14718a.get(f14622i2));
        matrix3.postConcat(matrix2);
    }

    static void O0(View view, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        view.setTranslationX(f10);
        view.setTranslationY(f11);
        ViewCompat.w2(view, f12);
        view.setScaleX(f13);
        view.setScaleY(f14);
        view.setRotationX(f15);
        view.setRotationY(f16);
        view.setRotation(f17);
    }

    public boolean H0() {
        return this.f14629v1;
    }

    public boolean I0() {
        return this.f14628i1;
    }

    public void M0(boolean z10) {
        this.f14629v1 = z10;
    }

    public void N0(boolean z10) {
        this.f14628i1 = z10;
    }

    @NonNull
    public String[] V() {
        return f14625x2;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
        if (!V2) {
            ((ViewGroup) p0Var.f14719b.getParent()).startViewTransition(p0Var.f14719b);
        }
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        if (p0Var == null || p0Var2 == null || !p0Var.f14718a.containsKey(f14621b2) || !p0Var2.f14718a.containsKey(f14621b2)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) p0Var.f14718a.get(f14621b2);
        boolean z10 = this.f14629v1 && !J0(viewGroup2, (ViewGroup) p0Var2.f14718a.get(f14621b2));
        Matrix matrix = (Matrix) p0Var.f14718a.get(f14624w2);
        if (matrix != null) {
            p0Var.f14718a.put(f14626y1, matrix);
        }
        Matrix matrix2 = (Matrix) p0Var.f14718a.get(f14623v2);
        if (matrix2 != null) {
            p0Var.f14718a.put(f14622i2, matrix2);
        }
        if (z10) {
            L0(p0Var, p0Var2);
        }
        ObjectAnimator G0 = G0(p0Var, p0Var2, z10);
        if (z10 && G0 != null && this.f14628i1) {
            F0(viewGroup, p0Var, p0Var2);
        } else if (!V2) {
            viewGroup2.endViewTransition(p0Var.f14719b);
        }
        return G0;
    }
}
