package hq;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Method;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98762a = "SkinCompatUtils";

    /* renamed from: b  reason: collision with root package name */
    private static Class<?> f98763b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f98764c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f98765d;

    /* renamed from: e  reason: collision with root package name */
    private static Class<?> f98766e;

    /* renamed from: f  reason: collision with root package name */
    private static Method f98767f;

    /* renamed from: g  reason: collision with root package name */
    private static Method f98768g;

    /* renamed from: h  reason: collision with root package name */
    private static Class<?> f98769h;

    /* renamed from: i  reason: collision with root package name */
    private static Method f98770i;

    /* renamed from: j  reason: collision with root package name */
    private static Method f98771j;

    static {
        try {
            f98766e = Class.forName("android.support.v4.graphics.drawable.WrappedDrawable");
        } catch (ClassNotFoundException unused) {
            if (d.f98779a) {
                d.c(f98762a, "hasV4WrappedDrawable = false");
            }
        }
        try {
            f98763b = Class.forName("android.support.v4.graphics.drawable.DrawableWrapper");
        } catch (ClassNotFoundException unused2) {
            if (d.f98779a) {
                d.c(f98762a, "hasV4DrawableWrapper = false");
            }
        }
        try {
            f98769h = Class.forName("android.support.v7.graphics.drawable.DrawableWrapper");
        } catch (ClassNotFoundException unused3) {
            if (d.f98779a) {
                d.c(f98762a, "hasV7DrawableWrapper = false");
            }
        }
    }

    public static Drawable a(Drawable drawable) {
        Class<?> cls = f98763b;
        if (cls != null) {
            if (f98764c == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f98764c = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98764c;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV4DrawableWrapperWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
        return drawable;
    }

    public static Drawable b(Drawable drawable) {
        Class<?> cls = f98766e;
        if (cls != null) {
            if (f98767f == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f98767f = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98767f;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV4WrappedDrawableWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
        return drawable;
    }

    public static Drawable c(Drawable drawable) {
        Class<?> cls = f98769h;
        if (cls != null) {
            if (f98770i == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f98770i = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV7DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98770i;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "getV7DrawableWrapperWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
        return drawable;
    }

    public static boolean d() {
        return f98763b != null;
    }

    public static boolean e() {
        return f98766e != null;
    }

    public static boolean f() {
        return f98769h != null;
    }

    public static boolean g(Drawable drawable) {
        Class<?> cls = f98763b;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static boolean h(Drawable drawable) {
        Class<?> cls = f98766e;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static boolean i(Drawable drawable) {
        Class<?> cls = f98769h;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static void j(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f98763b;
        if (cls != null) {
            if (f98765d == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("setWrappedDrawable", new Class[]{Drawable.class});
                    f98765d = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98765d;
            if (method != null) {
                try {
                    method.invoke(drawable, new Object[]{drawable2});
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV4DrawableWrapperWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
    }

    public static void k(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f98766e;
        if (cls != null) {
            if (f98768g == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("setWrappedDrawable", new Class[]{Drawable.class});
                    f98768g = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98768g;
            if (method != null) {
                try {
                    method.invoke(drawable, new Object[]{drawable2});
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV4WrappedDrawableWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
    }

    public static void l(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f98769h;
        if (cls != null) {
            if (f98771j == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("setWrappedDrawable", new Class[]{Drawable.class});
                    f98771j = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV7DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f98771j;
            if (method != null) {
                try {
                    method.invoke(drawable, new Object[]{drawable2});
                } catch (Exception e10) {
                    if (d.f98779a) {
                        d.c(f98762a, "setV7DrawableWrapperWrappedDrawable invoke error: " + e10);
                    }
                }
            }
        }
    }
}
