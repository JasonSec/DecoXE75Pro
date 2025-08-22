package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.q1;
import androidx.core.view.t3;
import com.google.android.material.color.n;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final int f24087a = 128;

    private e() {
    }

    public static void a(@NonNull Window window, boolean z10) {
        b(window, z10, (Integer) null, (Integer) null);
    }

    public static void b(@NonNull Window window, boolean z10, @ColorInt @Nullable Integer num, @ColorInt @Nullable Integer num2) {
        boolean z11 = false;
        boolean z12 = num == null || num.intValue() == 0;
        if (num2 == null || num2.intValue() == 0) {
            z11 = true;
        }
        if (z12 || z11) {
            int b10 = n.b(window.getContext(), 16842801, -16777216);
            if (z12) {
                num = Integer.valueOf(b10);
            }
            if (z11) {
                num2 = Integer.valueOf(b10);
            }
        }
        t3.c(window, !z10);
        int d10 = d(window.getContext(), z10);
        int c10 = c(window.getContext(), z10);
        window.setStatusBarColor(d10);
        window.setNavigationBarColor(c10);
        g(window, e(d10, n.m(num.intValue())));
        f(window, e(c10, n.m(num2.intValue())));
    }

    @TargetApi(21)
    private static int c(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return q1.B(n.b(context, 16843858, -16777216), 128);
        }
        if (z10) {
            return 0;
        }
        return n.b(context, 16843858, -16777216);
    }

    @TargetApi(21)
    private static int d(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return n.b(context, 16843857, -16777216);
    }

    private static boolean e(int i10, boolean z10) {
        return n.m(i10) || (i10 == 0 && z10);
    }

    public static void f(@NonNull Window window, boolean z10) {
        t3.a(window, window.getDecorView()).h(z10);
    }

    public static void g(@NonNull Window window, boolean z10) {
        t3.a(window, window.getDecorView()).i(z10);
    }
}
