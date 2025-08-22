package retrofit2.adapter.rxjava2;

import io.reactivex.a;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.q;
import io.reactivex.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.c;
import retrofit2.s;
import retrofit2.t;

public final class g extends c.a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final h0 f103701a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f103702b;

    private g(@Nullable h0 h0Var, boolean z10) {
        this.f103701a = h0Var;
        this.f103702b = z10;
    }

    public static g d() {
        return new g((h0) null, false);
    }

    public static g e() {
        return new g((h0) null, true);
    }

    public static g f(h0 h0Var) {
        if (h0Var != null) {
            return new g(h0Var, false);
        }
        throw new NullPointerException("scheduler == null");
    }

    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        boolean z10;
        boolean z11;
        Type type2;
        Class<?> c10 = c.a.c(type);
        if (c10 == a.class) {
            return new f(Void.class, this.f103701a, this.f103702b, false, true, false, false, false, true);
        }
        boolean z12 = c10 == j.class;
        boolean z13 = c10 == i0.class;
        boolean z14 = c10 == q.class;
        if (c10 != z.class && !z12 && !z13 && !z14) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z12 ? !z13 ? z14 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type b10 = c.a.b(0, (ParameterizedType) type);
        Class<?> c11 = c.a.c(b10);
        if (c11 == s.class) {
            if (b10 instanceof ParameterizedType) {
                type2 = c.a.b(0, (ParameterizedType) b10);
                z11 = false;
                z10 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (c11 != d.class) {
            type2 = b10;
            z10 = true;
            z11 = false;
        } else if (b10 instanceof ParameterizedType) {
            type2 = c.a.b(0, (ParameterizedType) b10);
            z11 = true;
            z10 = false;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        return new f(type2, this.f103701a, this.f103702b, z11, z10, z12, z13, z14, false);
    }
}
