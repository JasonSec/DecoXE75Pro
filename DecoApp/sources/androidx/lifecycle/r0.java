package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class r0 {

    class a implements g0<X> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f12037a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m.a f12038b;

        a(d0 d0Var, m.a aVar) {
            this.f12037a = d0Var;
            this.f12038b = aVar;
        }

        public void a(@Nullable X x10) {
            this.f12037a.q(this.f12038b.apply(x10));
        }
    }

    class b implements g0<X> {

        /* renamed from: a  reason: collision with root package name */
        LiveData<Y> f12039a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m.a f12040b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d0 f12041c;

        class a implements g0<Y> {
            a() {
            }

            public void a(@Nullable Y y10) {
                b.this.f12041c.q(y10);
            }
        }

        b(m.a aVar, d0 d0Var) {
            this.f12040b = aVar;
            this.f12041c = d0Var;
        }

        public void a(@Nullable X x10) {
            LiveData<Y> liveData = (LiveData) this.f12040b.apply(x10);
            LiveData<Y> liveData2 = this.f12039a;
            if (liveData2 != liveData) {
                if (liveData2 != null) {
                    this.f12041c.s(liveData2);
                }
                this.f12039a = liveData;
                if (liveData != null) {
                    this.f12041c.r(liveData, new a());
                }
            }
        }
    }

    class c implements g0<X> {

        /* renamed from: a  reason: collision with root package name */
        boolean f12043a = true;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d0 f12044b;

        c(d0 d0Var) {
            this.f12044b = d0Var;
        }

        public void a(X x10) {
            Object f10 = this.f12044b.f();
            if (this.f12043a || ((f10 == null && x10 != null) || (f10 != null && !f10.equals(x10)))) {
                this.f12043a = false;
                this.f12044b.q(x10);
            }
        }
    }

    private r0() {
    }

    @MainThread
    @NonNull
    public static <X> LiveData<X> a(@NonNull LiveData<X> liveData) {
        d0 d0Var = new d0();
        d0Var.r(liveData, new c(d0Var));
        return d0Var;
    }

    @MainThread
    @NonNull
    public static <X, Y> LiveData<Y> b(@NonNull LiveData<X> liveData, @NonNull m.a<X, Y> aVar) {
        d0 d0Var = new d0();
        d0Var.r(liveData, new a(d0Var, aVar));
        return d0Var;
    }

    @MainThread
    @NonNull
    public static <X, Y> LiveData<Y> c(@NonNull LiveData<X> liveData, @NonNull m.a<X, LiveData<Y>> aVar) {
        d0 d0Var = new d0();
        d0Var.r(liveData, new b(aVar, d0Var));
        return d0Var;
    }
}
