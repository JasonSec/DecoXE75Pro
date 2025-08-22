package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final Method f103740a;

    /* renamed from: b  reason: collision with root package name */
    private final List<?> f103741b;

    i(Method method, List<?> list) {
        this.f103740a = method;
        this.f103741b = Collections.unmodifiableList(list);
    }

    public static i c(Method method, List<?> list) {
        v.b(method, "method == null");
        v.b(list, "arguments == null");
        return new i(method, new ArrayList(list));
    }

    public List<?> a() {
        return this.f103741b;
    }

    public Method b() {
        return this.f103740a;
    }

    public String toString() {
        return String.format("%s.%s() %s", new Object[]{this.f103740a.getDeclaringClass().getName(), this.f103740a.getName(), this.f103741b});
    }
}
