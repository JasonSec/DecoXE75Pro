package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;

@IgnoreJRERequirement
final class e extends c.a {

    /* renamed from: a  reason: collision with root package name */
    static final c.a f103710a = new e();

    @IgnoreJRERequirement
    private static final class a<R> implements c<R, CompletableFuture<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f103711a;

        /* renamed from: retrofit2.e$a$a  reason: collision with other inner class name */
        class C0734a extends CompletableFuture<R> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f103712a;

            C0734a(b bVar) {
                this.f103712a = bVar;
            }

            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f103712a.cancel();
                }
                return super.cancel(z10);
            }
        }

        class b implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CompletableFuture f103714a;

            b(CompletableFuture completableFuture) {
                this.f103714a = completableFuture;
            }

            public void a(b<R> bVar, Throwable th2) {
                this.f103714a.completeExceptionally(th2);
            }

            public void b(b<R> bVar, s<R> sVar) {
                if (sVar.g()) {
                    this.f103714a.complete(sVar.a());
                } else {
                    this.f103714a.completeExceptionally(new HttpException(sVar));
                }
            }
        }

        a(Type type) {
            this.f103711a = type;
        }

        public Type a() {
            return this.f103711a;
        }

        /* renamed from: c */
        public CompletableFuture<R> b(b<R> bVar) {
            C0734a aVar = new C0734a(bVar);
            bVar.p3(new b(aVar));
            return aVar;
        }
    }

    @IgnoreJRERequirement
    private static final class b<R> implements c<R, CompletableFuture<s<R>>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f103716a;

        class a extends CompletableFuture<s<R>> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f103717a;

            a(b bVar) {
                this.f103717a = bVar;
            }

            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f103717a.cancel();
                }
                return super.cancel(z10);
            }
        }

        /* renamed from: retrofit2.e$b$b  reason: collision with other inner class name */
        class C0735b implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CompletableFuture f103719a;

            C0735b(CompletableFuture completableFuture) {
                this.f103719a = completableFuture;
            }

            public void a(b<R> bVar, Throwable th2) {
                this.f103719a.completeExceptionally(th2);
            }

            public void b(b<R> bVar, s<R> sVar) {
                this.f103719a.complete(sVar);
            }
        }

        b(Type type) {
            this.f103716a = type;
        }

        public Type a() {
            return this.f103716a;
        }

        /* renamed from: c */
        public CompletableFuture<s<R>> b(b<R> bVar) {
            a aVar = new a(bVar);
            bVar.p3(new C0735b(aVar));
            return aVar;
        }
    }

    e() {
    }

    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        if (c.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type b10 = c.a.b(0, (ParameterizedType) type);
            if (c.a.c(b10) != s.class) {
                return new a(b10);
            }
            if (b10 instanceof ParameterizedType) {
                return new b(c.a.b(0, (ParameterizedType) b10));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
