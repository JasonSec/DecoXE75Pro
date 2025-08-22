package io.reactivex.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.functions.a;
import java.util.concurrent.TimeUnit;

public final class d<T> {

    /* renamed from: a  reason: collision with root package name */
    final T f90515a;

    /* renamed from: b  reason: collision with root package name */
    final long f90516b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f90517c;

    public d(@NonNull T t10, long j10, @NonNull TimeUnit timeUnit) {
        this.f90515a = t10;
        this.f90516b = j10;
        this.f90517c = (TimeUnit) a.g(timeUnit, "unit is null");
    }

    public long a() {
        return this.f90516b;
    }

    public long b(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.f90516b, this.f90517c);
    }

    @NonNull
    public TimeUnit c() {
        return this.f90517c;
    }

    @NonNull
    public T d() {
        return this.f90515a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a.c(this.f90515a, dVar.f90515a) && this.f90516b == dVar.f90516b && a.c(this.f90517c, dVar.f90517c);
    }

    public int hashCode() {
        T t10 = this.f90515a;
        int hashCode = t10 != null ? t10.hashCode() : 0;
        long j10 = this.f90516b;
        return (((hashCode * 31) + ((int) (j10 ^ (j10 >>> 31)))) * 31) + this.f90517c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f90516b + ", unit=" + this.f90517c + ", value=" + this.f90515a + "]";
    }
}
