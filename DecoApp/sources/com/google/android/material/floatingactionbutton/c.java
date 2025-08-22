package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.q1;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class c extends Drawable {

    /* renamed from: q  reason: collision with root package name */
    private static final float f23875q = 1.3333f;

    /* renamed from: a  reason: collision with root package name */
    private final o f23876a = o.k();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Paint f23877b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f23878c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f23879d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final RectF f23880e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private final RectF f23881f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    private final b f23882g = new b();
    @Dimension

    /* renamed from: h  reason: collision with root package name */
    float f23883h;
    @ColorInt

    /* renamed from: i  reason: collision with root package name */
    private int f23884i;
    @ColorInt

    /* renamed from: j  reason: collision with root package name */
    private int f23885j;
    @ColorInt

    /* renamed from: k  reason: collision with root package name */
    private int f23886k;
    @ColorInt

    /* renamed from: l  reason: collision with root package name */
    private int f23887l;
    @ColorInt

    /* renamed from: m  reason: collision with root package name */
    private int f23888m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f23889n = true;

    /* renamed from: o  reason: collision with root package name */
    private n f23890o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f23891p;

    private class b extends Drawable.ConstantState {
        private b() {
        }

        public int getChangingConfigurations() {
            return 0;
        }

        @NonNull
        public Drawable newDrawable() {
            return c.this;
        }
    }

    c(n nVar) {
        this.f23890o = nVar;
        Paint paint = new Paint(1);
        this.f23877b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @NonNull
    private Shader a() {
        Rect rect = this.f23879d;
        copyBounds(rect);
        float height = this.f23883h / ((float) rect.height());
        return new LinearGradient(0.0f, (float) rect.top, 0.0f, (float) rect.bottom, new int[]{q1.t(this.f23884i, this.f23888m), q1.t(this.f23885j, this.f23888m), q1.t(q1.B(this.f23885j, 0), this.f23888m), q1.t(q1.B(this.f23887l, 0), this.f23888m), q1.t(this.f23887l, this.f23888m), q1.t(this.f23886k, this.f23888m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public RectF b() {
        this.f23881f.set(getBounds());
        return this.f23881f;
    }

    public n c() {
        return this.f23890o;
    }

    /* access modifiers changed from: package-private */
    public void d(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f23888m = colorStateList.getColorForState(getState(), this.f23888m);
        }
        this.f23891p = colorStateList;
        this.f23889n = true;
        invalidateSelf();
    }

    public void draw(@NonNull Canvas canvas) {
        if (this.f23889n) {
            this.f23877b.setShader(a());
            this.f23889n = false;
        }
        float strokeWidth = this.f23877b.getStrokeWidth() / 2.0f;
        copyBounds(this.f23879d);
        this.f23880e.set(this.f23879d);
        float min = Math.min(this.f23890o.r().a(b()), this.f23880e.width() / 2.0f);
        if (this.f23890o.u(b())) {
            this.f23880e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f23880e, min, min, this.f23877b);
        }
    }

    public void e(@Dimension float f10) {
        if (this.f23883h != f10) {
            this.f23883h = f10;
            this.f23877b.setStrokeWidth(f10 * f23875q);
            this.f23889n = true;
            invalidateSelf();
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@ColorInt int i10, @ColorInt int i11, @ColorInt int i12, @ColorInt int i13) {
        this.f23884i = i10;
        this.f23885j = i11;
        this.f23886k = i12;
        this.f23887l = i13;
    }

    public void g(n nVar) {
        this.f23890o = nVar;
        invalidateSelf();
    }

    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f23882g;
    }

    public int getOpacity() {
        return this.f23883h > 0.0f ? -3 : -2;
    }

    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f23890o.u(b())) {
            outline.setRoundRect(getBounds(), this.f23890o.r().a(b()));
            return;
        }
        copyBounds(this.f23879d);
        this.f23880e.set(this.f23879d);
        this.f23876a.d(this.f23890o, 1.0f, this.f23880e, this.f23878c);
        y2.a.h(outline, this.f23878c);
    }

    public boolean getPadding(@NonNull Rect rect) {
        if (!this.f23890o.u(b())) {
            return true;
        }
        int round = Math.round(this.f23883h);
        rect.set(round, round, round, round);
        return true;
    }

    public boolean isStateful() {
        ColorStateList colorStateList = this.f23891p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        this.f23889n = true;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f23891p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f23888m)) == this.f23888m)) {
            this.f23889n = true;
            this.f23888m = colorForState;
        }
        if (this.f23889n) {
            invalidateSelf();
        }
        return this.f23889n;
    }

    public void setAlpha(@IntRange(from = 0, to = 255) int i10) {
        this.f23877b.setAlpha(i10);
        invalidateSelf();
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f23877b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
