package androidx.camera.core.impl;

import androidx.annotation.NonNull;

final class g extends y0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f4222a;

    g(Object obj) {
        if (obj != null) {
            this.f4222a = obj;
            return;
        }
        throw new NullPointerException("Null value");
    }

    @NonNull
    public Object b() {
        return this.f4222a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y0) {
            return this.f4222a.equals(((y0) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f4222a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f4222a + "}";
    }
}
