package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

@RequiresApi(21)
public final class SlideDistanceProvider implements u {

    /* renamed from: c  reason: collision with root package name */
    private static final int f25688c = -1;

    /* renamed from: a  reason: collision with root package name */
    private int f25689a;
    @Px

    /* renamed from: b  reason: collision with root package name */
    private int f25690b = -1;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25691a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25692b;

        a(View view, float f10) {
            this.f25691a = view;
            this.f25692b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25691a.setTranslationX(this.f25692b);
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25693a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25694b;

        b(View view, float f10) {
            this.f25693a = view;
            this.f25694b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25693a.setTranslationY(this.f25694b);
        }
    }

    public SlideDistanceProvider(int i10) {
        this.f25689a = i10;
    }

    private static Animator c(View view, View view2, int i10, @Px int i11) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return e(view2, ((float) i11) + translationX, translationX, translationX);
        }
        if (i10 == 5) {
            return e(view2, translationX - ((float) i11), translationX, translationX);
        }
        if (i10 == 48) {
            return f(view2, translationY - ((float) i11), translationY, translationY);
        }
        if (i10 == 80) {
            return f(view2, ((float) i11) + translationY, translationY, translationY);
        }
        if (i10 == 8388611) {
            return e(view2, j(view) ? ((float) i11) + translationX : translationX - ((float) i11), translationX, translationX);
        } else if (i10 == 8388613) {
            return e(view2, j(view) ? translationX - ((float) i11) : ((float) i11) + translationX, translationX, translationX);
        } else {
            throw new IllegalArgumentException("Invalid slide direction: " + i10);
        }
    }

    private static Animator d(View view, View view2, int i10, @Px int i11) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return e(view2, translationX, translationX - ((float) i11), translationX);
        }
        if (i10 == 5) {
            return e(view2, translationX, ((float) i11) + translationX, translationX);
        }
        if (i10 == 48) {
            return f(view2, translationY, ((float) i11) + translationY, translationY);
        }
        if (i10 == 80) {
            return f(view2, translationY, translationY - ((float) i11), translationY);
        }
        if (i10 == 8388611) {
            return e(view2, translationX, j(view) ? translationX - ((float) i11) : ((float) i11) + translationX, translationX);
        } else if (i10 == 8388613) {
            return e(view2, translationX, j(view) ? ((float) i11) + translationX : translationX - ((float) i11), translationX);
        } else {
            throw new IllegalArgumentException("Invalid slide direction: " + i10);
        }
    }

    private static Animator e(View view, float f10, float f11, float f12) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{f10, f11})});
        ofPropertyValuesHolder.addListener(new a(view, f12));
        return ofPropertyValuesHolder;
    }

    private static Animator f(View view, float f10, float f11, float f12) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{f10, f11})});
        ofPropertyValuesHolder.addListener(new b(view, f12));
        return ofPropertyValuesHolder;
    }

    private int h(Context context) {
        int i10 = this.f25690b;
        return i10 != -1 ? i10 : context.getResources().getDimensionPixelSize(a.f.mtrl_transition_shared_axis_slide_distance);
    }

    private static boolean j(View view) {
        return ViewCompat.Z(view) == 1;
    }

    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @NonNull View view) {
        return d(viewGroup, view, this.f25689a, h(view.getContext()));
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        return c(viewGroup, view, this.f25689a, h(view.getContext()));
    }

    @Px
    public int g() {
        return this.f25690b;
    }

    public int i() {
        return this.f25689a;
    }

    public void k(@Px int i10) {
        if (i10 >= 0) {
            this.f25690b = i10;
            return;
        }
        throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
    }

    public void l(int i10) {
        this.f25689a = i10;
    }
}
