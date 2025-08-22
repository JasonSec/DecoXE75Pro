package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.b0;
import retrofit2.c;

final class g extends c.a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Executor f103721a;

    class a implements c<Object, b<?>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f103722a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Executor f103723b;

        a(Type type, Executor executor) {
            this.f103722a = type;
            this.f103723b = executor;
        }

        public Type a() {
            return this.f103722a;
        }

        /* renamed from: c */
        public b<Object> b(b<Object> bVar) {
            Executor executor = this.f103723b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    static final class b<T> implements b<T> {

        /* renamed from: a  reason: collision with root package name */
        final Executor f103725a;

        /* renamed from: b  reason: collision with root package name */
        final b<T> f103726b;

        class a implements d<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f103727a;

            /* renamed from: retrofit2.g$b$a$a  reason: collision with other inner class name */
            class C0736a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ s f103729a;

                C0736a(s sVar) {
                    this.f103729a = sVar;
                }

                public void run() {
                    if (b.this.f103726b.v1()) {
                        a aVar = a.this;
                        aVar.f103727a.a(b.this, new IOException("Canceled"));
                        return;
                    }
                    a aVar2 = a.this;
                    aVar2.f103727a.b(b.this, this.f103729a);
                }
            }

            /* renamed from: retrofit2.g$b$a$b  reason: collision with other inner class name */
            class C0737b implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Throwable f103731a;

                C0737b(Throwable th2) {
                    this.f103731a = th2;
                }

                public void run() {
                    a aVar = a.this;
                    aVar.f103727a.a(b.this, this.f103731a);
                }
            }

            a(d dVar) {
                this.f103727a = dVar;
            }

            public void a(b<T> bVar, Throwable th2) {
                b.this.f103725a.execute(new C0737b(th2));
            }

            public void b(b<T> bVar, s<T> sVar) {
                b.this.f103725a.execute(new C0736a(sVar));
            }
        }

        b(Executor executor, b<T> bVar) {
            this.f103725a = executor;
            this.f103726b = bVar;
        }

        public boolean b0() {
            return this.f103726b.b0();
        }

        public void cancel() {
            this.f103726b.cancel();
        }

        public b<T> clone() {
            return new b(this.f103725a, this.f103726b.clone());
        }

        public s<T> execute() throws IOException {
            return this.f103726b.execute();
        }

        public b0 m() {
            return this.f103726b.m();
        }

        public void p3(d<T> dVar) {
            v.b(dVar, "callback == null");
            this.f103726b.p3(new a(dVar));
        }

        public boolean v1() {
            return this.f103726b.v1();
        }
    }

    g(@Nullable Executor executor) {
        this.f103721a = executor;
    }

    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        Executor executor = null;
        if (c.a.c(type) != b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type h10 = v.h(0, (ParameterizedType) type);
            if (!v.m(annotationArr, SkipCallbackExecutor.class)) {
                executor = this.f103721a;
            }
            return new a(h10, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
