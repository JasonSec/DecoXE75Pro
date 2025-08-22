package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.n;
import com.google.android.material.internal.b0;
import com.google.android.material.progressindicator.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import v2.a;

public abstract class BaseProgressIndicator<S extends b> extends ProgressBar {

    /* renamed from: o  reason: collision with root package name */
    public static final int f24312o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f24313p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f24314q = 2;

    /* renamed from: r  reason: collision with root package name */
    public static final int f24315r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f24316s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f24317t = 2;

    /* renamed from: u  reason: collision with root package name */
    static final int f24318u = a.n.Widget_MaterialComponents_ProgressIndicator;

    /* renamed from: v  reason: collision with root package name */
    static final float f24319v = 0.2f;

    /* renamed from: w  reason: collision with root package name */
    static final int f24320w = 255;

    /* renamed from: x  reason: collision with root package name */
    static final int f24321x = 1000;

    /* renamed from: a  reason: collision with root package name */
    S f24322a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f24323b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f24324c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f24325d;

    /* renamed from: e  reason: collision with root package name */
    private final int f24326e;

    /* renamed from: f  reason: collision with root package name */
    private final int f24327f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public long f24328g = -1;

    /* renamed from: h  reason: collision with root package name */
    a f24329h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f24330i = false;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f24331j = 4;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f24332k = new a();

    /* renamed from: l  reason: collision with root package name */
    private final Runnable f24333l = new b();

    /* renamed from: m  reason: collision with root package name */
    private final b.a f24334m = new c();

    /* renamed from: n  reason: collision with root package name */
    private final b.a f24335n = new d();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface HideAnimationBehavior {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShowAnimationBehavior {
    }

    class a implements Runnable {
        a() {
        }

        public void run() {
            BaseProgressIndicator.this.l();
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            BaseProgressIndicator.this.k();
            long unused = BaseProgressIndicator.this.f24328g = -1;
        }
    }

    class c extends b.a {
        c() {
        }

        public void b(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setProgressCompat(baseProgressIndicator.f24323b, BaseProgressIndicator.this.f24324c);
        }
    }

    class d extends b.a {
        d() {
        }

        public void b(Drawable drawable) {
            super.b(drawable);
            if (!BaseProgressIndicator.this.f24330i) {
                BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
                baseProgressIndicator.setVisibility(baseProgressIndicator.f24331j);
            }
        }
    }

    protected BaseProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(d3.a.c(context, attributeSet, i10, f24318u), attributeSet, i10);
        Context context2 = getContext();
        this.f24322a = i(context2, attributeSet);
        TypedArray k10 = b0.k(context2, attributeSet, a.o.BaseProgressIndicator, i10, i11, new int[0]);
        this.f24326e = k10.getInt(a.o.BaseProgressIndicator_showDelay, -1);
        this.f24327f = Math.min(k10.getInt(a.o.BaseProgressIndicator_minHideDelay, -1), 1000);
        k10.recycle();
        this.f24329h = new a();
        this.f24325d = true;
    }

    @Nullable
    private g<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().B();
        } else if (getProgressDrawable() == null) {
            return null;
        } else {
            return getProgressDrawable().D();
        }
    }

    /* access modifiers changed from: private */
    public void k() {
        ((f) getCurrentDrawable()).w(false, false, true);
        if (n()) {
            setVisibility(4);
        }
    }

    /* access modifiers changed from: private */
    public void l() {
        if (this.f24327f > 0) {
            this.f24328g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean n() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    private void o() {
        if (!(getProgressDrawable() == null || getIndeterminateDrawable() == null)) {
            getIndeterminateDrawable().A().d(this.f24334m);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().b(this.f24335n);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().b(this.f24335n);
        }
    }

    private void q() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().d(this.f24335n);
            getIndeterminateDrawable().A().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().d(this.f24335n);
        }
    }

    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f24322a.f24356f;
    }

    @Nullable
    public i<S> getIndeterminateDrawable() {
        return (i) super.getIndeterminateDrawable();
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f24322a.f24353c;
    }

    @Nullable
    public e<S> getProgressDrawable() {
        return (e) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f24322a.f24355e;
    }

    @ColorInt
    public int getTrackColor() {
        return this.f24322a.f24354d;
    }

    @Px
    public int getTrackCornerRadius() {
        return this.f24322a.f24352b;
    }

    @Px
    public int getTrackThickness() {
        return this.f24322a.f24351a;
    }

    /* access modifiers changed from: protected */
    public void h(boolean z10) {
        if (this.f24325d) {
            ((f) getCurrentDrawable()).w(r(), false, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract S i(@NonNull Context context, @NonNull AttributeSet attributeSet);

    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    public void j() {
        if (getVisibility() != 0) {
            removeCallbacks(this.f24332k);
            return;
        }
        removeCallbacks(this.f24333l);
        long uptimeMillis = SystemClock.uptimeMillis() - this.f24328g;
        int i10 = this.f24327f;
        if (uptimeMillis >= ((long) i10)) {
            this.f24333l.run();
        } else {
            postDelayed(this.f24333l, ((long) i10) - uptimeMillis);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        View view = this;
        while (view.getVisibility() == 0) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o();
        if (r()) {
            l();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        removeCallbacks(this.f24333l);
        removeCallbacks(this.f24332k);
        ((f) getCurrentDrawable()).m();
        q();
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public synchronized void onDraw(@NonNull Canvas canvas) {
        int save = canvas.save();
        if (!(getPaddingLeft() == 0 && getPaddingTop() == 0)) {
            canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
        }
        if (!(getPaddingRight() == 0 && getPaddingBottom() == 0)) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(save);
    }

    /* access modifiers changed from: protected */
    public synchronized void onMeasure(int i10, int i11) {
        g currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate != null) {
            setMeasuredDimension(currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i10) : currentDrawingDelegate.e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : currentDrawingDelegate.d() + getPaddingTop() + getPaddingBottom());
        }
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        h(i10 == 0);
    }

    /* access modifiers changed from: protected */
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        h(false);
    }

    public void p() {
        if (this.f24326e > 0) {
            removeCallbacks(this.f24332k);
            postDelayed(this.f24332k, (long) this.f24326e);
            return;
        }
        this.f24332k.run();
    }

    /* access modifiers changed from: package-private */
    public boolean r() {
        return ViewCompat.O0(this) && getWindowVisibility() == 0 && m();
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setAnimatorDurationScaleProvider(@NonNull a aVar) {
        this.f24329h = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f24398c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f24398c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.f24322a.f24356f = i10;
        invalidate();
    }

    public synchronized void setIndeterminate(boolean z10) {
        if (z10 != isIndeterminate()) {
            f fVar = (f) getCurrentDrawable();
            if (fVar != null) {
                fVar.m();
            }
            super.setIndeterminate(z10);
            f fVar2 = (f) getCurrentDrawable();
            if (fVar2 != null) {
                fVar2.w(r(), false, false);
            }
            if ((fVar2 instanceof i) && r()) {
                ((i) fVar2).A().g();
            }
            this.f24330i = false;
        }
    }

    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable((Drawable) null);
        } else if (drawable instanceof i) {
            ((f) drawable).m();
            super.setIndeterminateDrawable(drawable);
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        }
    }

    public void setIndicatorColor(@ColorInt int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{n.b(getContext(), a.c.colorPrimary, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.f24322a.f24353c = iArr;
            getIndeterminateDrawable().A().c();
            invalidate();
        }
    }

    public synchronized void setProgress(int i10) {
        if (!isIndeterminate()) {
            setProgressCompat(i10, false);
        }
    }

    public void setProgressCompat(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() != null && !z10) {
                getProgressDrawable().jumpToCurrentState();
            }
        } else if (getProgressDrawable() != null) {
            this.f24323b = i10;
            this.f24324c = z10;
            this.f24330i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f24329h.a(getContext().getContentResolver()) == 0.0f) {
                this.f24334m.b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().A().f();
            }
        }
    }

    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable((Drawable) null);
        } else if (drawable instanceof e) {
            e eVar = (e) drawable;
            eVar.m();
            super.setProgressDrawable(eVar);
            eVar.I(((float) getProgress()) / ((float) getMax()));
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.f24322a.f24355e = i10;
        invalidate();
    }

    public void setTrackColor(@ColorInt int i10) {
        S s10 = this.f24322a;
        if (s10.f24354d != i10) {
            s10.f24354d = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@Px int i10) {
        S s10 = this.f24322a;
        if (s10.f24352b != i10) {
            s10.f24352b = Math.min(i10, s10.f24351a / 2);
        }
    }

    public void setTrackThickness(@Px int i10) {
        S s10 = this.f24322a;
        if (s10.f24351a != i10) {
            s10.f24351a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 == 0 || i10 == 4 || i10 == 8) {
            this.f24331j = i10;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }
}
