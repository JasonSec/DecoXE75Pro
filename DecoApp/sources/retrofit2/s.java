package retrofit2;

import javax.annotation.Nullable;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.u;
import retrofit2.j;

public final class s<T> {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f103860a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final T f103861b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final e0 f103862c;

    private s(d0 d0Var, @Nullable T t10, @Nullable e0 e0Var) {
        this.f103860a = d0Var;
        this.f103861b = t10;
        this.f103862c = e0Var;
    }

    public static <T> s<T> c(int i10, e0 e0Var) {
        v.b(e0Var, "body == null");
        if (i10 >= 400) {
            return d(e0Var, new d0.a().b(new j.c(e0Var.j(), e0Var.h())).g(i10).k("Response.error()").n(Protocol.HTTP_1_1).q(new b0.a().q("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i10);
    }

    public static <T> s<T> d(e0 e0Var, d0 d0Var) {
        v.b(e0Var, "body == null");
        v.b(d0Var, "rawResponse == null");
        if (!d0Var.y()) {
            return new s<>(d0Var, (Object) null, e0Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> s<T> j(int i10, @Nullable T t10) {
        if (i10 >= 200 && i10 < 300) {
            return m(t10, new d0.a().g(i10).k("Response.success()").n(Protocol.HTTP_1_1).q(new b0.a().q("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i10);
    }

    public static <T> s<T> k(@Nullable T t10) {
        return m(t10, new d0.a().g(200).k("OK").n(Protocol.HTTP_1_1).q(new b0.a().q("http://localhost/").b()).c());
    }

    public static <T> s<T> l(@Nullable T t10, u uVar) {
        v.b(uVar, "headers == null");
        return m(t10, new d0.a().g(200).k("OK").n(Protocol.HTTP_1_1).j(uVar).q(new b0.a().q("http://localhost/").b()).c());
    }

    public static <T> s<T> m(@Nullable T t10, d0 d0Var) {
        v.b(d0Var, "rawResponse == null");
        if (d0Var.y()) {
            return new s<>(d0Var, t10, (e0) null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    public T a() {
        return this.f103861b;
    }

    public int b() {
        return this.f103860a.h();
    }

    @Nullable
    public e0 e() {
        return this.f103862c;
    }

    public u f() {
        return this.f103860a.r();
    }

    public boolean g() {
        return this.f103860a.y();
    }

    public String h() {
        return this.f103860a.z();
    }

    public d0 i() {
        return this.f103860a;
    }

    public String toString() {
        return this.f103860a.toString();
    }
}
