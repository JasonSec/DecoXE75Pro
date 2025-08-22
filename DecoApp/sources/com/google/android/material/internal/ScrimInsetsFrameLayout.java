package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ScrimInsetsFrameLayout extends FrameLayout {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    Drawable f23986a;

    /* renamed from: b  reason: collision with root package name */
    Rect f23987b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f23988c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f23989d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f23990e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f23991f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f23992g;

    class a implements o1 {
        a() {
        }

        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f23987b == null) {
                scrimInsetsFrameLayout.f23987b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f23987b.set(windowInsetsCompat.p(), windowInsetsCompat.r(), windowInsetsCompat.q(), windowInsetsCompat.o());
            ScrimInsetsFrameLayout.this.a(windowInsetsCompat);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!windowInsetsCompat.w() || ScrimInsetsFrameLayout.this.f23986a == null);
            ViewCompat.n1(ScrimInsetsFrameLayout.this);
            return windowInsetsCompat.c();
        }
    }

    public ScrimInsetsFrameLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23988c = new Rect();
        this.f23989d = true;
        this.f23990e = true;
        this.f23991f = true;
        this.f23992g = true;
        TypedArray k10 = b0.k(context, attributeSet, a.o.ScrimInsetsFrameLayout, i10, a.n.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f23986a = k10.getDrawable(a.o.ScrimInsetsFrameLayout_insetForeground);
        k10.recycle();
        setWillNotDraw(true);
        ViewCompat.a2(this, new a());
    }

    /* access modifiers changed from: protected */
    public void a(WindowInsetsCompat windowInsetsCompat) {
    }

    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f23987b != null && this.f23986a != null) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            if (this.f23989d) {
                this.f23988c.set(0, 0, width, this.f23987b.top);
                this.f23986a.setBounds(this.f23988c);
                this.f23986a.draw(canvas);
            }
            if (this.f23990e) {
                this.f23988c.set(0, height - this.f23987b.bottom, width, height);
                this.f23986a.setBounds(this.f23988c);
                this.f23986a.draw(canvas);
            }
            if (this.f23991f) {
                Rect rect = this.f23988c;
                Rect rect2 = this.f23987b;
                rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
                this.f23986a.setBounds(this.f23988c);
                this.f23986a.draw(canvas);
            }
            if (this.f23992g) {
                Rect rect3 = this.f23988c;
                Rect rect4 = this.f23987b;
                rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
                this.f23986a.setBounds(this.f23988c);
                this.f23986a.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f23986a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f23986a;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.f23990e = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.f23991f = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.f23992g = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.f23989d = z10;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f23986a = drawable;
    }
}
