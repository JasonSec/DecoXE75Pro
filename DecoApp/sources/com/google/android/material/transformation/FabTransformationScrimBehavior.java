package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.animation.c;
import com.google.android.material.animation.j;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: m  reason: collision with root package name */
    public static final long f25471m = 75;

    /* renamed from: n  reason: collision with root package name */
    public static final long f25472n = 150;

    /* renamed from: o  reason: collision with root package name */
    public static final long f25473o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final long f25474p = 150;

    /* renamed from: k  reason: collision with root package name */
    private final j f25475k = new j(75, 150);

    /* renamed from: l  reason: collision with root package name */
    private final j f25476l = new j(0, 150);

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f25477a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f25478b;

        a(boolean z10, View view) {
            this.f25477a = z10;
            this.f25478b = view;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f25477a) {
                this.f25478b.setVisibility(4);
            }
        }

        public void onAnimationStart(Animator animator) {
            if (this.f25477a) {
                this.f25478b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void Q(@NonNull View view, boolean z10, boolean z11, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimator;
        j jVar = z10 ? this.f25475k : this.f25476l;
        if (z10) {
            if (!z11) {
                view.setAlpha(0.0f);
            }
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{1.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{0.0f});
        }
        jVar.a(objectAnimator);
        list.add(objectAnimator);
    }

    public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
        return super.H(coordinatorLayout, view, motionEvent);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AnimatorSet P(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        Q(view2, z10, z11, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        c.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z10, view2));
        return animatorSet;
    }

    public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }
}
