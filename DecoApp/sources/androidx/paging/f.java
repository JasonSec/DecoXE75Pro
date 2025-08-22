package androidx.paging;

import android.annotation.SuppressLint;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.g;
import androidx.paging.c;
import androidx.paging.h;
import java.util.concurrent.Executor;

public final class f<Key, Value> {

    /* renamed from: a  reason: collision with root package name */
    private Key f12871a;

    /* renamed from: b  reason: collision with root package name */
    private h.f f12872b;

    /* renamed from: c  reason: collision with root package name */
    private c.b<Key, Value> f12873c;

    /* renamed from: d  reason: collision with root package name */
    private h.c f12874d;
    @SuppressLint({"RestrictedApi"})

    /* renamed from: e  reason: collision with root package name */
    private Executor f12875e;

    static class a extends g<h<Value>> {
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private h<Value> f12876g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private c<Key, Value> f12877h;

        /* renamed from: i  reason: collision with root package name */
        private final c.C0119c f12878i = new C0121a();

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Object f12879j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ c.b f12880k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h.f f12881l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Executor f12882m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ Executor f12883n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ h.c f12884o;

        /* renamed from: androidx.paging.f$a$a  reason: collision with other inner class name */
        class C0121a implements c.C0119c {
            C0121a() {
            }

            public void a() {
                a.this.c();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Executor executor, Object obj, c.b bVar, h.f fVar, Executor executor2, Executor executor3, h.c cVar) {
            super(executor);
            this.f12879j = obj;
            this.f12880k = bVar;
            this.f12881l = fVar;
            this.f12882m = executor2;
            this.f12883n = executor3;
            this.f12884o = cVar;
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public h<Value> a() {
            h<Value> a10;
            Object obj = this.f12879j;
            h<Value> hVar = this.f12876g;
            if (hVar != null) {
                obj = hVar.H();
            }
            do {
                c<Key, Value> cVar = this.f12877h;
                if (cVar != null) {
                    cVar.i(this.f12878i);
                }
                c<Key, Value> a11 = this.f12880k.a();
                this.f12877h = a11;
                a11.a(this.f12878i);
                a10 = new h.d(this.f12877h, this.f12881l).e(this.f12882m).c(this.f12883n).b(this.f12884o).d(obj).a();
                this.f12876g = a10;
            } while (a10.Q());
            return this.f12876g;
        }
    }

    public f(@NonNull c.b<Key, Value> bVar, int i10) {
        this(bVar, new h.f.a().e(i10).a());
    }

    public f(@NonNull c.b<Key, Value> bVar, @NonNull h.f fVar) {
        this.f12875e = androidx.arch.core.executor.a.e();
        if (fVar == null) {
            throw new IllegalArgumentException("PagedList.Config must be provided");
        } else if (bVar != null) {
            this.f12873c = bVar;
            this.f12872b = fVar;
        } else {
            throw new IllegalArgumentException("DataSource.Factory must be provided");
        }
    }

    @SuppressLint({"RestrictedApi"})
    @AnyThread
    @NonNull
    private static <Key, Value> LiveData<h<Value>> b(@Nullable Key key, @NonNull h.f fVar, @Nullable h.c cVar, @NonNull c.b<Key, Value> bVar, @NonNull Executor executor, @NonNull Executor executor2) {
        return new a(executor2, key, bVar, fVar, executor, executor2, cVar).b();
    }

    @SuppressLint({"RestrictedApi"})
    @NonNull
    public LiveData<h<Value>> a() {
        return b(this.f12871a, this.f12872b, this.f12874d, this.f12873c, androidx.arch.core.executor.a.g(), this.f12875e);
    }

    @NonNull
    public f<Key, Value> c(@Nullable h.c<Value> cVar) {
        this.f12874d = cVar;
        return this;
    }

    @NonNull
    public f<Key, Value> d(@NonNull Executor executor) {
        this.f12875e = executor;
        return this;
    }

    @NonNull
    public f<Key, Value> e(@Nullable Key key) {
        this.f12871a = key;
        return this;
    }
}
