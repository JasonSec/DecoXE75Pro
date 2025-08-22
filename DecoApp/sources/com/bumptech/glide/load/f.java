package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.bumptech.glide.util.b;
import java.security.MessageDigest;

public final class f implements c {

    /* renamed from: c  reason: collision with root package name */
    private final a<e<?>, Object> f19103c = new b();

    private static <T> void g(@NonNull e<T> eVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        eVar.h(obj, messageDigest);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f19103c.size(); i10++) {
            g(this.f19103c.l(i10), this.f19103c.p(i10), messageDigest);
        }
    }

    @Nullable
    public <T> T c(@NonNull e<T> eVar) {
        return this.f19103c.containsKey(eVar) ? this.f19103c.get(eVar) : eVar.d();
    }

    public void d(@NonNull f fVar) {
        this.f19103c.m(fVar.f19103c);
    }

    public f e(@NonNull e<?> eVar) {
        this.f19103c.remove(eVar);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f19103c.equals(((f) obj).f19103c);
        }
        return false;
    }

    @NonNull
    public <T> f f(@NonNull e<T> eVar, @NonNull T t10) {
        this.f19103c.put(eVar, t10);
        return this;
    }

    public int hashCode() {
        return this.f19103c.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f19103c + '}';
    }
}
