package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import com.google.android.material.color.n;
import com.google.android.material.internal.b0;
import com.google.android.material.resources.c;
import v2.a;

public abstract class b {
    @Px

    /* renamed from: a  reason: collision with root package name */
    public int f24351a;
    @Px

    /* renamed from: b  reason: collision with root package name */
    public int f24352b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public int[] f24353c = new int[0];
    @ColorInt

    /* renamed from: d  reason: collision with root package name */
    public int f24354d;

    /* renamed from: e  reason: collision with root package name */
    public int f24355e;

    /* renamed from: f  reason: collision with root package name */
    public int f24356f;

    protected b(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.f.mtrl_progress_track_thickness);
        TypedArray k10 = b0.k(context, attributeSet, a.o.BaseProgressIndicator, i10, i11, new int[0]);
        this.f24351a = c.d(context, k10, a.o.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.f24352b = Math.min(c.d(context, k10, a.o.BaseProgressIndicator_trackCornerRadius, 0), this.f24351a / 2);
        this.f24355e = k10.getInt(a.o.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f24356f = k10.getInt(a.o.BaseProgressIndicator_hideAnimationBehavior, 0);
        c(context, k10);
        d(context, k10);
        k10.recycle();
    }

    private void c(@NonNull Context context, @NonNull TypedArray typedArray) {
        int i10 = a.o.BaseProgressIndicator_indicatorColor;
        if (!typedArray.hasValue(i10)) {
            this.f24353c = new int[]{n.b(context, a.c.colorPrimary, -1)};
        } else if (typedArray.peekValue(i10).type != 1) {
            this.f24353c = new int[]{typedArray.getColor(i10, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i10, -1));
            this.f24353c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
    }

    private void d(@NonNull Context context, @NonNull TypedArray typedArray) {
        int a10;
        int i10 = a.o.BaseProgressIndicator_trackColor;
        if (typedArray.hasValue(i10)) {
            a10 = typedArray.getColor(i10, -1);
        } else {
            this.f24354d = this.f24353c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f10 = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            a10 = n.a(this.f24354d, (int) (f10 * 255.0f));
        }
        this.f24354d = a10;
    }

    public boolean a() {
        return this.f24356f != 0;
    }

    public boolean b() {
        return this.f24355e != 0;
    }

    /* access modifiers changed from: package-private */
    public abstract void e();
}
