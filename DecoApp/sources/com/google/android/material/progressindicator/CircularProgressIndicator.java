package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
    public static final int A = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f24340y = a.n.Widget_MaterialComponents_CircularProgressIndicator;

    /* renamed from: z  reason: collision with root package name */
    public static final int f24341z = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IndicatorDirection {
    }

    public CircularProgressIndicator(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10, f24340y);
        t();
    }

    private void t() {
        setIndeterminateDrawable(i.y(getContext(), (CircularProgressIndicatorSpec) this.f24322a));
        setProgressDrawable(e.B(getContext(), (CircularProgressIndicatorSpec) this.f24322a));
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f24322a).f24344i;
    }

    @Px
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f24322a).f24343h;
    }

    @Px
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f24322a).f24342g;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: s */
    public CircularProgressIndicatorSpec i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndicatorDirection(int i10) {
        ((CircularProgressIndicatorSpec) this.f24322a).f24344i = i10;
        invalidate();
    }

    public void setIndicatorInset(@Px int i10) {
        S s10 = this.f24322a;
        if (((CircularProgressIndicatorSpec) s10).f24343h != i10) {
            ((CircularProgressIndicatorSpec) s10).f24343h = i10;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i10) {
        int max = Math.max(i10, getTrackThickness() * 2);
        S s10 = this.f24322a;
        if (((CircularProgressIndicatorSpec) s10).f24342g != max) {
            ((CircularProgressIndicatorSpec) s10).f24342g = max;
            ((CircularProgressIndicatorSpec) s10).e();
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        super.setTrackThickness(i10);
        ((CircularProgressIndicatorSpec) this.f24322a).e();
    }
}
