package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.d0;

class r0 {

    private static class a extends AnimatorListenerAdapter implements Transition.g {

        /* renamed from: a  reason: collision with root package name */
        private final View f14737a;

        /* renamed from: b  reason: collision with root package name */
        private final View f14738b;

        /* renamed from: c  reason: collision with root package name */
        private final int f14739c;

        /* renamed from: d  reason: collision with root package name */
        private final int f14740d;

        /* renamed from: e  reason: collision with root package name */
        private int[] f14741e;

        /* renamed from: f  reason: collision with root package name */
        private float f14742f;

        /* renamed from: g  reason: collision with root package name */
        private float f14743g;

        /* renamed from: h  reason: collision with root package name */
        private final float f14744h;

        /* renamed from: i  reason: collision with root package name */
        private final float f14745i;

        a(View view, View view2, int i10, int i11, float f10, float f11) {
            this.f14738b = view;
            this.f14737a = view2;
            this.f14739c = i10 - Math.round(view.getTranslationX());
            this.f14740d = i11 - Math.round(view.getTranslationY());
            this.f14744h = f10;
            this.f14745i = f11;
            int i12 = d0.g.transition_position;
            int[] iArr = (int[]) view2.getTag(i12);
            this.f14741e = iArr;
            if (iArr != null) {
                view2.setTag(i12, (Object) null);
            }
        }

        public void a(@NonNull Transition transition) {
        }

        public void b(@NonNull Transition transition) {
        }

        public void c(@NonNull Transition transition) {
        }

        public void d(@NonNull Transition transition) {
            this.f14738b.setTranslationX(this.f14744h);
            this.f14738b.setTranslationY(this.f14745i);
            transition.l0(this);
        }

        public void e(@NonNull Transition transition) {
        }

        public void onAnimationCancel(Animator animator) {
            if (this.f14741e == null) {
                this.f14741e = new int[2];
            }
            this.f14741e[0] = Math.round(((float) this.f14739c) + this.f14738b.getTranslationX());
            this.f14741e[1] = Math.round(((float) this.f14740d) + this.f14738b.getTranslationY());
            this.f14737a.setTag(d0.g.transition_position, this.f14741e);
        }

        public void onAnimationPause(Animator animator) {
            this.f14742f = this.f14738b.getTranslationX();
            this.f14743g = this.f14738b.getTranslationY();
            this.f14738b.setTranslationX(this.f14744h);
            this.f14738b.setTranslationY(this.f14745i);
        }

        public void onAnimationResume(Animator animator) {
            this.f14738b.setTranslationX(this.f14742f);
            this.f14738b.setTranslationY(this.f14743g);
        }
    }

    private r0() {
    }

    @Nullable
    static Animator a(@NonNull View view, @NonNull p0 p0Var, int i10, int i11, float f10, float f11, float f12, float f13, @Nullable TimeInterpolator timeInterpolator, @NonNull Transition transition) {
        float f14;
        float f15;
        View view2 = view;
        p0 p0Var2 = p0Var;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) p0Var2.f14719b.getTag(d0.g.transition_position);
        if (iArr != null) {
            f14 = ((float) (iArr[0] - i10)) + translationX;
            f15 = ((float) (iArr[1] - i11)) + translationY;
        } else {
            f14 = f10;
            f15 = f11;
        }
        int round = i10 + Math.round(f14 - translationX);
        int round2 = i11 + Math.round(f15 - translationY);
        view.setTranslationX(f14);
        view.setTranslationY(f15);
        if (f14 == f12 && f15 == f13) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{f14, f12}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{f15, f13})});
        a aVar = new a(view, p0Var2.f14719b, round, round2, translationX, translationY);
        transition.a(aVar);
        ofPropertyValuesHolder.addListener(aVar);
        a.a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }
}
