package com.google.android.icing.protobuf;

final class n0 {

    /* renamed from: a  reason: collision with root package name */
    static final String f15840a = "com.google.android.icing.protobuf.ExtensionRegistry";

    /* renamed from: b  reason: collision with root package name */
    static final Class<?> f15841b = e();

    n0() {
    }

    public static o0 a() {
        if (f15841b != null) {
            try {
                return c("newInstance");
            } catch (Exception unused) {
            }
        }
        return new o0();
    }

    public static o0 b() {
        if (f15841b != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return o0.f15852g;
    }

    private static final o0 c(String str) throws Exception {
        return (o0) f15841b.getDeclaredMethod(str, new Class[0]).invoke((Object) null, new Object[0]);
    }

    static boolean d(o0 o0Var) {
        Class<?> cls = f15841b;
        return cls != null && cls.isAssignableFrom(o0Var.getClass());
    }

    static Class<?> e() {
        try {
            return Class.forName(f15840a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
