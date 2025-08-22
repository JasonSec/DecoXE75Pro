package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f19844a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f19845b;

    /* renamed from: c  reason: collision with root package name */
    private Class<?> f19846c;

    public l() {
    }

    public l(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        a(cls, cls2);
    }

    public l(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        b(cls, cls2, cls3);
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        b(cls, cls2, (Class<?>) null);
    }

    public void b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f19844a = cls;
        this.f19845b = cls2;
        this.f19846c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f19844a.equals(lVar.f19844a) && this.f19845b.equals(lVar.f19845b) && n.d(this.f19846c, lVar.f19846c);
    }

    public int hashCode() {
        int hashCode = ((this.f19844a.hashCode() * 31) + this.f19845b.hashCode()) * 31;
        Class<?> cls = this.f19846c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f19844a + ", second=" + this.f19845b + '}';
    }
}
