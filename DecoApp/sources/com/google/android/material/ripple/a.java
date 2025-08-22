package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.p;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a extends Drawable implements r, p {

    /* renamed from: a  reason: collision with root package name */
    private b f24484a;

    static final class b extends Drawable.ConstantState {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        MaterialShapeDrawable f24485a;

        /* renamed from: b  reason: collision with root package name */
        boolean f24486b;

        public b(@NonNull b bVar) {
            this.f24485a = (MaterialShapeDrawable) bVar.f24485a.getConstantState().newDrawable();
            this.f24486b = bVar.f24486b;
        }

        public b(MaterialShapeDrawable materialShapeDrawable) {
            this.f24485a = materialShapeDrawable;
            this.f24486b = false;
        }

        @NonNull
        /* renamed from: a */
        public a newDrawable() {
            return new a(new b(this));
        }

        public int getChangingConfigurations() {
            return 0;
        }
    }

    private a(b bVar) {
        this.f24484a = bVar;
    }

    public a(n nVar) {
        this(new b(new MaterialShapeDrawable(nVar)));
    }

    @NonNull
    /* renamed from: a */
    public a mutate() {
        this.f24484a = new b(this.f24484a);
        return this;
    }

    public void draw(Canvas canvas) {
        b bVar = this.f24484a;
        if (bVar.f24486b) {
            bVar.f24485a.draw(canvas);
        }
    }

    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f24484a;
    }

    public int getOpacity() {
        return this.f24484a.f24485a.getOpacity();
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f24484a.f24485a.getShapeAppearanceModel();
    }

    public boolean isStateful() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f24484a.f24485a.setBounds(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f24484a.f24485a.setState(iArr)) {
            onStateChange = true;
        }
        boolean f10 = b.f(iArr);
        b bVar = this.f24484a;
        if (bVar.f24486b == f10) {
            return onStateChange;
        }
        bVar.f24486b = f10;
        return true;
    }

    public void setAlpha(int i10) {
        this.f24484a.f24485a.setAlpha(i10);
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f24484a.f24485a.setColorFilter(colorFilter);
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        this.f24484a.f24485a.setShapeAppearanceModel(nVar);
    }

    public void setTint(@ColorInt int i10) {
        this.f24484a.f24485a.setTint(i10);
    }

    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f24484a.f24485a.setTintList(colorStateList);
    }

    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        this.f24484a.f24485a.setTintMode(mode);
    }
}
