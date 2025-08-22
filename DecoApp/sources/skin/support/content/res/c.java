package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.w0;
import skin.support.widget.m;

public final class c {
    private c() {
    }

    static boolean a(Context context, AttributeSet attributeSet, int i10, boolean z10) {
        m q10 = q(context, attributeSet, new int[]{i10});
        boolean a10 = q10.a(0, z10);
        q10.G();
        return a10;
    }

    static int b(Context context, AttributeSet attributeSet, int i10, int i11) {
        int i12;
        m q10 = q(context, attributeSet, new int[]{i10});
        int s10 = q10.s(0, 0);
        if (s10 == 0) {
            i12 = q10.c(0, i11);
        } else {
            ColorStateList f10 = e.f(context, s10);
            i12 = f10 == null ? e.e(context, s10) : f10.getDefaultColor();
        }
        q10.G();
        return i12;
    }

    static ColorFilter c(Context context, AttributeSet attributeSet, int i10, int i11) {
        int b10 = b(context, attributeSet, i10, 0);
        if (b10 == 0) {
            return null;
        }
        return new PorterDuffColorFilter(b10, p(context, attributeSet, i11));
    }

    static float d(Context context, AttributeSet attributeSet, int i10) {
        return e(context, attributeSet, i10, 0);
    }

    static float e(Context context, AttributeSet attributeSet, int i10, int i11) {
        m q10 = q(context, attributeSet, new int[]{i10});
        float e10 = q10.e(0, (float) i11);
        q10.G();
        return e10;
    }

    static int f(Context context, AttributeSet attributeSet, int i10) {
        return g(context, attributeSet, i10, 0);
    }

    static int g(Context context, AttributeSet attributeSet, int i10, int i11) {
        m q10 = q(context, attributeSet, new int[]{i10});
        int f10 = q10.f(0, i11);
        q10.G();
        return f10;
    }

    static int h(Context context, AttributeSet attributeSet, int i10) {
        return i(context, attributeSet, i10, 0);
    }

    static int i(Context context, AttributeSet attributeSet, int i10, int i11) {
        m q10 = q(context, attributeSet, new int[]{i10});
        int g10 = q10.g(0, i11);
        q10.G();
        return g10;
    }

    static Drawable j(Context context, AttributeSet attributeSet, int i10) {
        Drawable drawable;
        m q10 = q(context, attributeSet, new int[]{i10});
        int s10 = q10.s(0, 0);
        if (s10 != 0) {
            drawable = w0.c().g(context, s10);
            if (drawable == null) {
                drawable = q10.h(0);
            }
        } else {
            drawable = null;
        }
        q10.G();
        return drawable;
    }

    static float k(Context context, AttributeSet attributeSet, int i10, float f10) {
        m q10 = q(context, attributeSet, new int[]{i10});
        float i11 = q10.i(0, f10);
        q10.G();
        return i11;
    }

    static boolean l(Context context, AttributeSet attributeSet, int i10) {
        m q10 = q(context, attributeSet, new int[]{i10});
        boolean A = q10.A(0);
        q10.G();
        return A;
    }

    static int m(Context context, AttributeSet attributeSet, int i10, int i11) {
        m q10 = q(context, attributeSet, new int[]{i10});
        int m10 = q10.m(0, i11);
        q10.G();
        return m10;
    }

    static int n(Context context, AttributeSet attributeSet, int i10, int i11) {
        m q10 = q(context, attributeSet, new int[]{i10});
        int s10 = q10.s(0, i11);
        q10.G();
        return s10;
    }

    static ColorStateList o(Context context, AttributeSet attributeSet, int i10) {
        m q10 = q(context, attributeSet, new int[]{i10});
        if (!q10.A(0)) {
            q10.G();
            return null;
        }
        ColorStateList f10 = e.f(context, q10.s(0, 0));
        q10.G();
        return f10;
    }

    static PorterDuff.Mode p(Context context, AttributeSet attributeSet, int i10) {
        m q10 = q(context, attributeSet, new int[]{i10});
        int m10 = q10.m(0, 0);
        q10.G();
        return r(m10, PorterDuff.Mode.SRC_IN);
    }

    static m q(Context context, AttributeSet attributeSet, int[] iArr) {
        return m.D(context, attributeSet, iArr);
    }

    public static PorterDuff.Mode r(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.valueOf("ADD");
            default:
                return mode;
        }
    }
}
