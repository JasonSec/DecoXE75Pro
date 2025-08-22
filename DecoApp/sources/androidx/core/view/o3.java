package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;

public final /* synthetic */ class o3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s3 f9940a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f9941b;

    public /* synthetic */ o3(s3 s3Var, View view) {
        this.f9940a = s3Var;
        this.f9941b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f9940a.a(this.f9941b);
    }
}
