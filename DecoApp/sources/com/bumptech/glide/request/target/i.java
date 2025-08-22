package com.bumptech.glide.request.target;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.util.m;

public class i extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f19742a;

    /* renamed from: b  reason: collision with root package name */
    private final RectF f19743b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f19744c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f19745d;

    /* renamed from: e  reason: collision with root package name */
    private a f19746e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f19747f;

    static final class a extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f19748a;

        /* renamed from: b  reason: collision with root package name */
        final int f19749b;

        /* renamed from: c  reason: collision with root package name */
        final int f19750c;

        a(Drawable.ConstantState constantState, int i10, int i11) {
            this.f19748a = constantState;
            this.f19749b = i10;
            this.f19750c = i11;
        }

        a(a aVar) {
            this(aVar.f19748a, aVar.f19749b, aVar.f19750c);
        }

        public int getChangingConfigurations() {
            return 0;
        }

        @NonNull
        public Drawable newDrawable() {
            return new i(this, this.f19748a.newDrawable());
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new i(this, this.f19748a.newDrawable(resources));
        }
    }

    public i(Drawable drawable, int i10, int i11) {
        this(new a(drawable.getConstantState(), i10, i11), drawable);
    }

    i(a aVar, Drawable drawable) {
        this.f19746e = (a) m.d(aVar);
        this.f19745d = (Drawable) m.d(drawable);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f19742a = new Matrix();
        this.f19743b = new RectF(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        this.f19744c = new RectF();
    }

    private void a() {
        this.f19742a.setRectToRect(this.f19743b, this.f19744c, Matrix.ScaleToFit.CENTER);
    }

    public void clearColorFilter() {
        this.f19745d.clearColorFilter();
    }

    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.concat(this.f19742a);
        this.f19745d.draw(canvas);
        canvas.restore();
    }

    @RequiresApi(19)
    public int getAlpha() {
        return this.f19745d.getAlpha();
    }

    public Drawable.Callback getCallback() {
        return this.f19745d.getCallback();
    }

    public int getChangingConfigurations() {
        return this.f19745d.getChangingConfigurations();
    }

    public Drawable.ConstantState getConstantState() {
        return this.f19746e;
    }

    @NonNull
    public Drawable getCurrent() {
        return this.f19745d.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f19746e.f19750c;
    }

    public int getIntrinsicWidth() {
        return this.f19746e.f19749b;
    }

    public int getMinimumHeight() {
        return this.f19745d.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.f19745d.getMinimumWidth();
    }

    public int getOpacity() {
        return this.f19745d.getOpacity();
    }

    public boolean getPadding(@NonNull Rect rect) {
        return this.f19745d.getPadding(rect);
    }

    public void invalidateSelf() {
        super.invalidateSelf();
        this.f19745d.invalidateSelf();
    }

    @NonNull
    public Drawable mutate() {
        if (!this.f19747f && super.mutate() == this) {
            this.f19745d = this.f19745d.mutate();
            this.f19746e = new a(this.f19746e);
            this.f19747f = true;
        }
        return this;
    }

    public void scheduleSelf(@NonNull Runnable runnable, long j10) {
        super.scheduleSelf(runnable, j10);
        this.f19745d.scheduleSelf(runnable, j10);
    }

    public void setAlpha(int i10) {
        this.f19745d.setAlpha(i10);
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f19744c.set((float) i10, (float) i11, (float) i12, (float) i13);
        a();
    }

    public void setBounds(@NonNull Rect rect) {
        super.setBounds(rect);
        this.f19744c.set(rect);
        a();
    }

    public void setChangingConfigurations(int i10) {
        this.f19745d.setChangingConfigurations(i10);
    }

    public void setColorFilter(int i10, @NonNull PorterDuff.Mode mode) {
        this.f19745d.setColorFilter(i10, mode);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f19745d.setColorFilter(colorFilter);
    }

    @Deprecated
    public void setDither(boolean z10) {
        this.f19745d.setDither(z10);
    }

    public void setFilterBitmap(boolean z10) {
        this.f19745d.setFilterBitmap(z10);
    }

    public boolean setVisible(boolean z10, boolean z11) {
        return this.f19745d.setVisible(z10, z11);
    }

    public void unscheduleSelf(@NonNull Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.f19745d.unscheduleSelf(runnable);
    }
}
