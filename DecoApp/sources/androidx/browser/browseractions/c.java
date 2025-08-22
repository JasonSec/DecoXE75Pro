package androidx.browser.browseractions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;

@Deprecated
class c extends Dialog {

    /* renamed from: b  reason: collision with root package name */
    private static final long f2534b = 250;

    /* renamed from: c  reason: collision with root package name */
    private static final long f2535c = 150;

    /* renamed from: a  reason: collision with root package name */
    private final View f2536a;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f2537a;

        a(boolean z10) {
            this.f2537a = z10;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f2537a) {
                c.super.dismiss();
            }
        }
    }

    c(Context context, View view) {
        super(context);
        this.f2536a = view;
    }

    private void b(boolean z10) {
        float f10 = 0.0f;
        float f11 = z10 ? 0.0f : 1.0f;
        if (z10) {
            f10 = 1.0f;
        }
        long j10 = z10 ? 250 : 150;
        this.f2536a.setScaleX(f11);
        this.f2536a.setScaleY(f11);
        this.f2536a.animate().scaleX(f10).scaleY(f10).setDuration(j10).setInterpolator(new androidx.interpolator.view.animation.c()).setListener(new a(z10)).start();
    }

    public void dismiss() {
        b(false);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        dismiss();
        return true;
    }

    public void show() {
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        b(true);
        super.show();
    }
}
