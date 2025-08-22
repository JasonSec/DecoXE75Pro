package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class q2 {

    /* renamed from: c  reason: collision with root package name */
    private static final q2 f10737c = new q2();

    /* renamed from: a  reason: collision with root package name */
    private final x2 f10738a = new r1();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<Class<?>, w2<?>> f10739b = new ConcurrentHashMap();

    private q2() {
    }

    public static q2 a() {
        return f10737c;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        int i10 = 0;
        for (w2 next : this.f10739b.values()) {
            if (next instanceof b2) {
                i10 += ((b2) next).v();
            }
        }
        return i10;
    }

    public <T> boolean c(T t10) {
        return j(t10).c(t10);
    }

    public <T> void d(T t10) {
        j(t10).b(t10);
    }

    public <T> void e(T t10, v2 v2Var) throws IOException {
        f(t10, v2Var, o0.d());
    }

    public <T> void f(T t10, v2 v2Var, o0 o0Var) throws IOException {
        j(t10).f(t10, v2Var, o0Var);
    }

    public w2<?> g(Class<?> cls, w2<?> w2Var) {
        h1.e(cls, "messageType");
        h1.e(w2Var, "schema");
        return this.f10739b.putIfAbsent(cls, w2Var);
    }

    public w2<?> h(Class<?> cls, w2<?> w2Var) {
        h1.e(cls, "messageType");
        h1.e(w2Var, "schema");
        return this.f10739b.put(cls, w2Var);
    }

    public <T> w2<T> i(Class<T> cls) {
        h1.e(cls, "messageType");
        w2<T> w2Var = this.f10739b.get(cls);
        if (w2Var != null) {
            return w2Var;
        }
        w2<T> a10 = this.f10738a.a(cls);
        w2<?> g10 = g(cls, a10);
        return g10 != null ? g10 : a10;
    }

    public <T> w2<T> j(T t10) {
        return i(t10.getClass());
    }

    public <T> void k(T t10, Writer writer) throws IOException {
        j(t10).g(t10, writer);
    }
}
