package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.d1;
import okhttp3.c0;
import okhttp3.e0;
import retrofit2.f;
import retrofit2.http.Streaming;

final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f103670a = true;

    /* renamed from: retrofit2.a$a  reason: collision with other inner class name */
    static final class C0732a implements f<e0, e0> {

        /* renamed from: a  reason: collision with root package name */
        static final C0732a f103671a = new C0732a();

        C0732a() {
        }

        /* renamed from: a */
        public e0 convert(e0 e0Var) throws IOException {
            try {
                return v.a(e0Var);
            } finally {
                e0Var.close();
            }
        }
    }

    static final class b implements f<c0, c0> {

        /* renamed from: a  reason: collision with root package name */
        static final b f103672a = new b();

        b() {
        }

        /* renamed from: a */
        public c0 convert(c0 c0Var) {
            return c0Var;
        }
    }

    static final class c implements f<e0, e0> {

        /* renamed from: a  reason: collision with root package name */
        static final c f103673a = new c();

        c() {
        }

        /* renamed from: a */
        public e0 convert(e0 e0Var) {
            return e0Var;
        }
    }

    static final class d implements f<Object, String> {

        /* renamed from: a  reason: collision with root package name */
        static final d f103674a = new d();

        d() {
        }

        /* renamed from: a */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    static final class e implements f<e0, d1> {

        /* renamed from: a  reason: collision with root package name */
        static final e f103675a = new e();

        e() {
        }

        /* renamed from: a */
        public d1 convert(e0 e0Var) {
            e0Var.close();
            return d1.f92397a;
        }
    }

    static final class f implements f<e0, Void> {

        /* renamed from: a  reason: collision with root package name */
        static final f f103676a = new f();

        f() {
        }

        /* renamed from: a */
        public Void convert(e0 e0Var) {
            e0Var.close();
            return null;
        }
    }

    a() {
    }

    @Nullable
    public f<?, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
        if (c0.class.isAssignableFrom(v.i(type))) {
            return b.f103672a;
        }
        return null;
    }

    @Nullable
    public f<e0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (type == e0.class) {
            return v.m(annotationArr, Streaming.class) ? c.f103673a : C0732a.f103671a;
        }
        if (type == Void.class) {
            return f.f103676a;
        }
        if (!this.f103670a || type != d1.class) {
            return null;
        }
        try {
            return e.f103675a;
        } catch (NoClassDefFoundError unused) {
            this.f103670a = false;
            return null;
        }
    }
}
