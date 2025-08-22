package skin.support.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.graphics.q1;
import java.lang.reflect.Field;
import org.xmlpull.v1.XmlPullParserException;
import skin.support.widget.m;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static Field f103971a;

    /* renamed from: b  reason: collision with root package name */
    private static Field f103972b;

    /* renamed from: c  reason: collision with root package name */
    private static Field f103973c;

    /* renamed from: d  reason: collision with root package name */
    private static Field f103974d;

    private g() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0061, code lost:
        if (r2.equals("gradient") == false) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00bc A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.drawable.Drawable a(int r7, android.content.Context r8, org.xmlpull.v1.XmlPullParser r9, android.util.AttributeSet r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            if (r7 == 0) goto L_0x000d
            android.graphics.drawable.Drawable r7 = e.a.b(r8, r7)
            boolean r0 = r7 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L_0x000d
            android.graphics.drawable.GradientDrawable r7 = (android.graphics.drawable.GradientDrawable) r7
            goto L_0x000e
        L_0x000d:
            r7 = 0
        L_0x000e:
            if (r7 != 0) goto L_0x0015
            android.graphics.drawable.GradientDrawable r7 = new android.graphics.drawable.GradientDrawable
            r7.<init>()
        L_0x0015:
            d(r8, r10, r7)
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
        L_0x001e:
            int r2 = r9.next()
            if (r2 == r1) goto L_0x00bc
            int r3 = r9.getDepth()
            r4 = 3
            if (r3 >= r0) goto L_0x002d
            if (r2 == r4) goto L_0x00bc
        L_0x002d:
            r5 = 2
            if (r2 == r5) goto L_0x0031
            goto L_0x001e
        L_0x0031:
            if (r3 <= r0) goto L_0x0034
            goto L_0x001e
        L_0x0034:
            java.lang.String r2 = r9.getName()
            r2.hashCode()
            int r3 = r2.hashCode()
            r6 = -1
            switch(r3) {
                case -891980232: goto L_0x007a;
                case -806339567: goto L_0x006f;
                case 3530753: goto L_0x0064;
                case 89650992: goto L_0x005b;
                case 109618859: goto L_0x0050;
                case 955046078: goto L_0x0045;
                default: goto L_0x0043;
            }
        L_0x0043:
            r4 = r6
            goto L_0x0084
        L_0x0045:
            java.lang.String r3 = "corners"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x004e
            goto L_0x0043
        L_0x004e:
            r4 = 5
            goto L_0x0084
        L_0x0050:
            java.lang.String r3 = "solid"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0059
            goto L_0x0043
        L_0x0059:
            r4 = 4
            goto L_0x0084
        L_0x005b:
            java.lang.String r3 = "gradient"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0084
            goto L_0x0043
        L_0x0064:
            java.lang.String r3 = "size"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x006d
            goto L_0x0043
        L_0x006d:
            r4 = r5
            goto L_0x0084
        L_0x006f:
            java.lang.String r3 = "padding"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0078
            goto L_0x0043
        L_0x0078:
            r4 = r1
            goto L_0x0084
        L_0x007a:
            java.lang.String r3 = "stroke"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0083
            goto L_0x0043
        L_0x0083:
            r4 = 0
        L_0x0084:
            switch(r4) {
                case 0: goto L_0x00b7;
                case 1: goto L_0x00b2;
                case 2: goto L_0x00ad;
                case 3: goto L_0x00a8;
                case 4: goto L_0x00a3;
                case 5: goto L_0x009e;
                default: goto L_0x0087;
            }
        L_0x0087:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Bad element under <shape>: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "drawable"
            android.util.Log.w(r3, r2)
            goto L_0x001e
        L_0x009e:
            e(r8, r10, r7)
            goto L_0x001e
        L_0x00a3:
            j(r8, r10, r7)
            goto L_0x001e
        L_0x00a8:
            f(r8, r10, r7)
            goto L_0x001e
        L_0x00ad:
            i(r8, r10, r7)
            goto L_0x001e
        L_0x00b2:
            h(r8, r10, r7)
            goto L_0x001e
        L_0x00b7:
            m(r8, r10, r7)
            goto L_0x001e
        L_0x00bc:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.g.a(int, android.content.Context, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet):android.graphics.drawable.Drawable");
    }

    private static int b(int i10, float f10) {
        return f10 != 1.0f ? q1.B(i10, Math.round(((float) Color.alpha(i10)) * f10)) : i10;
    }

    private static float c(Context context, AttributeSet attributeSet, int i10) {
        float f10;
        boolean z10 = true;
        m D = m.D(context, attributeSet, new int[]{i10});
        TypedValue F = D.F(0);
        if (F != null) {
            if (F.type != 6) {
                z10 = false;
            }
            f10 = z10 ? F.getFraction(1.0f, 1.0f) : F.getFloat();
        } else {
            f10 = 0.5f;
        }
        D.G();
        return f10;
    }

    private static void d(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        int b10 = c.b(context, attributeSet, 16843162, 0);
        boolean a10 = c.a(context, attributeSet, 16843036, false);
        boolean a11 = c.a(context, attributeSet, 16843167, true);
        gradientDrawable.setShape(b10);
        gradientDrawable.setDither(a10);
        gradientDrawable.setUseLevel(a11);
    }

    private static void e(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        int h10 = c.h(context, attributeSet, 16843176);
        int i10 = c.i(context, attributeSet, 16843177, h10);
        int i11 = c.i(context, attributeSet, 16843178, h10);
        int i12 = c.i(context, attributeSet, 16843179, h10);
        int i13 = c.i(context, attributeSet, 16843180, h10);
        gradientDrawable.setCornerRadius((float) h10);
        if (i10 != h10 || i11 != h10 || i12 != h10 || i13 != h10) {
            float f10 = (float) i10;
            float f11 = (float) i11;
            float f12 = (float) i13;
            float f13 = (float) i12;
            gradientDrawable.setCornerRadii(new float[]{f10, f10, f11, f11, f12, f12, f13, f13});
        }
    }

    private static void f(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) throws XmlPullParserException {
        float c10 = c(context, attributeSet, 16843170);
        float c11 = c(context, attributeSet, 16843171);
        gradientDrawable.setGradientCenter(c10, c11);
        gradientDrawable.setUseLevel(c.a(context, attributeSet, 16843167, false));
        int m10 = c.m(context, attributeSet, 16843169, 0);
        gradientDrawable.setGradientType(m10);
        int b10 = c.b(context, attributeSet, 16843165, 0);
        int b11 = c.b(context, attributeSet, 16843275, 0);
        int b12 = c.b(context, attributeSet, 16843166, 0);
        if (c.l(context, attributeSet, 16843275)) {
            gradientDrawable.setColors(new int[]{b10, b11, b12});
            float[] fArr = new float[3];
            fArr[0] = 0.0f;
            if (c10 == 0.5f) {
                c10 = c11;
            }
            fArr[1] = c10;
            fArr[2] = 1.0f;
            l(gradientDrawable, fArr);
        } else {
            gradientDrawable.setColors(new int[]{b10, b12});
        }
        if (m10 == 0) {
            int k10 = ((int) c.k(context, attributeSet, 16843168, 0.0f)) % 360;
            if (k10 % 45 == 0) {
                k(gradientDrawable, k10);
                return;
            }
            throw new XmlPullParserException("<gradient> tag requires 'angle' attribute to be a multiple of 45");
        }
        g(context, attributeSet, gradientDrawable, m10);
    }

    private static void g(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable, int i10) throws XmlPullParserException {
        boolean z10 = true;
        m D = m.D(context, attributeSet, new int[]{16843172});
        TypedValue F = D.F(0);
        D.G();
        if (F != null) {
            if (F.type != 6) {
                z10 = false;
            }
            gradientDrawable.setGradientRadius(z10 ? F.getFraction(1.0f, 1.0f) : F.getFloat());
        } else if (i10 == 1) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
    }

    @SuppressLint({"DiscouragedPrivateApi", "PrivateApi"})
    private static void h(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        int f10 = c.f(context, attributeSet, 16843181);
        int f11 = c.f(context, attributeSet, 16843182);
        int f12 = c.f(context, attributeSet, 16843183);
        int f13 = c.f(context, attributeSet, 16843184);
        if (f10 != 0 || f11 != 0 || f12 != 0 || f13 != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                gradientDrawable.setPadding(f10, f11, f12, f13);
                return;
            }
            Rect rect = new Rect();
            rect.set(f10, f11, f12, f13);
            try {
                if (f103971a == null) {
                    Field declaredField = GradientDrawable.class.getDeclaredField("mPadding");
                    f103971a = declaredField;
                    declaredField.setAccessible(true);
                }
                f103971a.set(gradientDrawable, rect);
                if (f103972b == null) {
                    Field declaredField2 = Class.forName("android.graphics.drawable.GradientDrawable$GradientState").getDeclaredField("mPadding");
                    f103972b = declaredField2;
                    declaredField2.setAccessible(true);
                }
                f103972b.set(gradientDrawable.getConstantState(), rect);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                e10.printStackTrace();
            }
        }
    }

    private static void i(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        gradientDrawable.setSize(c.h(context, attributeSet, 16843097), c.h(context, attributeSet, 16843093));
    }

    private static void j(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        gradientDrawable.setColor(b(c.b(context, attributeSet, 16843173, 0), c.k(context, attributeSet, 16843551, 1.0f)));
    }

    @SuppressLint({"DiscouragedPrivateApi", "PrivateApi"})
    static void k(GradientDrawable gradientDrawable, int i10) {
        GradientDrawable.Orientation orientation;
        if (Build.VERSION.SDK_INT <= 30) {
            try {
                if (f103974d == null) {
                    Field declaredField = Class.forName("android.graphics.drawable.GradientDrawable$GradientState").getDeclaredField("mAngle");
                    f103974d = declaredField;
                    declaredField.setAccessible(true);
                }
                f103974d.set(gradientDrawable.getConstantState(), Integer.valueOf(i10));
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                e10.printStackTrace();
            }
        }
        if (i10 == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (i10 == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (i10 == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (i10 == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (i10 == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (i10 == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (i10 == 270) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if (i10 == 315) {
            orientation = GradientDrawable.Orientation.TL_BR;
        } else {
            return;
        }
        gradientDrawable.setOrientation(orientation);
    }

    @SuppressLint({"DiscouragedPrivateApi", "PrivateApi"})
    static void l(GradientDrawable gradientDrawable, float... fArr) {
        try {
            if (f103973c == null) {
                Field declaredField = Class.forName("android.graphics.drawable.GradientDrawable$GradientState").getDeclaredField("mPositions");
                f103973c = declaredField;
                declaredField.setAccessible(true);
            }
            f103973c.set(gradientDrawable.getConstantState(), fArr);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }

    private static void m(Context context, AttributeSet attributeSet, GradientDrawable gradientDrawable) {
        float k10 = c.k(context, attributeSet, 16843551, 1.0f);
        int b10 = c.b(context, attributeSet, 16843173, 0);
        int h10 = c.h(context, attributeSet, 16843097);
        float d10 = c.d(context, attributeSet, 16843174);
        if (d10 != 0.0f) {
            gradientDrawable.setStroke(h10, b(b10, k10), d10, c.d(context, attributeSet, 16843175));
            return;
        }
        gradientDrawable.setStroke(h10, b(b10, k10));
    }
}
