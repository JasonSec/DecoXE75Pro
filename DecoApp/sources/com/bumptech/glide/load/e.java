package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;

public final class e<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final b<Object> f18698e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final T f18699a;

    /* renamed from: b  reason: collision with root package name */
    private final b<T> f18700b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18701c;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f18702d;

    class a implements b<Object> {
        a() {
        }

        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t10, @NonNull MessageDigest messageDigest);
    }

    private e(@NonNull String str, @Nullable T t10, @NonNull b<T> bVar) {
        this.f18701c = m.b(str);
        this.f18699a = t10;
        this.f18700b = (b) m.d(bVar);
    }

    @NonNull
    public static <T> e<T> a(@NonNull String str, @NonNull b<T> bVar) {
        return new e<>(str, (Object) null, bVar);
    }

    @NonNull
    public static <T> e<T> b(@NonNull String str, @Nullable T t10, @NonNull b<T> bVar) {
        return new e<>(str, t10, bVar);
    }

    @NonNull
    private static <T> b<T> c() {
        return f18698e;
    }

    @NonNull
    private byte[] e() {
        if (this.f18702d == null) {
            this.f18702d = this.f18701c.getBytes(c.f18634b);
        }
        return this.f18702d;
    }

    @NonNull
    public static <T> e<T> f(@NonNull String str) {
        return new e<>(str, (Object) null, c());
    }

    @NonNull
    public static <T> e<T> g(@NonNull String str, @NonNull T t10) {
        return new e<>(str, t10, c());
    }

    @Nullable
    public T d() {
        return this.f18699a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f18701c.equals(((e) obj).f18701c);
        }
        return false;
    }

    public void h(@NonNull T t10, @NonNull MessageDigest messageDigest) {
        this.f18700b.a(e(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f18701c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f18701c + '\'' + '}';
    }
}
