package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import retrofit2.v;

abstract class h<ResponseT, ReturnT> extends u<ReturnT> {

    /* renamed from: a  reason: collision with root package name */
    private final r f103733a;

    /* renamed from: b  reason: collision with root package name */
    private final e.a f103734b;

    /* renamed from: c  reason: collision with root package name */
    private final f<e0, ResponseT> f103735c;

    static final class a<ResponseT, ReturnT> extends h<ResponseT, ReturnT> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, ReturnT> f103736d;

        a(r rVar, e.a aVar, f<e0, ResponseT> fVar, c<ResponseT, ReturnT> cVar) {
            super(rVar, aVar, fVar);
            this.f103736d = cVar;
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [retrofit2.b, retrofit2.b<ResponseT>] */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public ReturnT c(retrofit2.b<ResponseT> r1, java.lang.Object[] r2) {
            /*
                r0 = this;
                retrofit2.c<ResponseT, ReturnT> r2 = r0.f103736d
                java.lang.Object r1 = r2.b(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.h.a.c(retrofit2.b, java.lang.Object[]):java.lang.Object");
        }
    }

    static final class b<ResponseT> extends h<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, b<ResponseT>> f103737d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f103738e;

        b(r rVar, e.a aVar, f<e0, ResponseT> fVar, c<ResponseT, b<ResponseT>> cVar, boolean z10) {
            super(rVar, aVar, fVar);
            this.f103737d = cVar;
            this.f103738e = z10;
        }

        /* access modifiers changed from: protected */
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b bVar2 = (b) this.f103737d.b(bVar);
            kotlin.coroutines.c cVar = objArr[objArr.length - 1];
            try {
                return this.f103738e ? KotlinExtensions.b(bVar2, cVar) : KotlinExtensions.a(bVar2, cVar);
            } catch (Exception e10) {
                return KotlinExtensions.e(e10, cVar);
            }
        }
    }

    static final class c<ResponseT> extends h<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, b<ResponseT>> f103739d;

        c(r rVar, e.a aVar, f<e0, ResponseT> fVar, c<ResponseT, b<ResponseT>> cVar) {
            super(rVar, aVar, fVar);
            this.f103739d = cVar;
        }

        /* access modifiers changed from: protected */
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b bVar2 = (b) this.f103739d.b(bVar);
            kotlin.coroutines.c cVar = objArr[objArr.length - 1];
            try {
                return KotlinExtensions.c(bVar2, cVar);
            } catch (Exception e10) {
                return KotlinExtensions.e(e10, cVar);
            }
        }
    }

    h(r rVar, e.a aVar, f<e0, ResponseT> fVar) {
        this.f103733a = rVar;
        this.f103734b = aVar;
        this.f103735c = fVar;
    }

    private static <ResponseT, ReturnT> c<ResponseT, ReturnT> d(t tVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return tVar.b(type, annotationArr);
        } catch (RuntimeException e10) {
            throw v.o(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<e0, ResponseT> e(t tVar, Method method, Type type) {
        try {
            return tVar.o(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw v.o(method, e10, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> h<ResponseT, ReturnT> f(t tVar, Method method, r rVar) {
        Type type;
        boolean z10;
        boolean z11 = rVar.f103833k;
        Annotation[] annotations = method.getAnnotations();
        Class<s> cls = s.class;
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type g10 = v.g(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (v.i(g10) != cls || !(g10 instanceof ParameterizedType)) {
                z10 = false;
            } else {
                g10 = v.h(0, (ParameterizedType) g10);
                z10 = true;
            }
            type = new v.b((Type) null, b.class, g10);
            annotations = SkipCallbackExecutorImpl.ensurePresent(annotations);
        } else {
            type = method.getGenericReturnType();
            z10 = false;
        }
        c d10 = d(tVar, method, type, annotations);
        Type a10 = d10.a();
        if (a10 == d0.class) {
            throw v.n(method, "'" + v.i(a10).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (a10 == cls) {
            throw v.n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else if (!rVar.f103825c.equals(kl.c.f87119b) || Void.class.equals(a10)) {
            f e10 = e(tVar, method, a10);
            e.a aVar = tVar.f103864b;
            return !z11 ? new a(rVar, aVar, e10, d10) : z10 ? new c(rVar, aVar, e10, d10) : new b(rVar, aVar, e10, d10, false);
        } else {
            throw v.n(method, "HEAD method must use Void as response type.", new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final ReturnT a(Object[] objArr) {
        return c(new j(this.f103733a, objArr, this.f103734b, this.f103735c), objArr);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract ReturnT c(b<ResponseT> bVar, Object[] objArr);
}
