package androidx.datastore.preferences.protobuf;

final class r0 {

    /* renamed from: a  reason: collision with root package name */
    private static final p0<?> f10742a = new q0();

    /* renamed from: b  reason: collision with root package name */
    private static final p0<?> f10743b = c();

    r0() {
    }

    static p0<?> a() {
        p0<?> p0Var = f10743b;
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p0<?> b() {
        return f10742a;
    }

    private static p0<?> c() {
        try {
            return (p0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
