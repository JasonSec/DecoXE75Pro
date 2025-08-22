package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import com.google.android.material.internal.b0;
import com.google.android.material.resources.c;
import v2.a;

public final class CircularProgressIndicatorSpec extends b {
    @Px

    /* renamed from: g  reason: collision with root package name */
    public int f24342g;
    @Px

    /* renamed from: h  reason: collision with root package name */
    public int f24343h;

    /* renamed from: i  reason: collision with root package name */
    public int f24344i;

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.f24340y);
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.f.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(a.f.mtrl_progress_circular_inset_medium);
        TypedArray k10 = b0.k(context, attributeSet, a.o.CircularProgressIndicator, i10, i11, new int[0]);
        this.f24342g = Math.max(c.d(context, k10, a.o.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.f24351a * 2);
        this.f24343h = c.d(context, k10, a.o.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.f24344i = k10.getInt(a.o.CircularProgressIndicator_indicatorDirectionCircular, 0);
        k10.recycle();
        e();
    }

    /* access modifiers changed from: package-private */
    public void e() {
    }
}
