package com.google.android.material.ripple;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.q1;
import com.google.android.material.color.n;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class b {
    @ChecksSdkIntAtLeast(api = 21)

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f24487a = true;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f24488b = {16842919};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f24489c = {16843623, 16842908};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f24490d = {16842908};

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f24491e = {16843623};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f24492f = {16842913, 16842919};

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f24493g = {16842913, 16843623, 16842908};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f24494h = {16842913, 16842908};

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f24495i = {16842913, 16843623};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f24496j = {16842913};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f24497k = {16842910, 16842919};
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    static final String f24498l = b.class.getSimpleName();
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    static final String f24499m = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";

    @RequiresApi(21)
    private static class a {
        private a() {
        }

        /* access modifiers changed from: private */
        @DoNotInline
        public static Drawable b(@NonNull Context context, @Px int i10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(n.i(context, a.c.colorControlHighlight, ColorStateList.valueOf(0)), (Drawable) null, new InsetDrawable(gradientDrawable, i10, i10, i10, i10));
        }
    }

    private b() {
    }

    @NonNull
    public static ColorStateList a(@Nullable ColorStateList colorStateList) {
        if (f24487a) {
            int[] iArr = f24490d;
            return new ColorStateList(new int[][]{f24496j, iArr, StateSet.NOTHING}, new int[]{d(colorStateList, f24492f), d(colorStateList, iArr), d(colorStateList, f24488b)});
        }
        int[] iArr2 = f24492f;
        int[] iArr3 = f24493g;
        int[] iArr4 = f24494h;
        int[] iArr5 = f24495i;
        int[] iArr6 = f24488b;
        int[] iArr7 = f24489c;
        int[] iArr8 = f24490d;
        int[] iArr9 = f24491e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f24496j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{d(colorStateList, iArr2), d(colorStateList, iArr3), d(colorStateList, iArr4), d(colorStateList, iArr5), 0, d(colorStateList, iArr6), d(colorStateList, iArr7), d(colorStateList, iArr8), d(colorStateList, iArr9), 0});
    }

    @RequiresApi(21)
    @NonNull
    public static Drawable b(@NonNull Context context, @Px int i10) {
        return a.b(context, i10);
    }

    @TargetApi(21)
    @ColorInt
    private static int c(@ColorInt int i10) {
        return q1.B(i10, Math.min(Color.alpha(i10) * 2, 255));
    }

    @ColorInt
    private static int d(@Nullable ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f24487a ? c(colorForState) : colorForState;
    }

    @NonNull
    public static ColorStateList e(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f24497k, 0)) != 0) {
            Log.w(f24498l, f24499m);
        }
        return colorStateList;
    }

    public static boolean f(@NonNull int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}
