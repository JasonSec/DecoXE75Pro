package retrofit2.converter.gson;

import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.c0;
import okhttp3.e0;
import retrofit2.f;
import retrofit2.t;

public final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f103703a;

    private a(Gson gson) {
        this.f103703a = gson;
    }

    public static a f() {
        return g(new Gson());
    }

    public static a g(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    public f<?, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
        return new b(this.f103703a, this.f103703a.p(com.google.gson.reflect.a.get(type)));
    }

    public f<e0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        return new c(this.f103703a, this.f103703a.p(com.google.gson.reflect.a.get(type)));
    }
}
