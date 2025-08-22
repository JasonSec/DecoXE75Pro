package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import java.util.List;

final class c extends b0 {

    /* renamed from: a  reason: collision with root package name */
    private final List<z> f4744a;

    c(List<z> list) {
        if (list != null) {
            this.f4744a = list;
            return;
        }
        throw new NullPointerException("Null surfaces");
    }

    @NonNull
    public List<z> b() {
        return this.f4744a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            return this.f4744a.equals(((b0) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f4744a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "SurfaceEdge{surfaces=" + this.f4744a + "}";
    }
}
