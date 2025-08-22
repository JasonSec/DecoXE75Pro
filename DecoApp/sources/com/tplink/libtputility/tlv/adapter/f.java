package com.tplink.libtputility.tlv.adapter;

import java.lang.reflect.Type;

public class f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<? super T> f57288a;

    /* renamed from: b  reason: collision with root package name */
    private final int f57289b;

    /* renamed from: c  reason: collision with root package name */
    private final Type[] f57290c;

    public f(Class cls, Type type) {
        this.f57288a = cls;
        this.f57290c = g.f(type);
        this.f57289b = cls.hashCode();
    }

    public f(Type type) {
        this.f57288a = g.d(type);
        this.f57290c = g.f(type);
        this.f57289b = type.hashCode();
    }

    public Class<? super T> a() {
        return this.f57288a;
    }

    public Type[] b() {
        return this.f57290c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && g.b(this, (f) obj);
    }

    public int hashCode() {
        return this.f57289b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TypeToken");
        sb2.append("\n");
        sb2.append("rawType:");
        sb2.append(this.f57288a.toString());
        sb2.append("\n");
        Type[] typeArr = this.f57290c;
        if (typeArr != null) {
            for (Type obj : typeArr) {
                sb2.append("typeArgs:");
                sb2.append(obj.toString());
                sb2.append("\t");
            }
        }
        return sb2.toString();
    }
}
