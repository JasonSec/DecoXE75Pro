package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

final class l2 {

    /* renamed from: a  reason: collision with root package name */
    private final int f10670a;

    /* renamed from: b  reason: collision with root package name */
    private final Field f10671b;

    /* renamed from: c  reason: collision with root package name */
    private final Field f10672c;

    public l2(int i10, Field field, Field field2) {
        this.f10670a = i10;
        this.f10671b = field;
        this.f10672c = field2;
    }

    public Field a() {
        return this.f10671b;
    }

    public int b() {
        return this.f10670a;
    }

    public Field c() {
        return this.f10672c;
    }
}
