package com.google.android.icing.protobuf;

final class k2 {

    /* renamed from: a  reason: collision with root package name */
    private static final i2 f15784a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final i2 f15785b = new j2();

    k2() {
    }

    static i2 a() {
        return f15784a;
    }

    static i2 b() {
        return f15785b;
    }

    private static i2 c() {
        try {
            return (i2) Class.forName("com.google.android.icing.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
