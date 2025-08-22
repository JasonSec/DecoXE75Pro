package com.google.android.datatransport;

import androidx.annotation.Nullable;

final class a<T> extends d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Integer f20901a;

    /* renamed from: b  reason: collision with root package name */
    private final T f20902b;

    /* renamed from: c  reason: collision with root package name */
    private final Priority f20903c;

    a(@Nullable Integer num, T t10, Priority priority) {
        this.f20901a = num;
        if (t10 != null) {
            this.f20902b = t10;
            if (priority != null) {
                this.f20903c = priority;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Nullable
    public Integer a() {
        return this.f20901a;
    }

    public T b() {
        return this.f20902b;
    }

    public Priority c() {
        return this.f20903c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Integer num = this.f20901a;
        if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
            if (this.f20902b.equals(dVar.b()) && this.f20903c.equals(dVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f20901a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f20902b.hashCode()) * 1000003) ^ this.f20903c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f20901a + ", payload=" + this.f20902b + ", priority=" + this.f20903c + "}";
    }
}
