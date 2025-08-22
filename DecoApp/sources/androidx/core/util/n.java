package androidx.core.util;

import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class n<F, S> {

    /* renamed from: a  reason: collision with root package name */
    public final F f9452a;

    /* renamed from: b  reason: collision with root package name */
    public final S f9453b;

    public n(F f10, S s10) {
        this.f9452a = f10;
        this.f9453b = s10;
    }

    @NonNull
    public static <A, B> n<A, B> a(A a10, B b10) {
        return new n<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return m.a(nVar.f9452a, this.f9452a) && m.a(nVar.f9453b, this.f9453b);
    }

    public int hashCode() {
        F f10 = this.f9452a;
        int i10 = 0;
        int hashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f9453b;
        if (s10 != null) {
            i10 = s10.hashCode();
        }
        return hashCode ^ i10;
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.f9452a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f9453b + "}";
    }
}
