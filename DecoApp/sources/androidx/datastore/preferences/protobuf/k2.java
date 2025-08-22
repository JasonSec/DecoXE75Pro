package androidx.datastore.preferences.protobuf;

final class k2 {

    /* renamed from: a  reason: collision with root package name */
    private static final i2 f10657a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final i2 f10658b = new j2();

    k2() {
    }

    static i2 a() {
        return f10657a;
    }

    static i2 b() {
        return f10658b;
    }

    private static i2 c() {
        try {
            return (i2) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
