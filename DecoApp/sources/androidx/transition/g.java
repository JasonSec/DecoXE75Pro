package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.q;
import androidx.core.view.ViewCompat;
import java.util.Map;

public class g extends Transition {
    private static final Property<View, PointF> E3;
    private static e0 M3 = new e0();
    private static final Property<k, PointF> O2;
    private static final String V1 = "android:changeBounds:clip";
    private static final Property<View, PointF> V2;

    /* renamed from: b2  reason: collision with root package name */
    private static final String f14528b2 = "android:changeBounds:parent";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f14529i2 = "android:changeBounds:windowX";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f14530v2 = "android:changeBounds:windowY";

    /* renamed from: w2  reason: collision with root package name */
    private static final String[] f14531w2 = {f14534y1, V1, f14528b2, f14529i2, f14530v2};

    /* renamed from: w3  reason: collision with root package name */
    private static final Property<View, PointF> f14532w3;

    /* renamed from: x2  reason: collision with root package name */
    private static final Property<Drawable, PointF> f14533x2;

    /* renamed from: y1  reason: collision with root package name */
    private static final String f14534y1 = "android:changeBounds:bounds";

    /* renamed from: y2  reason: collision with root package name */
    private static final Property<k, PointF> f14535y2;

    /* renamed from: i1  reason: collision with root package name */
    private int[] f14536i1 = new int[2];

    /* renamed from: v1  reason: collision with root package name */
    private boolean f14537v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f14538x1 = false;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f14539a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f14540b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f14541c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f14542d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f14539a = viewGroup;
            this.f14540b = bitmapDrawable;
            this.f14541c = view;
            this.f14542d = f10;
        }

        public void onAnimationEnd(Animator animator) {
            c1.b(this.f14539a).b(this.f14540b);
            c1.h(this.f14541c, this.f14542d);
        }
    }

    class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f14544a = new Rect();

        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f14544a);
            Rect rect = this.f14544a;
            return new PointF((float) rect.left, (float) rect.top);
        }

        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f14544a);
            this.f14544a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f14544a);
        }
    }

    class c extends Property<k, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c1.g(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c1.g(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: androidx.transition.g$g  reason: collision with other inner class name */
    class C0141g extends Property<View, PointF> {
        C0141g(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            c1.g(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f14545a;
        private k mViewBounds;

        h(k kVar) {
            this.f14545a = kVar;
            this.mViewBounds = kVar;
        }
    }

    class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f14547a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f14548b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f14549c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f14550d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f14551e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f14552f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f14553g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f14548b = view;
            this.f14549c = rect;
            this.f14550d = i10;
            this.f14551e = i11;
            this.f14552f = i12;
            this.f14553g = i13;
        }

        public void onAnimationCancel(Animator animator) {
            this.f14547a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f14547a) {
                ViewCompat.M1(this.f14548b, this.f14549c);
                c1.g(this.f14548b, this.f14550d, this.f14551e, this.f14552f, this.f14553g);
            }
        }
    }

    class j extends j0 {

        /* renamed from: a  reason: collision with root package name */
        boolean f14555a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f14556b;

        j(ViewGroup viewGroup) {
            this.f14556b = viewGroup;
        }

        public void a(@NonNull Transition transition) {
            x0.d(this.f14556b, true);
        }

        public void c(@NonNull Transition transition) {
            x0.d(this.f14556b, false);
        }

        public void d(@NonNull Transition transition) {
            if (!this.f14555a) {
                x0.d(this.f14556b, false);
            }
            transition.l0(this);
        }

        public void e(@NonNull Transition transition) {
            x0.d(this.f14556b, false);
            this.f14555a = true;
        }
    }

    private static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f14558a;

        /* renamed from: b  reason: collision with root package name */
        private int f14559b;

        /* renamed from: c  reason: collision with root package name */
        private int f14560c;

        /* renamed from: d  reason: collision with root package name */
        private int f14561d;

        /* renamed from: e  reason: collision with root package name */
        private View f14562e;

        /* renamed from: f  reason: collision with root package name */
        private int f14563f;

        /* renamed from: g  reason: collision with root package name */
        private int f14564g;

        k(View view) {
            this.f14562e = view;
        }

        private void b() {
            c1.g(this.f14562e, this.f14558a, this.f14559b, this.f14560c, this.f14561d);
            this.f14563f = 0;
            this.f14564g = 0;
        }

        /* access modifiers changed from: package-private */
        public void a(PointF pointF) {
            this.f14560c = Math.round(pointF.x);
            this.f14561d = Math.round(pointF.y);
            int i10 = this.f14564g + 1;
            this.f14564g = i10;
            if (this.f14563f == i10) {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(PointF pointF) {
            this.f14558a = Math.round(pointF.x);
            this.f14559b = Math.round(pointF.y);
            int i10 = this.f14563f + 1;
            this.f14563f = i10;
            if (i10 == this.f14564g) {
                b();
            }
        }
    }

    static {
        Class<PointF> cls = PointF.class;
        f14533x2 = new b(cls, "boundsOrigin");
        f14535y2 = new c(cls, "topLeft");
        O2 = new d(cls, "bottomRight");
        V2 = new e(cls, "bottomRight");
        f14532w3 = new f(cls, "topLeft");
        E3 = new C0141g(cls, "position");
    }

    public g() {
    }

    @SuppressLint({"RestrictedApi"})
    public g(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14575d);
        boolean e10 = q.e(obtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        H0(e10);
    }

    private void E0(p0 p0Var) {
        View view = p0Var.f14719b;
        if (ViewCompat.U0(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            p0Var.f14718a.put(f14534y1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            p0Var.f14718a.put(f14528b2, p0Var.f14719b.getParent());
            if (this.f14538x1) {
                p0Var.f14719b.getLocationInWindow(this.f14536i1);
                p0Var.f14718a.put(f14529i2, Integer.valueOf(this.f14536i1[0]));
                p0Var.f14718a.put(f14530v2, Integer.valueOf(this.f14536i1[1]));
            }
            if (this.f14537v1) {
                p0Var.f14718a.put(V1, ViewCompat.P(view));
            }
        }
    }

    private boolean G0(View view, View view2) {
        if (!this.f14538x1) {
            return true;
        }
        p0 L = L(view, true);
        if (L == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == L.f14719b) {
            return true;
        }
        return false;
    }

    public boolean F0() {
        return this.f14537v1;
    }

    public void H0(boolean z10) {
        this.f14537v1 = z10;
    }

    @NonNull
    public String[] V() {
        return f14531w2;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        int i10;
        View view;
        Animator animator;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimator;
        Property<View, PointF> property;
        Path path;
        p0 p0Var3 = p0Var;
        p0 p0Var4 = p0Var2;
        if (p0Var3 == null || p0Var4 == null) {
            return null;
        }
        Map<String, Object> map = p0Var3.f14718a;
        Map<String, Object> map2 = p0Var4.f14718a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f14528b2);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f14528b2);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = p0Var4.f14719b;
        if (G0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) p0Var3.f14718a.get(f14534y1);
            Rect rect3 = (Rect) p0Var4.f14718a.get(f14534y1);
            int i12 = rect2.left;
            int i13 = rect3.left;
            int i14 = rect2.top;
            int i15 = rect3.top;
            int i16 = rect2.right;
            int i17 = rect3.right;
            int i18 = rect2.bottom;
            int i19 = rect3.bottom;
            int i20 = i16 - i12;
            int i21 = i18 - i14;
            int i22 = i17 - i13;
            int i23 = i19 - i15;
            View view3 = view2;
            Rect rect4 = (Rect) p0Var3.f14718a.get(V1);
            Rect rect5 = (Rect) p0Var4.f14718a.get(V1);
            if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
                i10 = 0;
            } else {
                i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
                if (!(i16 == i17 && i18 == i19)) {
                    i10++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i10++;
            }
            if (i10 <= 0) {
                return null;
            }
            Rect rect6 = rect5;
            Rect rect7 = rect4;
            if (!this.f14537v1) {
                view = view3;
                c1.g(view, i12, i14, i16, i18);
                if (i10 == 2) {
                    if (i20 == i22 && i21 == i23) {
                        path = N().a((float) i12, (float) i14, (float) i13, (float) i15);
                        property = E3;
                    } else {
                        k kVar = new k(view);
                        ObjectAnimator a10 = y.a(kVar, f14535y2, N().a((float) i12, (float) i14, (float) i13, (float) i15));
                        ObjectAnimator a11 = y.a(kVar, O2, N().a((float) i16, (float) i18, (float) i17, (float) i19));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(new Animator[]{a10, a11});
                        animatorSet.addListener(new h(kVar));
                        animator = animatorSet;
                    }
                } else if (i12 == i13 && i14 == i15) {
                    path = N().a((float) i16, (float) i18, (float) i17, (float) i19);
                    property = V2;
                } else {
                    path = N().a((float) i12, (float) i14, (float) i13, (float) i15);
                    property = f14532w3;
                }
                animator = y.a(view, property, path);
            } else {
                view = view3;
                c1.g(view, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
                ObjectAnimator a12 = (i12 == i13 && i14 == i15) ? null : y.a(view, E3, N().a((float) i12, (float) i14, (float) i13, (float) i15));
                if (rect7 == null) {
                    i11 = 0;
                    rect = new Rect(0, 0, i20, i21);
                } else {
                    i11 = 0;
                    rect = rect7;
                }
                Rect rect8 = rect6 == null ? new Rect(i11, i11, i22, i23) : rect6;
                if (!rect.equals(rect8)) {
                    ViewCompat.M1(view, rect);
                    e0 e0Var = M3;
                    Object[] objArr = new Object[2];
                    objArr[i11] = rect;
                    objArr[1] = rect8;
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", e0Var, objArr);
                    ofObject.addListener(new i(view, rect6, i13, i15, i17, i19));
                    objectAnimator = ofObject;
                } else {
                    objectAnimator = null;
                }
                animator = o0.c(a12, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                x0.d(viewGroup4, true);
                a(new j(viewGroup4));
            }
            return animator;
        }
        int intValue = ((Integer) p0Var3.f14718a.get(f14529i2)).intValue();
        int intValue2 = ((Integer) p0Var3.f14718a.get(f14530v2)).intValue();
        int intValue3 = ((Integer) p0Var4.f14718a.get(f14529i2)).intValue();
        int intValue4 = ((Integer) p0Var4.f14718a.get(f14530v2)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f14536i1);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        float c10 = c1.c(view2);
        c1.h(view2, 0.0f);
        c1.b(viewGroup).a(bitmapDrawable);
        z N = N();
        int[] iArr = this.f14536i1;
        int i24 = iArr[0];
        int i25 = iArr[1];
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, new PropertyValuesHolder[]{c0.a(f14533x2, N.a((float) (intValue - i24), (float) (intValue2 - i25), (float) (intValue3 - i24), (float) (intValue4 - i25)))});
        ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c10));
        return ofPropertyValuesHolder;
    }
}
