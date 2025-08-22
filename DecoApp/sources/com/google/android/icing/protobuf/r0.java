package com.google.android.icing.protobuf;

final class r0 {

    /* renamed from: a  reason: collision with root package name */
    private static final p0<?> f15869a = new q0();

    /* renamed from: b  reason: collision with root package name */
    private static final p0<?> f15870b = c();

    r0() {
    }

    static p0<?> a() {
        p0<?> p0Var = f15870b;
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p0<?> b() {
        return f15869a;
    }

    private static p0<?> c() {
        try {
            return (p0) Class.forName("com.google.android.icing.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
