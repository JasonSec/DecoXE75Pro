package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.o;
import io.reactivex.BackpressureStrategy;
import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.k0;
import io.reactivex.l;
import io.reactivex.m;
import io.reactivex.m0;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

@SuppressLint({"PrivateConstructorForUtilityClass"})
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f14163a = new Object();

    class a implements m<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f14164a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RoomDatabase f14165b;

        /* renamed from: androidx.room.x0$a$a  reason: collision with other inner class name */
        class C0135a extends o.c {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ l f14166b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0135a(String[] strArr, l lVar) {
                super(strArr);
                this.f14166b = lVar;
            }

            public void c(@NonNull Set<String> set) {
                if (!this.f14166b.isCancelled()) {
                    this.f14166b.onNext(x0.f14163a);
                }
            }
        }

        class b implements ol.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o.c f14168a;

            b(o.c cVar) {
                this.f14168a = cVar;
            }

            public void run() throws Exception {
                a.this.f14165b.p().s(this.f14168a);
            }
        }

        a(String[] strArr, RoomDatabase roomDatabase) {
            this.f14164a = strArr;
            this.f14165b = roomDatabase;
        }

        public void a(l<Object> lVar) throws Exception {
            C0135a aVar = new C0135a(this.f14164a, lVar);
            if (!lVar.isCancelled()) {
                this.f14165b.p().b(aVar);
                lVar.c(io.reactivex.disposables.c.c(new b(aVar)));
            }
            if (!lVar.isCancelled()) {
                lVar.onNext(x0.f14163a);
            }
        }
    }

    class b implements ol.o<Object, w<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f14170a;

        b(q qVar) {
            this.f14170a = qVar;
        }

        /* renamed from: a */
        public w<T> apply(Object obj) throws Exception {
            return this.f14170a;
        }
    }

    class c implements c0<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f14171a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RoomDatabase f14172b;

        class a extends o.c {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b0 f14173b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String[] strArr, b0 b0Var) {
                super(strArr);
                this.f14173b = b0Var;
            }

            public void c(@NonNull Set<String> set) {
                this.f14173b.onNext(x0.f14163a);
            }
        }

        class b implements ol.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o.c f14175a;

            b(o.c cVar) {
                this.f14175a = cVar;
            }

            public void run() throws Exception {
                c.this.f14172b.p().s(this.f14175a);
            }
        }

        c(String[] strArr, RoomDatabase roomDatabase) {
            this.f14171a = strArr;
            this.f14172b = roomDatabase;
        }

        public void subscribe(b0<Object> b0Var) throws Exception {
            a aVar = new a(this.f14171a, b0Var);
            this.f14172b.p().b(aVar);
            b0Var.c(io.reactivex.disposables.c.c(new b(aVar)));
            b0Var.onNext(x0.f14163a);
        }
    }

    class d implements ol.o<Object, w<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f14177a;

        d(q qVar) {
            this.f14177a = qVar;
        }

        /* renamed from: a */
        public w<T> apply(Object obj) throws Exception {
            return this.f14177a;
        }
    }

    class e implements m0<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Callable f14178a;

        e(Callable callable) {
            this.f14178a = callable;
        }

        public void a(k0<T> k0Var) throws Exception {
            try {
                k0Var.onSuccess(this.f14178a.call());
            } catch (EmptyResultSetException e10) {
                k0Var.a(e10);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> j<T> a(RoomDatabase roomDatabase, boolean z10, String[] strArr, Callable<T> callable) {
        h0 b10 = io.reactivex.schedulers.b.b(h(roomDatabase, z10));
        return b(roomDatabase, strArr).m6(b10).T7(b10).m4(b10).K2(new b(q.m0(callable)));
    }

    public static j<Object> b(RoomDatabase roomDatabase, String... strArr) {
        return j.x1(new a(strArr, roomDatabase), BackpressureStrategy.LATEST);
    }

    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> j<T> c(RoomDatabase roomDatabase, String[] strArr, Callable<T> callable) {
        return a(roomDatabase, false, strArr, callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> z<T> d(RoomDatabase roomDatabase, boolean z10, String[] strArr, Callable<T> callable) {
        h0 b10 = io.reactivex.schedulers.b.b(h(roomDatabase, z10));
        return e(roomDatabase, strArr).subscribeOn(b10).unsubscribeOn(b10).observeOn(b10).flatMapMaybe(new d(q.m0(callable)));
    }

    public static z<Object> e(RoomDatabase roomDatabase, String... strArr) {
        return z.create(new c(strArr, roomDatabase));
    }

    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> z<T> f(RoomDatabase roomDatabase, String[] strArr, Callable<T> callable) {
        return d(roomDatabase, false, strArr, callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> i0<T> g(Callable<T> callable) {
        return i0.A(new e(callable));
    }

    private static Executor h(RoomDatabase roomDatabase, boolean z10) {
        return z10 ? roomDatabase.x() : roomDatabase.t();
    }
}
