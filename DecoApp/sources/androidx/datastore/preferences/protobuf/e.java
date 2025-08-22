package androidx.datastore.preferences.protobuf;

final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f10594a = a("libcore.io.Memory");

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f10595b = (a("org.robolectric.Robolectric") != null);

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
        return f10594a;
    }

    static boolean c() {
        return f10594a != null && !f10595b;
    }
}
