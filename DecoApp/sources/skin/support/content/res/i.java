package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.graphics.q1;
import skin.support.b;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f103975a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f103976b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f103977c = {16842910};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f103978d = {16842909};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f103979e = {16842908};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f103980f = {16843518};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f103981g = {16843547};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f103982h = {16843623};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f103983i = {16843624};

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f103984j = {16843625};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f103985k = {16842919};

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f103986l = {16842912};

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f103987m = {16842913};

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f103988n = {-16842919, -16842908};

    /* renamed from: o  reason: collision with root package name */
    public static final int[] f103989o = new int[0];

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f103990p = new int[1];

    private i() {
    }

    public static int a(Context context) {
        return e(context, new int[]{b.c.colorAccent});
    }

    public static int b(Context context) {
        return e(context, new int[]{b.c.colorPrimaryDark});
    }

    public static int c(Context context) {
        return e(context, new int[]{b.c.colorPrimary});
    }

    public static int d(Context context, int i10) {
        ColorStateList i11 = i(context, i10);
        if (i11 != null && i11.isStateful()) {
            return i11.getColorForState(f103976b, i11.getDefaultColor());
        }
        TypedValue j10 = j();
        context.getTheme().resolveAttribute(16842803, j10, true);
        return h(context, i10, j10.getFloat());
    }

    static int e(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int f(Context context) {
        return e(context, new int[]{16842806});
    }

    public static int g(Context context, int i10) {
        int[] iArr = f103990p;
        iArr[0] = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return e.e(context, resourceId);
            }
            obtainStyledAttributes.recycle();
            return 0;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    static int h(Context context, int i10, float f10) {
        int g10 = g(context, i10);
        return q1.B(g10, Math.round(((float) Color.alpha(g10)) * f10));
    }

    public static ColorStateList i(Context context, int i10) {
        int[] iArr = f103990p;
        iArr[0] = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return e.f(context, resourceId);
            }
            obtainStyledAttributes.recycle();
            return null;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private static TypedValue j() {
        ThreadLocal<TypedValue> threadLocal = f103975a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static int k(Context context) {
        return e(context, new int[]{16842836});
    }
}
