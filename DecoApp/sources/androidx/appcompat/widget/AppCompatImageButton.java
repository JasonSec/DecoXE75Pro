package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.v1;
import androidx.core.widget.e0;
import d.a;

public class AppCompatImageButton extends ImageButton implements v1, e0 {

    /* renamed from: a  reason: collision with root package name */
    private final d f1049a;

    /* renamed from: b  reason: collision with root package name */
    private final k f1050b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1051c;

    public AppCompatImageButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public AppCompatImageButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.imageButtonStyle);
    }

    public AppCompatImageButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(b1.b(context), attributeSet, i10);
        this.f1051c = false;
        z0.a(this, getContext());
        d dVar = new d(this);
        this.f1049a = dVar;
        dVar.e(attributeSet, i10);
        k kVar = new k(this);
        this.f1050b = kVar;
        kVar.g(attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1049a;
        if (dVar != null) {
            dVar.b();
        }
        k kVar = this.f1050b;
        if (kVar != null) {
            kVar.c();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        d dVar = this.f1049a;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1049a;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportImageTintList() {
        k kVar = this.f1050b;
        if (kVar != null) {
            return kVar.d();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportImageTintMode() {
        k kVar = this.f1050b;
        if (kVar != null) {
            return kVar.e();
        }
        return null;
    }

    public boolean hasOverlappingRendering() {
        return this.f1050b.f() && super.hasOverlappingRendering();
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d dVar = this.f1049a;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        d dVar = this.f1049a;
        if (dVar != null) {
            dVar.g(i10);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        k kVar = this.f1050b;
        if (kVar != null) {
            kVar.c();
        }
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        k kVar = this.f1050b;
        if (!(kVar == null || drawable == null || this.f1051c)) {
            kVar.h(drawable);
        }
        super.setImageDrawable(drawable);
        k kVar2 = this.f1050b;
        if (kVar2 != null) {
            kVar2.c();
            if (!this.f1051c) {
                this.f1050b.b();
            }
        }
    }

    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f1051c = true;
    }

    public void setImageResource(@DrawableRes int i10) {
        this.f1050b.i(i10);
    }

    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        k kVar = this.f1050b;
        if (kVar != null) {
            kVar.c();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        d dVar = this.f1049a;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        d dVar = this.f1049a;
        if (dVar != null) {
            dVar.j(mode);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        k kVar = this.f1050b;
        if (kVar != null) {
            kVar.k(colorStateList);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        k kVar = this.f1050b;
        if (kVar != null) {
            kVar.l(mode);
        }
    }
}
