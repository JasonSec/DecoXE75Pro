package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;

final class e<T> extends Config.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f4205a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<T> f4206b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f4207c;

    e(String str, Class<T> cls, @Nullable Object obj) {
        if (str != null) {
            this.f4205a = str;
            if (cls != null) {
                this.f4206b = cls;
                this.f4207c = obj;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    @NonNull
    public String c() {
        return this.f4205a;
    }

    @Nullable
    public Object d() {
        return this.f4207c;
    }

    @NonNull
    public Class<T> e() {
        return this.f4206b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config.a)) {
            return false;
        }
        Config.a aVar = (Config.a) obj;
        if (this.f4205a.equals(aVar.c()) && this.f4206b.equals(aVar.e())) {
            Object obj2 = this.f4207c;
            Object d10 = aVar.d();
            if (obj2 == null) {
                if (d10 == null) {
                    return true;
                }
            } else if (obj2.equals(d10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.f4205a.hashCode() ^ 1000003) * 1000003) ^ this.f4206b.hashCode()) * 1000003;
        Object obj = this.f4207c;
        return hashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f4205a + ", valueClass=" + this.f4206b + ", token=" + this.f4207c + "}";
    }
}
