package androidx.datastore.preferences.protobuf;

final class v1 {

    /* renamed from: a  reason: collision with root package name */
    private static final t1 f10799a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final t1 f10800b = new u1();

    v1() {
    }

    static t1 a() {
        return f10799a;
    }

    static t1 b() {
        return f10800b;
    }

    private static t1 c() {
        try {
            return (t1) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
