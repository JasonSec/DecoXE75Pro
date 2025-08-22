package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.util.r;
import com.google.android.material.shadow.b;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.util.ArrayList;
import v2.a;

@RequiresApi(21)
class e extends d {
    @Nullable

    /* renamed from: c0  reason: collision with root package name */
    private StateListAnimator f23949c0;

    static class a extends MaterialShapeDrawable {
        a(n nVar) {
            super(nVar);
        }

        public boolean isStateful() {
            return true;
        }
    }

    e(FloatingActionButton floatingActionButton, b bVar) {
        super(floatingActionButton, bVar);
    }

    @NonNull
    private StateListAnimator m0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(d.W, n0(f10, f12));
        stateListAnimator.addState(d.X, n0(f10, f11));
        stateListAnimator.addState(d.Y, n0(f10, f11));
        stateListAnimator.addState(d.Z, n0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f23917w, "elevation", new float[]{f10}).setDuration(0));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.f23917w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{floatingActionButton.getTranslationZ()}).setDuration(100));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f23917w, View.TRANSLATION_Z, new float[]{0.0f}).setDuration(100));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(d.D);
        stateListAnimator.addState(d.f23893a0, animatorSet);
        stateListAnimator.addState(d.f23894b0, n0(0.0f, 0.0f));
        return stateListAnimator;
    }

    @NonNull
    private Animator n0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f23917w, "elevation", new float[]{f10}).setDuration(0)).with(ObjectAnimator.ofFloat(this.f23917w, View.TRANSLATION_Z, new float[]{f11}).setDuration(100));
        animatorSet.setInterpolator(d.D);
        return animatorSet;
    }

    /* access modifiers changed from: package-private */
    public void A() {
    }

    /* access modifiers changed from: package-private */
    public void C() {
        i0();
    }

    /* access modifiers changed from: package-private */
    public void E(int[] iArr) {
    }

    /* access modifiers changed from: package-private */
    public void F(float f10, float f11, float f12) {
        if (this.f23917w.getStateListAnimator() == this.f23949c0) {
            StateListAnimator m02 = m0(f10, f11, f12);
            this.f23949c0 = m02;
            this.f23917w.setStateListAnimator(m02);
        }
        if (c0()) {
            i0();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean N() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void Y(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.f23897c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(com.google.android.material.ripple.b.e(colorStateList));
        } else {
            super.Y(colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c0() {
        return this.f23918x.c() || !e0();
    }

    /* access modifiers changed from: package-private */
    public void g0() {
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public MaterialShapeDrawable l() {
        return new a((n) r.l(this.f23895a));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c l0(int i10, ColorStateList colorStateList) {
        Context context = this.f23917w.getContext();
        c cVar = new c((n) r.l(this.f23895a));
        cVar.f(ContextCompat.getColor(context, a.e.design_fab_stroke_top_outer_color), ContextCompat.getColor(context, a.e.design_fab_stroke_top_inner_color), ContextCompat.getColor(context, a.e.design_fab_stroke_end_inner_color), ContextCompat.getColor(context, a.e.design_fab_stroke_end_outer_color));
        cVar.e((float) i10);
        cVar.d(colorStateList);
        return cVar;
    }

    public float n() {
        return this.f23917w.getElevation();
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull Rect rect) {
        if (this.f23918x.c()) {
            super.s(rect);
            return;
        }
        int sizeDimension = !e0() ? (this.f23905k - this.f23917w.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* access modifiers changed from: package-private */
    public void x(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable drawable;
        MaterialShapeDrawable l10 = l();
        this.f23896b = l10;
        l10.setTintList(colorStateList);
        if (mode != null) {
            this.f23896b.setTintMode(mode);
        }
        this.f23896b.Z(this.f23917w.getContext());
        if (i10 > 0) {
            this.f23898d = l0(i10, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) r.l(this.f23898d), (Drawable) r.l(this.f23896b)});
        } else {
            this.f23898d = null;
            drawable = this.f23896b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(colorStateList2), drawable, (Drawable) null);
        this.f23897c = rippleDrawable;
        this.f23899e = rippleDrawable;
    }
}
