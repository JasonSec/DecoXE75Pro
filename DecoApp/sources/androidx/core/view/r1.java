package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

public final class r1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final View f9966a;

    /* renamed from: b  reason: collision with root package name */
    private ViewTreeObserver f9967b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f9968c;

    private r1(View view, Runnable runnable) {
        this.f9966a = view;
        this.f9967b = view.getViewTreeObserver();
        this.f9968c = runnable;
    }

    @NonNull
    public static r1 a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            r1 r1Var = new r1(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(r1Var);
            view.addOnAttachStateChangeListener(r1Var);
            return r1Var;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    public void b() {
        (this.f9967b.isAlive() ? this.f9967b : this.f9966a.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f9966a.removeOnAttachStateChangeListener(this);
    }

    public boolean onPreDraw() {
        b();
        this.f9968c.run();
        return true;
    }

    public void onViewAttachedToWindow(@NonNull View view) {
        this.f9967b = view.getViewTreeObserver();
    }

    public void onViewDetachedFromWindow(@NonNull View view) {
        b();
    }
}
