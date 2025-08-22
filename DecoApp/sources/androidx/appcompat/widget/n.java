package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import d.a;

class n extends l {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f1551d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1552e;

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f1553f = null;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f1554g = null;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1555h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1556i = false;

    n(SeekBar seekBar) {
        super(seekBar);
        this.f1551d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1552e;
        if (drawable == null) {
            return;
        }
        if (this.f1555h || this.f1556i) {
            Drawable r10 = d.r(drawable.mutate());
            this.f1552e = r10;
            if (this.f1555h) {
                d.o(r10, this.f1553f);
            }
            if (this.f1556i) {
                d.p(this.f1552e, this.f1554g);
            }
            if (this.f1552e.isStateful()) {
                this.f1552e.setState(this.f1551d.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1551d.getContext();
        int[] iArr = a.m.AppCompatSeekBar;
        e1 G = e1.G(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1551d;
        ViewCompat.z1(seekBar, seekBar.getContext(), iArr, attributeSet, G.B(), i10, 0);
        Drawable i11 = G.i(a.m.AppCompatSeekBar_android_thumb);
        if (i11 != null) {
            this.f1551d.setThumb(i11);
        }
        m(G.h(a.m.AppCompatSeekBar_tickMark));
        int i12 = a.m.AppCompatSeekBar_tickMarkTintMode;
        if (G.C(i12)) {
            this.f1554g = g0.e(G.o(i12, -1), this.f1554g);
            this.f1556i = true;
        }
        int i13 = a.m.AppCompatSeekBar_tickMarkTint;
        if (G.C(i13)) {
            this.f1553f = G.d(i13);
            this.f1555h = true;
        }
        G.I();
        f();
    }

    /* access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        if (this.f1552e != null) {
            int max = this.f1551d.getMax();
            int i10 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1552e.getIntrinsicWidth();
                int intrinsicHeight = this.f1552e.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i10 = intrinsicHeight / 2;
                }
                this.f1552e.setBounds(-i11, -i10, i11, i10);
                float width = ((float) ((this.f1551d.getWidth() - this.f1551d.getPaddingLeft()) - this.f1551d.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) this.f1551d.getPaddingLeft(), (float) (this.f1551d.getHeight() / 2));
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1552e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1552e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1551d.getDrawableState())) {
            this.f1551d.invalidateDrawable(drawable);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable i() {
        return this.f1552e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList j() {
        return this.f1553f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PorterDuff.Mode k() {
        return this.f1554g;
    }

    /* access modifiers changed from: package-private */
    public void l() {
        Drawable drawable = this.f1552e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* access modifiers changed from: package-private */
    public void m(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1552e;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f1552e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1551d);
            d.m(drawable, ViewCompat.Z(this.f1551d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1551d.getDrawableState());
            }
            f();
        }
        this.f1551d.invalidate();
    }

    /* access modifiers changed from: package-private */
    public void n(@Nullable ColorStateList colorStateList) {
        this.f1553f = colorStateList;
        this.f1555h = true;
        f();
    }

    /* access modifiers changed from: package-private */
    public void o(@Nullable PorterDuff.Mode mode) {
        this.f1554g = mode;
        this.f1556i = true;
        f();
    }
}
