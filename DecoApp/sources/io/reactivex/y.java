package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.NotificationLite;

public final class y<T> {

    /* renamed from: b  reason: collision with root package name */
    static final y<Object> f90602b = new y<>((Object) null);

    /* renamed from: a  reason: collision with root package name */
    final Object f90603a;

    private y(Object obj) {
        this.f90603a = obj;
    }

    @NonNull
    public static <T> y<T> a() {
        return f90602b;
    }

    @NonNull
    public static <T> y<T> b(@NonNull Throwable th2) {
        a.g(th2, "error is null");
        return new y<>(NotificationLite.error(th2));
    }

    @NonNull
    public static <T> y<T> c(@NonNull T t10) {
        a.g(t10, "value is null");
        return new y<>(t10);
    }

    @Nullable
    public Throwable d() {
        Object obj = this.f90603a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Nullable
    public T e() {
        Object obj = this.f90603a;
        if (obj == null || NotificationLite.isError(obj)) {
            return null;
        }
        return this.f90603a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof y) {
            return a.c(this.f90603a, ((y) obj).f90603a);
        }
        return false;
    }

    public boolean f() {
        return this.f90603a == null;
    }

    public boolean g() {
        return NotificationLite.isError(this.f90603a);
    }

    public boolean h() {
        Object obj = this.f90603a;
        return obj != null && !NotificationLite.isError(obj);
    }

    public int hashCode() {
        Object obj = this.f90603a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f90603a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.f90603a + "]";
    }
}
