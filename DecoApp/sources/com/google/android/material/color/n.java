package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.q1;
import com.google.android.material.color.utilities.b0;
import com.google.android.material.resources.b;
import v2.a;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public static final float f23390a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final float f23391b = 0.54f;

    /* renamed from: c  reason: collision with root package name */
    public static final float f23392c = 0.38f;

    /* renamed from: d  reason: collision with root package name */
    public static final float f23393d = 0.32f;

    /* renamed from: e  reason: collision with root package name */
    public static final float f23394e = 0.12f;

    /* renamed from: f  reason: collision with root package name */
    private static final int f23395f = 40;

    /* renamed from: g  reason: collision with root package name */
    private static final int f23396g = 100;

    /* renamed from: h  reason: collision with root package name */
    private static final int f23397h = 90;

    /* renamed from: i  reason: collision with root package name */
    private static final int f23398i = 10;

    /* renamed from: j  reason: collision with root package name */
    private static final int f23399j = 80;

    /* renamed from: k  reason: collision with root package name */
    private static final int f23400k = 20;

    /* renamed from: l  reason: collision with root package name */
    private static final int f23401l = 30;

    /* renamed from: m  reason: collision with root package name */
    private static final int f23402m = 90;

    private n() {
    }

    @ColorInt
    public static int a(@ColorInt int i10, @IntRange(from = 0, to = 255) int i11) {
        return q1.B(i10, (Color.alpha(i10) * i11) / 255);
    }

    @ColorInt
    public static int b(@NonNull Context context, @AttrRes int i10, @ColorInt int i11) {
        TypedValue a10 = b.a(context, i10);
        return a10 != null ? r(context, a10) : i11;
    }

    @ColorInt
    public static int c(Context context, @AttrRes int i10, String str) {
        return r(context, b.i(context, i10, str));
    }

    @ColorInt
    public static int d(@NonNull View view, @AttrRes int i10) {
        return r(view.getContext(), b.j(view, i10));
    }

    @ColorInt
    public static int e(@NonNull View view, @AttrRes int i10, @ColorInt int i11) {
        return b(view.getContext(), i10, i11);
    }

    @ColorInt
    private static int f(@ColorInt int i10, @IntRange(from = 0, to = 100) int i11) {
        b0 b10 = b0.b(i10);
        b10.j((double) i11);
        return b10.k();
    }

    @NonNull
    public static g g(@ColorInt int i10, boolean z10) {
        return z10 ? new g(f(i10, 40), f(i10, 100), f(i10, 90), f(i10, 10)) : new g(f(i10, 80), f(i10, 20), f(i10, 30), f(i10, 90));
    }

    @NonNull
    public static g h(@NonNull Context context, @ColorInt int i10) {
        return g(i10, b.b(context, a.c.isLightTheme, true));
    }

    @NonNull
    public static ColorStateList i(@NonNull Context context, @AttrRes int i10, @NonNull ColorStateList colorStateList) {
        TypedValue a10 = b.a(context, i10);
        ColorStateList s10 = a10 != null ? s(context, a10) : null;
        return s10 == null ? colorStateList : s10;
    }

    @Nullable
    public static ColorStateList j(@NonNull Context context, @AttrRes int i10) {
        TypedValue a10 = b.a(context, i10);
        if (a10 == null) {
            return null;
        }
        int i11 = a10.resourceId;
        if (i11 != 0) {
            return ContextCompat.getColorStateList(context, i11);
        }
        int i12 = a10.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    @ColorInt
    public static int k(@ColorInt int i10, @ColorInt int i11) {
        return com.google.android.material.color.utilities.a.b(i10, i11);
    }

    @ColorInt
    public static int l(@NonNull Context context, @ColorInt int i10) {
        return k(i10, c(context, a.c.colorPrimary, n.class.getCanonicalName()));
    }

    public static boolean m(@ColorInt int i10) {
        return i10 != 0 && q1.m(i10) > 0.5d;
    }

    @ColorInt
    public static int n(@ColorInt int i10, @ColorInt int i11) {
        return q1.t(i11, i10);
    }

    @ColorInt
    public static int o(@ColorInt int i10, @ColorInt int i11, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return n(i10, q1.B(i11, Math.round(((float) Color.alpha(i11)) * f10)));
    }

    @ColorInt
    public static int p(@NonNull View view, @AttrRes int i10, @AttrRes int i11) {
        return q(view, i10, i11, 1.0f);
    }

    @ColorInt
    public static int q(@NonNull View view, @AttrRes int i10, @AttrRes int i11, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return o(d(view, i10), d(view, i11), f10);
    }

    private static int r(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? ContextCompat.getColor(context, i10) : typedValue.data;
    }

    private static ColorStateList s(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? ContextCompat.getColorStateList(context, i10) : ColorStateList.valueOf(typedValue.data);
    }
}
