package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
    public static final int A = 1;
    public static final int B = 0;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 3;

    /* renamed from: y  reason: collision with root package name */
    public static final int f24345y = a.n.Widget_MaterialComponents_LinearProgressIndicator;

    /* renamed from: z  reason: collision with root package name */
    public static final int f24346z = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IndeterminateAnimationType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IndicatorDirection {
    }

    public LinearProgressIndicator(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10, f24345y);
        t();
    }

    private void t() {
        setIndeterminateDrawable(i.z(getContext(), (LinearProgressIndicatorSpec) this.f24322a));
        setProgressDrawable(e.C(getContext(), (LinearProgressIndicatorSpec) this.f24322a));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f24322a).f24347g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f24322a).f24348h;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        S s10 = this.f24322a;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s10;
        boolean z11 = true;
        if (!(((LinearProgressIndicatorSpec) s10).f24348h == 1 || ((ViewCompat.Z(this) == 1 && ((LinearProgressIndicatorSpec) this.f24322a).f24348h == 2) || (ViewCompat.Z(this) == 0 && ((LinearProgressIndicatorSpec) this.f24322a).f24348h == 3)))) {
            z11 = false;
        }
        linearProgressIndicatorSpec.f24349i = z11;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingLeft = i10 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i11 - (getPaddingTop() + getPaddingBottom());
        i indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        e progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: s */
    public LinearProgressIndicatorSpec i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i10) {
        i iVar;
        h hVar;
        if (((LinearProgressIndicatorSpec) this.f24322a).f24347g != i10) {
            if (!r() || !isIndeterminate()) {
                S s10 = this.f24322a;
                ((LinearProgressIndicatorSpec) s10).f24347g = i10;
                ((LinearProgressIndicatorSpec) s10).e();
                if (i10 == 0) {
                    iVar = getIndeterminateDrawable();
                    hVar = new k((LinearProgressIndicatorSpec) this.f24322a);
                } else {
                    iVar = getIndeterminateDrawable();
                    hVar = new l(getContext(), (LinearProgressIndicatorSpec) this.f24322a);
                }
                iVar.C(hVar);
                invalidate();
                return;
            }
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
    }

    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f24322a).e();
    }

    public void setIndicatorDirection(int i10) {
        S s10 = this.f24322a;
        ((LinearProgressIndicatorSpec) s10).f24348h = i10;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s10;
        boolean z10 = true;
        if (!(i10 == 1 || ((ViewCompat.Z(this) == 1 && ((LinearProgressIndicatorSpec) this.f24322a).f24348h == 2) || (ViewCompat.Z(this) == 0 && i10 == 3)))) {
            z10 = false;
        }
        linearProgressIndicatorSpec.f24349i = z10;
        invalidate();
    }

    public void setProgressCompat(int i10, boolean z10) {
        S s10 = this.f24322a;
        if (s10 == null || ((LinearProgressIndicatorSpec) s10).f24347g != 0 || !isIndeterminate()) {
            super.setProgressCompat(i10, z10);
        }
    }

    public void setTrackCornerRadius(int i10) {
        super.setTrackCornerRadius(i10);
        ((LinearProgressIndicatorSpec) this.f24322a).e();
        invalidate();
    }
}
