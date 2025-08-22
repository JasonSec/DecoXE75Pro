package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.g2;

final class j extends g2.a {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f4262a;

    j(Throwable th2) {
        if (th2 != null) {
            this.f4262a = th2;
            return;
        }
        throw new NullPointerException("Null error");
    }

    @NonNull
    public Throwable a() {
        return this.f4262a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g2.a) {
            return this.f4262a.equals(((g2.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f4262a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f4262a + "}";
    }
}
