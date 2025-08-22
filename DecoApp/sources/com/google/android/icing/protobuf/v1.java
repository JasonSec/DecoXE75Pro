package com.google.android.icing.protobuf;

final class v1 {

    /* renamed from: a  reason: collision with root package name */
    private static final t1 f15926a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final t1 f15927b = new u1();

    v1() {
    }

    static t1 a() {
        return f15926a;
    }

    static t1 b() {
        return f15927b;
    }

    private static t1 c() {
        try {
            return (t1) Class.forName("com.google.android.icing.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
