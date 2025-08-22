package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.internal.b0;
import v2.a;

public final class LinearProgressIndicatorSpec extends b {

    /* renamed from: g  reason: collision with root package name */
    public int f24347g;

    /* renamed from: h  reason: collision with root package name */
    public int f24348h;

    /* renamed from: i  reason: collision with root package name */
    boolean f24349i;

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        this(context, attributeSet, i10, LinearProgressIndicator.f24345y);
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        boolean z10 = false;
        TypedArray k10 = b0.k(context, attributeSet, a.o.LinearProgressIndicator, a.c.linearProgressIndicatorStyle, LinearProgressIndicator.f24345y, new int[0]);
        this.f24347g = k10.getInt(a.o.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.f24348h = k10.getInt(a.o.LinearProgressIndicator_indicatorDirectionLinear, 0);
        k10.recycle();
        e();
        this.f24349i = this.f24348h == 1 ? true : z10;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (this.f24347g != 0) {
            return;
        }
        if (this.f24352b > 0) {
            throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
        } else if (this.f24353c.length < 3) {
            throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
        }
    }
}
