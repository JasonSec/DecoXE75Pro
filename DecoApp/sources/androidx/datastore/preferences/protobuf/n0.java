package androidx.datastore.preferences.protobuf;

final class n0 {

    /* renamed from: a  reason: collision with root package name */
    static final String f10713a = "androidx.datastore.preferences.protobuf.ExtensionRegistry";

    /* renamed from: b  reason: collision with root package name */
    static final Class<?> f10714b = e();

    n0() {
    }

    public static o0 a() {
        if (f10714b != null) {
            try {
                return c("newInstance");
            } catch (Exception unused) {
            }
        }
        return new o0();
    }

    public static o0 b() {
        if (f10714b != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return o0.f10725g;
    }

    private static final o0 c(String str) throws Exception {
        return (o0) f10714b.getDeclaredMethod(str, new Class[0]).invoke((Object) null, new Object[0]);
    }

    static boolean d(o0 o0Var) {
        Class<?> cls = f10714b;
        return cls != null && cls.isAssignableFrom(o0Var.getClass());
    }

    static Class<?> e() {
        try {
            return Class.forName(f10713a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
