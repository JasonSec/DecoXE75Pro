package com.tplink.cloud.https;

import androidx.annotation.NonNull;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import io.reactivex.BackpressureStrategy;
import io.reactivex.e0;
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
import ol.r;
import org.reactivestreams.o;
import retrofit2.adapter.rxjava2.g;
import retrofit2.c;
import retrofit2.t;

public final class h extends c.a {

    /* renamed from: a  reason: collision with root package name */
    private final g f45940a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b f45941b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final c f45942c;

    final class a<R> implements retrofit2.c<R, Object> {

        /* renamed from: a  reason: collision with root package name */
        private final retrofit2.c<R, Object> f45943a;

        a(retrofit2.c<R, Object> cVar) {
            this.f45943a = cVar;
        }

        private io.reactivex.h j() {
            return new c(this);
        }

        private p<Object, Object> k() {
            return new b(this);
        }

        private x<Object, Object> l() {
            return new e(this);
        }

        private f0<Object, Object> m() {
            return new g(this);
        }

        private p0<Object, Object> n() {
            return new a(this);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.g o(io.reactivex.a aVar) {
            return aVar.F0(new d(1)).O(w());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o p(j jVar) {
            return jVar.o2(v()).u5(new d(1)).c2(w());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ w q(q qVar) {
            return qVar.a0(v()).l1(new d(1)).S(w());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e0 r(z zVar) {
            return zVar.filter(v()).retryWhen(new e(1)).doOnError(w());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o0 s(i0 i0Var) {
            return i0Var.Z(v()).O1().W0(new d(1)).R(w());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ boolean t(Object obj) throws Exception {
            if (h.this.f45941b != null) {
                h.this.f45941b.i();
            }
            if (!(obj instanceof CloudResult)) {
                return true;
            }
            CloudResult cloudResult = (CloudResult) obj;
            if (cloudResult.getErrorCode() == 0) {
                return true;
            }
            throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void u(Throwable th2) throws Exception {
            if (h.this.f45941b != null) {
                h.this.f45941b.a(th2);
            }
        }

        private r<Object> v() {
            return new f(this);
        }

        private ol.g<Throwable> w() {
            return new d(this);
        }

        public Type a() {
            return this.f45943a.a();
        }

        public Object b(retrofit2.b<R> bVar) {
            R b10 = this.f45943a.b(bVar);
            return b10 instanceof z ? ((z) b10).compose(m()) : b10 instanceof j ? ((j) b10).x0(k()) : b10 instanceof i0 ? ((i0) b10).l(n()) : b10 instanceof q ? ((q) b10).m(l()) : b10 instanceof io.reactivex.a ? ((io.reactivex.a) b10).x(j()) : b10;
        }
    }

    public interface b {
        void a(Throwable th2);

        void i();
    }

    public interface c {
        z<Boolean> a(Throwable th2);
    }

    final class d implements ol.o<j<? extends Throwable>, o<?>> {

        /* renamed from: a  reason: collision with root package name */
        private int f45945a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45946b;

        public d(int i10) {
            this.f45946b = i10;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ e0 d(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : z.error(th2);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ o e(Throwable th2) throws Exception {
            int i10 = this.f45945a + 1;
            this.f45945a = i10;
            return (i10 > this.f45946b || h.this.f45942c == null) ? j.m2(th2) : h.this.f45942c.a(th2).flatMap(new i(th2)).toFlowable(BackpressureStrategy.LATEST);
        }

        /* renamed from: c */
        public o<?> apply(@NonNull j<? extends Throwable> jVar) {
            return jVar.s2(new j(this));
        }
    }

    final class e implements ol.o<z<? extends Throwable>, e0<?>> {

        /* renamed from: a  reason: collision with root package name */
        private int f45948a;

        /* renamed from: b  reason: collision with root package name */
        private final int f45949b;

        public e(int i10) {
            this.f45949b = i10;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ e0 d(Throwable th2, Boolean bool) throws Exception {
            Boolean bool2 = Boolean.TRUE;
            return bool2.equals(bool) ? z.just(bool2) : z.error(th2);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ e0 e(Throwable th2) throws Exception {
            int i10 = this.f45948a + 1;
            this.f45948a = i10;
            return (i10 > this.f45949b || h.this.f45942c == null) ? z.error(th2) : h.this.f45942c.a(th2).flatMap(new k(th2));
        }

        /* renamed from: c */
        public e0<?> apply(@NonNull z<? extends Throwable> zVar) {
            return zVar.flatMap(new l(this));
        }
    }

    public h() {
        this((b) null, (c) null);
    }

    public h(b bVar, c cVar) {
        this(g.d(), bVar, cVar);
    }

    public h(g gVar, b bVar, c cVar) {
        this.f45940a = gVar;
        this.f45942c = cVar;
        this.f45941b = bVar;
    }

    public retrofit2.c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        return new a(this.f45940a.a(type, annotationArr, tVar));
    }
}
