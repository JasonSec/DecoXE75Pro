package com.github.mikephil.charting.animation;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import androidx.annotation.RequiresApi;
import com.github.mikephil.charting.animation.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f20353a;

    /* renamed from: b  reason: collision with root package name */
    protected float f20354b = 1.0f;

    /* renamed from: c  reason: collision with root package name */
    protected float f20355c = 1.0f;

    public a() {
    }

    @RequiresApi(11)
    public a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f20353a = animatorUpdateListener;
    }

    @RequiresApi(11)
    private ObjectAnimator l(int i10, b.c0 c0Var) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "phaseX", new float[]{0.0f, 1.0f});
        ofFloat.setInterpolator(c0Var);
        ofFloat.setDuration((long) i10);
        return ofFloat;
    }

    @RequiresApi(11)
    private ObjectAnimator m(int i10, b.c0 c0Var) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "phaseY", new float[]{0.0f, 1.0f});
        ofFloat.setInterpolator(c0Var);
        ofFloat.setDuration((long) i10);
        return ofFloat;
    }

    @RequiresApi(11)
    public void a(int i10) {
        b(i10, b.f20357b);
    }

    @RequiresApi(11)
    public void b(int i10, b.c0 c0Var) {
        ObjectAnimator l10 = l(i10, c0Var);
        l10.addUpdateListener(this.f20353a);
        l10.start();
    }

    @RequiresApi(11)
    public void c(int i10, int i11) {
        b.c0 c0Var = b.f20357b;
        e(i10, i11, c0Var, c0Var);
    }

    @RequiresApi(11)
    public void d(int i10, int i11, b.c0 c0Var) {
        ObjectAnimator l10 = l(i10, c0Var);
        ObjectAnimator m10 = m(i11, c0Var);
        if (i10 > i11) {
            l10.addUpdateListener(this.f20353a);
        } else {
            m10.addUpdateListener(this.f20353a);
        }
        l10.start();
        m10.start();
    }

    @RequiresApi(11)
    public void e(int i10, int i11, b.c0 c0Var, b.c0 c0Var2) {
        ObjectAnimator l10 = l(i10, c0Var);
        ObjectAnimator m10 = m(i11, c0Var2);
        if (i10 > i11) {
            l10.addUpdateListener(this.f20353a);
        } else {
            m10.addUpdateListener(this.f20353a);
        }
        l10.start();
        m10.start();
    }

    @RequiresApi(11)
    public void f(int i10) {
        g(i10, b.f20357b);
    }

    @RequiresApi(11)
    public void g(int i10, b.c0 c0Var) {
        ObjectAnimator m10 = m(i10, c0Var);
        m10.addUpdateListener(this.f20353a);
        m10.start();
    }

    public float h() {
        return this.f20355c;
    }

    public float i() {
        return this.f20354b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        if (r3 < 0.0f) goto L_0x0006;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(float r3) {
        /*
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0008
        L_0x0006:
            r3 = r0
            goto L_0x000e
        L_0x0008:
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000e
            goto L_0x0006
        L_0x000e:
            r2.f20355c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.animation.a.j(float):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        if (r3 < 0.0f) goto L_0x0006;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k(float r3) {
        /*
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0008
        L_0x0006:
            r3 = r0
            goto L_0x000e
        L_0x0008:
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000e
            goto L_0x0006
        L_0x000e:
            r2.f20354b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.animation.a.k(float):void");
    }
}
