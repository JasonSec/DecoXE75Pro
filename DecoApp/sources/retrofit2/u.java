package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

abstract class u<T> {
    u() {
    }

    static <T> u<T> b(t tVar, Method method) {
        r b10 = r.b(tVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (v.k(genericReturnType)) {
            throw v.n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        } else if (genericReturnType != Void.TYPE) {
            return h.f(tVar, method, b10);
        } else {
            throw v.n(method, "Service methods cannot return void.", new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract T a(Object[] objArr);
}
