package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.f;
import com.google.android.material.animation.i;
import com.google.android.material.animation.j;
import com.google.android.material.animation.k;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import v2.a;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: k  reason: collision with root package name */
    private final Rect f25452k = new Rect();

    /* renamed from: l  reason: collision with root package name */
    private final RectF f25453l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    private final RectF f25454m = new RectF();

    /* renamed from: n  reason: collision with root package name */
    private final int[] f25455n = new int[2];

    /* renamed from: o  reason: collision with root package name */
    private float f25456o;

    /* renamed from: p  reason: collision with root package name */
    private float f25457p;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f25458a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f25459b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f25460c;

        a(boolean z10, View view, View view2) {
            this.f25458a = z10;
            this.f25459b = view;
            this.f25460c = view2;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f25458a) {
                this.f25459b.setVisibility(4);
                this.f25460c.setAlpha(1.0f);
                this.f25460c.setVisibility(0);
            }
        }

        public void onAnimationStart(Animator animator) {
            if (this.f25458a) {
                this.f25459b.setVisibility(0);
                this.f25460c.setAlpha(0.0f);
                this.f25460c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25462a;

        b(View view) {
            this.f25462a = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25462a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.b f25464a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Drawable f25465b;

        c(com.google.android.material.circularreveal.b bVar, Drawable drawable) {
            this.f25464a = bVar;
            this.f25465b = drawable;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25464a.setCircularRevealOverlayDrawable((Drawable) null);
        }

        public void onAnimationStart(Animator animator) {
            this.f25464a.setCircularRevealOverlayDrawable(this.f25465b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.b f25467a;

        d(com.google.android.material.circularreveal.b bVar) {
            this.f25467a = bVar;
        }

        public void onAnimationEnd(Animator animator) {
            b.e revealInfo = this.f25467a.getRevealInfo();
            revealInfo.f23281c = Float.MAX_VALUE;
            this.f25467a.setRevealInfo(revealInfo);
        }
    }

    protected static class e {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public i f25469a;

        /* renamed from: b  reason: collision with root package name */
        public k f25470b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Nullable
    private ViewGroup Q(@NonNull View view) {
        View findViewById = view.findViewById(a.h.mtrl_child_content_container);
        return findViewById != null ? l0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? l0(((ViewGroup) view).getChildAt(0)) : l0(view);
    }

    private void R(@NonNull View view, @NonNull e eVar, @NonNull j jVar, @NonNull j jVar2, float f10, float f11, float f12, float f13, @NonNull RectF rectF) {
        float Y = Y(eVar, jVar, f10, f12);
        float Y2 = Y(eVar, jVar2, f11, f13);
        Rect rect = this.f25452k;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f25453l;
        rectF2.set(rect);
        RectF rectF3 = this.f25454m;
        Z(view, rectF3);
        rectF3.offset(Y, Y2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void S(@NonNull View view, @NonNull RectF rectF) {
        Z(view, rectF);
        rectF.offset(this.f25456o, this.f25457p);
    }

    @NonNull
    private Pair<j, j> T(float f10, float f11, boolean z10, @NonNull e eVar) {
        String str;
        i iVar;
        j jVar;
        int i10;
        if (f10 == 0.0f || f11 == 0.0f) {
            jVar = eVar.f25469a.h("translationXLinear");
            iVar = eVar.f25469a;
            str = "translationYLinear";
        } else if ((!z10 || f11 >= 0.0f) && (z10 || i10 <= 0)) {
            jVar = eVar.f25469a.h("translationXCurveDownwards");
            iVar = eVar.f25469a;
            str = "translationYCurveDownwards";
        } else {
            jVar = eVar.f25469a.h("translationXCurveUpwards");
            iVar = eVar.f25469a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(jVar, iVar.h(str));
    }

    private float U(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        RectF rectF = this.f25453l;
        RectF rectF2 = this.f25454m;
        S(view, rectF);
        Z(view2, rectF2);
        rectF2.offset(-W(view, view2, kVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float V(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        RectF rectF = this.f25453l;
        RectF rectF2 = this.f25454m;
        S(view, rectF);
        Z(view2, rectF2);
        rectF2.offset(0.0f, -X(view, view2, kVar));
        return rectF.centerY() - rectF2.top;
    }

    private float W(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float f10;
        float f11;
        float f12;
        RectF rectF = this.f25453l;
        RectF rectF2 = this.f25454m;
        S(view, rectF);
        Z(view2, rectF2);
        int i10 = kVar.f22532a & 7;
        if (i10 == 1) {
            f12 = rectF2.centerX();
            f11 = rectF.centerX();
        } else if (i10 == 3) {
            f12 = rectF2.left;
            f11 = rectF.left;
        } else if (i10 != 5) {
            f10 = 0.0f;
            return f10 + kVar.f22533b;
        } else {
            f12 = rectF2.right;
            f11 = rectF.right;
        }
        f10 = f12 - f11;
        return f10 + kVar.f22533b;
    }

    private float X(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float f10;
        float f11;
        float f12;
        RectF rectF = this.f25453l;
        RectF rectF2 = this.f25454m;
        S(view, rectF);
        Z(view2, rectF2);
        int i10 = kVar.f22532a & 112;
        if (i10 == 16) {
            f12 = rectF2.centerY();
            f11 = rectF.centerY();
        } else if (i10 == 48) {
            f12 = rectF2.top;
            f11 = rectF.top;
        } else if (i10 != 80) {
            f10 = 0.0f;
            return f10 + kVar.f22534c;
        } else {
            f12 = rectF2.bottom;
            f11 = rectF.bottom;
        }
        f10 = f12 - f11;
        return f10 + kVar.f22534c;
    }

    private float Y(@NonNull e eVar, @NonNull j jVar, float f10, float f11) {
        long c10 = jVar.c();
        long d10 = jVar.d();
        j h10 = eVar.f25469a.h("expansion");
        return com.google.android.material.animation.b.a(f10, f11, jVar.e().getInterpolation(((float) (((h10.c() + h10.d()) + 17) - c10)) / ((float) d10)));
    }

    private void Z(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        int[] iArr = this.f25455n;
        view.getLocationInWindow(iArr);
        rectF.offsetTo((float) iArr[0], (float) iArr[1]);
        rectF.offset((float) ((int) (-view.getTranslationX())), (float) ((int) (-view.getTranslationY())));
    }

    private void a0(View view, View view2, boolean z10, boolean z11, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup Q;
        ObjectAnimator objectAnimator;
        if (view2 instanceof ViewGroup) {
            if ((!(view2 instanceof com.google.android.material.circularreveal.b) || CircularRevealHelper.f23260o != 0) && (Q = Q(view2)) != null) {
                if (z10) {
                    if (!z11) {
                        com.google.android.material.animation.e.f22517a.set(Q, Float.valueOf(0.0f));
                    }
                    objectAnimator = ObjectAnimator.ofFloat(Q, com.google.android.material.animation.e.f22517a, new float[]{1.0f});
                } else {
                    objectAnimator = ObjectAnimator.ofFloat(Q, com.google.android.material.animation.e.f22517a, new float[]{0.0f});
                }
                eVar.f25469a.h("contentFade").a(objectAnimator);
                list.add(objectAnimator);
            }
        }
    }

    private void b0(@NonNull View view, View view2, boolean z10, boolean z11, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if (view2 instanceof com.google.android.material.circularreveal.b) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            int j02 = j0(view);
            int i10 = 16777215 & j02;
            if (z10) {
                if (!z11) {
                    bVar.setCircularRevealScrimColor(j02);
                }
                objectAnimator = ObjectAnimator.ofInt(bVar, b.d.f23277a, new int[]{i10});
            } else {
                objectAnimator = ObjectAnimator.ofInt(bVar, b.d.f23277a, new int[]{j02});
            }
            objectAnimator.setEvaluator(com.google.android.material.animation.d.b());
            eVar.f25469a.h("color").a(objectAnimator);
            list.add(objectAnimator);
        }
    }

    private void c0(@NonNull View view, @NonNull View view2, boolean z10, @NonNull e eVar, @NonNull List<Animator> list) {
        float W = W(view, view2, eVar.f25470b);
        float X = X(view, view2, eVar.f25470b);
        Pair<j, j> T = T(W, X, z10, eVar);
        j jVar = (j) T.first;
        j jVar2 = (j) T.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z10) {
            W = this.f25456o;
        }
        fArr[0] = W;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z10) {
            X = this.f25457p;
        }
        fArr2[0] = X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        jVar.a(ofFloat);
        jVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    private void d0(View view, @NonNull View view2, boolean z10, boolean z11, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        float R = ViewCompat.R(view2) - ViewCompat.R(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-R);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, new float[]{0.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, new float[]{-R});
        }
        eVar.f25469a.h("elevation").a(objectAnimator);
        list.add(objectAnimator);
    }

    private void e0(@NonNull View view, View view2, boolean z10, boolean z11, @NonNull e eVar, float f10, float f11, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        Animator animator;
        View view3 = view;
        View view4 = view2;
        e eVar2 = eVar;
        if (view4 instanceof com.google.android.material.circularreveal.b) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view4;
            float U = U(view3, view4, eVar2.f25470b);
            float V = V(view3, view4, eVar2.f25470b);
            ((FloatingActionButton) view3).k(this.f25452k);
            float width = ((float) this.f25452k.width()) / 2.0f;
            j h10 = eVar2.f25469a.h("expansion");
            if (z10) {
                if (!z11) {
                    bVar.setRevealInfo(new b.e(U, V, width));
                }
                if (z11) {
                    width = bVar.getRevealInfo().f23281c;
                }
                animator = com.google.android.material.circularreveal.a.a(bVar, U, V, b3.a.b(U, V, 0.0f, 0.0f, f10, f11));
                animator.addListener(new d(bVar));
                h0(view2, h10.c(), (int) U, (int) V, width, list);
            } else {
                float f12 = bVar.getRevealInfo().f23281c;
                Animator a10 = com.google.android.material.circularreveal.a.a(bVar, U, V, width);
                int i10 = (int) U;
                int i11 = (int) V;
                View view5 = view2;
                h0(view5, h10.c(), i10, i11, f12, list);
                long c10 = h10.c();
                long d10 = h10.d();
                long i12 = eVar2.f25469a.i();
                g0(view5, c10, d10, i12, i10, i11, width, list);
                animator = a10;
            }
            h10.a(animator);
            list.add(animator);
            list2.add(com.google.android.material.circularreveal.a.c(bVar));
        }
    }

    private void f0(View view, View view2, boolean z10, boolean z11, @NonNull e eVar, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        if ((view2 instanceof com.google.android.material.circularreveal.b) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    objectAnimator = ObjectAnimator.ofInt(drawable, f.f22518b, new int[]{0});
                } else {
                    objectAnimator = ObjectAnimator.ofInt(drawable, f.f22518b, new int[]{255});
                }
                objectAnimator.addUpdateListener(new b(view2));
                eVar.f25469a.h("iconFade").a(objectAnimator);
                list.add(objectAnimator);
                list2.add(new c(bVar, drawable));
            }
        }
    }

    private void g0(View view, long j10, long j11, long j12, int i10, int i11, float f10, @NonNull List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(j13);
            createCircularReveal.setDuration(j12 - j13);
            list.add(createCircularReveal);
        }
    }

    private void h0(View view, long j10, int i10, int i11, float f10, @NonNull List<Animator> list) {
        if (j10 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(0);
            createCircularReveal.setDuration(j10);
            list.add(createCircularReveal);
        }
    }

    private void i0(@NonNull View view, @NonNull View view2, boolean z10, boolean z11, @NonNull e eVar, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2, @NonNull RectF rectF) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        View view3 = view;
        View view4 = view2;
        boolean z12 = z10;
        e eVar2 = eVar;
        List<Animator> list3 = list;
        float W = W(view3, view4, eVar2.f25470b);
        float X = X(view3, view4, eVar2.f25470b);
        Pair<j, j> T = T(W, X, z12, eVar2);
        j jVar = (j) T.first;
        j jVar2 = (j) T.second;
        if (z12) {
            if (!z11) {
                view4.setTranslationX(-W);
                view4.setTranslationY(-X);
            }
            objectAnimator2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{0.0f});
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{0.0f});
            R(view2, eVar, jVar, jVar2, -W, -X, 0.0f, 0.0f, rectF);
        } else {
            objectAnimator2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{-W});
            objectAnimator = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{-X});
        }
        jVar.a(objectAnimator2);
        jVar2.a(objectAnimator);
        list3.add(objectAnimator2);
        list3.add(objectAnimator);
    }

    private int j0(@NonNull View view) {
        ColorStateList N = ViewCompat.N(view);
        if (N != null) {
            return N.getColorForState(view.getDrawableState(), N.getDefaultColor());
        }
        return 0;
    }

    @Nullable
    private ViewGroup l0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AnimatorSet P(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        boolean z12 = z10;
        e k02 = k0(view2.getContext(), z12);
        if (z12) {
            this.f25456o = view.getTranslationX();
            this.f25457p = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        d0(view, view2, z10, z11, k02, arrayList, arrayList2);
        RectF rectF = this.f25453l;
        View view3 = view;
        View view4 = view2;
        boolean z13 = z10;
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        i0(view3, view4, z13, z11, k02, arrayList3, arrayList4, rectF);
        float width = rectF.width();
        float height = rectF.height();
        c0(view3, view4, z13, k02, arrayList);
        boolean z14 = z11;
        e eVar = k02;
        f0(view3, view4, z13, z14, eVar, arrayList3, arrayList4);
        e0(view3, view4, z13, z14, eVar, width, height, arrayList, arrayList2);
        ArrayList arrayList5 = arrayList;
        ArrayList arrayList6 = arrayList2;
        b0(view3, view4, z13, z14, eVar, arrayList5, arrayList6);
        a0(view3, view4, z13, z14, eVar, arrayList5, arrayList6);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.animation.c.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z12, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i10));
        }
        return animatorSet;
    }

    @CallSuper
    public boolean i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
        }
    }

    @CallSuper
    public void k(@NonNull CoordinatorLayout.e eVar) {
        if (eVar.f8056h == 0) {
            eVar.f8056h = 80;
        }
    }

    /* access modifiers changed from: protected */
    public abstract e k0(Context context, boolean z10);
}
