package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class r extends Drawable implements Drawable.Callback, q, p {

    /* renamed from: g  reason: collision with root package name */
    static final PorterDuff.Mode f8903g = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    private int f8904a;

    /* renamed from: b  reason: collision with root package name */
    private PorterDuff.Mode f8905b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8906c;

    /* renamed from: d  reason: collision with root package name */
    t f8907d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8908e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f8909f;

    r(@Nullable Drawable drawable) {
        this.f8907d = d();
        b(drawable);
    }

    r(@NonNull t tVar, @Nullable Resources resources) {
        this.f8907d = tVar;
        e(resources);
    }

    @NonNull
    private t d() {
        return new t(this.f8907d);
    }

    private void e(@Nullable Resources resources) {
        Drawable.ConstantState constantState;
        t tVar = this.f8907d;
        if (tVar != null && (constantState = tVar.f8913b) != null) {
            b(constantState.newDrawable(resources));
        }
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        t tVar = this.f8907d;
        ColorStateList colorStateList = tVar.f8914c;
        PorterDuff.Mode mode = tVar.f8915d;
        if (colorStateList == null || mode == null) {
            this.f8906c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f8906c && colorForState == this.f8904a && mode == this.f8905b)) {
                setColorFilter(colorForState, mode);
                this.f8904a = colorForState;
                this.f8905b = mode;
                this.f8906c = true;
                return true;
            }
        }
        return false;
    }

    public final Drawable a() {
        return this.f8909f;
    }

    public final void b(Drawable drawable) {
        Drawable drawable2 = this.f8909f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f8909f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            t tVar = this.f8907d;
            if (tVar != null) {
                tVar.f8913b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        return true;
    }

    public void draw(@NonNull Canvas canvas) {
        this.f8909f.draw(canvas);
    }

    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        t tVar = this.f8907d;
        return changingConfigurations | (tVar != null ? tVar.getChangingConfigurations() : 0) | this.f8909f.getChangingConfigurations();
    }

    @Nullable
    public Drawable.ConstantState getConstantState() {
        t tVar = this.f8907d;
        if (tVar == null || !tVar.a()) {
            return null;
        }
        this.f8907d.f8912a = getChangingConfigurations();
        return this.f8907d;
    }

    @NonNull
    public Drawable getCurrent() {
        return this.f8909f.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f8909f.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.f8909f.getIntrinsicWidth();
    }

    @RequiresApi(23)
    public int getLayoutDirection() {
        return d.f(this.f8909f);
    }

    public int getMinimumHeight() {
        return this.f8909f.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.f8909f.getMinimumWidth();
    }

    public int getOpacity() {
        return this.f8909f.getOpacity();
    }

    public boolean getPadding(@NonNull Rect rect) {
        return this.f8909f.getPadding(rect);
    }

    @NonNull
    public int[] getState() {
        return this.f8909f.getState();
    }

    public Region getTransparentRegion() {
        return this.f8909f.getTransparentRegion();
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @RequiresApi(19)
    public boolean isAutoMirrored() {
        return d.h(this.f8909f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f8907d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L_0x000d
            androidx.core.graphics.drawable.t r0 = r1.f8907d
            if (r0 == 0) goto L_0x000d
            android.content.res.ColorStateList r0 = r0.f8914c
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001e
        L_0x0016:
            android.graphics.drawable.Drawable r0 = r1.f8909f
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0020
        L_0x001e:
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.r.isStateful():boolean");
    }

    public void jumpToCurrentState() {
        this.f8909f.jumpToCurrentState();
    }

    @NonNull
    public Drawable mutate() {
        if (!this.f8908e && super.mutate() == this) {
            this.f8907d = d();
            Drawable drawable = this.f8909f;
            if (drawable != null) {
                drawable.mutate();
            }
            t tVar = this.f8907d;
            if (tVar != null) {
                Drawable drawable2 = this.f8909f;
                tVar.f8913b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f8908e = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8909f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @RequiresApi(23)
    public boolean onLayoutDirectionChanged(int i10) {
        return d.m(this.f8909f, i10);
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        return this.f8909f.setLevel(i10);
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    public void setAlpha(int i10) {
        this.f8909f.setAlpha(i10);
    }

    @RequiresApi(19)
    public void setAutoMirrored(boolean z10) {
        d.j(this.f8909f, z10);
    }

    public void setChangingConfigurations(int i10) {
        this.f8909f.setChangingConfigurations(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f8909f.setColorFilter(colorFilter);
    }

    public void setDither(boolean z10) {
        this.f8909f.setDither(z10);
    }

    public void setFilterBitmap(boolean z10) {
        this.f8909f.setFilterBitmap(z10);
    }

    public boolean setState(@NonNull int[] iArr) {
        return f(iArr) || this.f8909f.setState(iArr);
    }

    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f8907d.f8914c = colorStateList;
        f(getState());
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f8907d.f8915d = mode;
        f(getState());
    }

    public boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f8909f.setVisible(z10, z11);
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
