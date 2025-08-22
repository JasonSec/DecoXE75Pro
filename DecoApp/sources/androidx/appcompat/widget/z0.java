package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.q1;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class z0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1704a = "ThemeUtils";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f1705b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static final int[] f1706c = {-16842910};

    /* renamed from: d  reason: collision with root package name */
    static final int[] f1707d = {16842908};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f1708e = {16843518};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f1709f = {16842919};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f1710g = {16842912};

    /* renamed from: h  reason: collision with root package name */
    static final int[] f1711h = {16842913};

    /* renamed from: i  reason: collision with root package name */
    static final int[] f1712i = {-16842919, -16842908};

    /* renamed from: j  reason: collision with root package name */
    static final int[] f1713j = new int[0];

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f1714k = new int[1];

    private z0() {
    }

    public static void a(@NonNull View view, @NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a.m.AppCompatTheme);
        try {
            if (!obtainStyledAttributes.hasValue(a.m.AppCompatTheme_windowActionBar)) {
                Log.e(f1704a, "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static ColorStateList b(int i10, int i11) {
        return new ColorStateList(new int[][]{f1706c, f1713j}, new int[]{i11, i10});
    }

    public static int c(@NonNull Context context, int i10) {
        ColorStateList f10 = f(context, i10);
        if (f10 != null && f10.isStateful()) {
            return f10.getColorForState(f1706c, f10.getDefaultColor());
        }
        TypedValue g10 = g();
        context.getTheme().resolveAttribute(16842803, g10, true);
        return e(context, i10, g10.getFloat());
    }

    public static int d(@NonNull Context context, int i10) {
        int[] iArr = f1714k;
        iArr[0] = i10;
        e1 F = e1.F(context, (AttributeSet) null, iArr);
        try {
            return F.c(0, 0);
        } finally {
            F.I();
        }
    }

    static int e(@NonNull Context context, int i10, float f10) {
        int d10 = d(context, i10);
        return q1.B(d10, Math.round(((float) Color.alpha(d10)) * f10));
    }

    @Nullable
    public static ColorStateList f(@NonNull Context context, int i10) {
        int[] iArr = f1714k;
        iArr[0] = i10;
        e1 F = e1.F(context, (AttributeSet) null, iArr);
        try {
            return F.d(0);
        } finally {
            F.I();
        }
    }

    private static TypedValue g() {
        ThreadLocal<TypedValue> threadLocal = f1705b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
