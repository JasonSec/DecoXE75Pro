package com.tplink.nbu.https;

import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import com.tplink.cloud.https.h;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.nbu.https.s;
import io.reactivex.BackpressureStrategy;
import io.reactivex.annotations.NonNull;
import io.reactivex.f0;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.o0;
import io.reactivex.p;
import io.reactivex.p0;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.x;
import io.reactivex.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.e0;
import org.reactivestreams.o;
import retrofit2.HttpException;
import retrofit2.adapter.rxjava2.g;
import retrofit2.c;
import retrofit2.t;

public final class k extends c.a {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Gson f57389d = new d().e().d();

    /* renamed from: a  reason: collision with root package name */
    private final g f57390a;

    /* renamed from: b  reason: collision with root package name */
    private final h.c f57391b;

    /* renamed from: c  reason: collision with root package name */
    private final s.a f57392c;

    static final class a<R> implements retrofit2.c<R, Object> {

        /* renamed from: a  reason: collision with root package name */
        private final retrofit2.c<R, Object> f57393a;

        /* renamed from: b  reason: collision with root package name */
        private final h.c f57394b;

        /* renamed from: c  reason: collision with root package name */
        private final s.a f57395c;

        a(retrofit2.c<R, Object> cVar, h.c cVar2, s.a aVar) {
            this.f57393a = cVar;
            this.f57394b = cVar2;
            this.f57395c = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o0 A(i0 i0Var) {
            return i0Var.J0(new d(this)).W0(new b(1, this.f57394b, this.f57395c));
        }

        private Throwable B(Throwable th2) {
            if (th2 instanceof HttpException) {
                retrofit2.s<?> response = ((HttpException) th2).response();
                e0 e10 = response != null ? response.e() : null;
                if (e10 != null) {
                    try {
                        NbuCloudException nbuCloudException = (NbuCloudException) k.f57389d.l(e10.e(), NbuCloudException.class);
                        return nbuCloudException == null ? th2 : nbuCloudException;
                    } catch (JsonSyntaxException unused) {
                    }
                }
            }
            return th2;
        }

        private io.reactivex.h m() {
            return new j(this);
        }

        private <T> p<T, T> n() {
            return new e(this);
        }

        private <T> x<T, T> o() {
            return new g(this);
        }

        private <T> f0<T, T> p() {
            return new i(this);
        }

        private <T> p0<T, T> q() {
            return new c(this);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.g r(Throwable th2) throws Exception {
            return io.reactivex.a.T(B(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.g s(io.reactivex.a aVar) {
            return aVar.u0(new h(this)).F0(new b(1, this.f57394b, this.f57395c));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o t(Throwable th2) throws Exception {
            return j.m2(B(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o u(j jVar) {
            return jVar.B4(new a(this)).u5(new b(1, this.f57394b, this.f57395c));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ w v(Throwable th2) throws Exception {
            return q.Y(B(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ w w(q qVar) {
            return qVar.V0(new b(this)).l1(new b(1, this.f57394b, this.f57395c));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.e0 x(Throwable th2) throws Exception {
            return z.error(B(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.e0 y(z zVar) {
            return zVar.onErrorResumeNext(new f(this)).retryWhen(new c(1, this.f57394b, this.f57395c));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o0 z(Throwable th2) throws Exception {
            return i0.X(B(th2));
        }

        public Type a() {
            return this.f57393a.a();
        }

        public Object b(retrofit2.b<R> bVar) {
            R b10 = this.f57393a.b(bVar);
            return b10 instanceof z ? ((z) b10).compose(p()) : b10 instanceof j ? ((j) b10).x0(n()) : b10 instanceof i0 ? ((i0) b10).l(q()) : b10 instanceof q ? ((q) b10).m(o()) : b10 instanceof io.reactivex.a ? ((io.reactivex.a) b10).x(m()) : b10;
        }
    }

    public static class b implements ol.o<j<? extends Throwable>, o<?>> {

        /* renamed from: a  reason: collision with root package name */
        private int f57396a;

        /* renamed from: b  reason: collision with root package name */
        private final int f57397b;

        /* renamed from: c  reason: collision with root package name */
        private final h.c f57398c;

        /* renamed from: d  reason: collision with root package name */
        private final s.a f57399d;

        protected b(int i10, h.c cVar, s.a aVar) {
            this.f57397b = i10;
            this.f57398c = cVar;
            this.f57399d = aVar;
        }

        private z<?> e(Throwable th2) {
            Object obj;
            Object obj2;
            if (this.f57399d == null) {
                return z.error(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            Pair<Boolean, String> serverUrl = nbuCloudException.getServerUrl();
            if (nbuCloudException.getErrorCode() != 20000 || serverUrl == null || (obj = serverUrl.first) == null || (obj2 = serverUrl.second) == null) {
                return z.error(th2);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            return this.f57399d.a(booleanValue, (String) obj2).flatMap(new n(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.e0 f(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : e(th2);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o g(Throwable th2) throws Exception {
            int i10 = this.f57396a + 1;
            this.f57396a = i10;
            if (i10 > this.f57397b || !(th2 instanceof NbuCloudException)) {
                return j.m2(th2);
            }
            h.c cVar = this.f57398c;
            return (cVar != null ? cVar.a(th2).flatMap(new l(this, th2)) : e(th2)).toFlowable(BackpressureStrategy.LATEST);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ io.reactivex.e0 h(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : z.error(th2);
        }

        /* renamed from: d */
        public o<?> apply(@NonNull j<? extends Throwable> jVar) {
            return jVar.s2(new m(this));
        }
    }

    public static class c implements ol.o<z<? extends Throwable>, io.reactivex.e0<?>> {

        /* renamed from: a  reason: collision with root package name */
        private int f57400a;

        /* renamed from: b  reason: collision with root package name */
        private final int f57401b;

        /* renamed from: c  reason: collision with root package name */
        private final h.c f57402c;

        /* renamed from: d  reason: collision with root package name */
        private final s.a f57403d;

        protected c(int i10, h.c cVar, s.a aVar) {
            this.f57401b = i10;
            this.f57402c = cVar;
            this.f57403d = aVar;
        }

        private z<?> e(Throwable th2) {
            Object obj;
            Object obj2;
            if (this.f57403d == null) {
                return z.error(th2);
            }
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            Pair<Boolean, String> serverUrl = nbuCloudException.getServerUrl();
            if (nbuCloudException.getErrorCode() != 20000 || serverUrl == null || (obj = serverUrl.first) == null || (obj2 = serverUrl.second) == null) {
                return z.error(th2);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            return this.f57403d.a(booleanValue, (String) obj2).flatMap(new q(th2));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.e0 f(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : e(th2);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.e0 g(Throwable th2) throws Exception {
            int i10 = this.f57400a + 1;
            this.f57400a = i10;
            if (i10 > this.f57401b || !(th2 instanceof NbuCloudException)) {
                return z.error(th2);
            }
            h.c cVar = this.f57402c;
            return cVar != null ? cVar.a(th2).flatMap(new p(this, th2)) : e(th2);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ io.reactivex.e0 h(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : z.error(th2);
        }

        /* renamed from: d */
        public z<?> apply(@NonNull z<? extends Throwable> zVar) {
            return zVar.flatMap(new o(this));
        }
    }

    public k(h.c cVar, s.a aVar) {
        this(g.d(), cVar, aVar);
    }

    public k(g gVar, h.c cVar, s.a aVar) {
        this.f57390a = gVar;
        this.f57391b = cVar;
        this.f57392c = aVar;
    }

    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        return new a(this.f57390a.a(type, annotationArr, tVar), this.f57391b, this.f57392c);
    }
}
