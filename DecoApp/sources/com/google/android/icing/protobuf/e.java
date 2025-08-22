package com.google.android.icing.protobuf;

final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f15721a = a("libcore.io.Memory");

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f15722b = (a("org.robolectric.Robolectric") != null);

    e() {
    }

    private static <T> Class<T> a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f15721a;
    }

    static boolean c() {
        return f15721a != null && !f15722b;
    }
}
