package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.paging.PageResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class c<Key, Value> {

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f12849a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArrayList<C0119c> f12850b = new CopyOnWriteArrayList<>();

    static class a implements m.a<List<X>, List<Y>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m.a f12851a;

        a(m.a aVar) {
            this.f12851a = aVar;
        }

        /* renamed from: a */
        public List<Y> apply(@NonNull List<X> list) {
            ArrayList arrayList = new ArrayList(list.size());
            for (int i10 = 0; i10 < list.size(); i10++) {
                arrayList.add(this.f12851a.apply(list.get(i10)));
            }
            return arrayList;
        }
    }

    public static abstract class b<Key, Value> {

        class a extends b<Key, ToValue> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ m.a f12852a;

            a(m.a aVar) {
                this.f12852a = aVar;
            }

            public c<Key, ToValue> a() {
                return b.this.a().h(this.f12852a);
            }
        }

        @NonNull
        public abstract c<Key, Value> a();

        @NonNull
        public <ToValue> b<Key, ToValue> b(@NonNull m.a<Value, ToValue> aVar) {
            return c(c.c(aVar));
        }

        @NonNull
        public <ToValue> b<Key, ToValue> c(@NonNull m.a<List<Value>, List<ToValue>> aVar) {
            return new a(aVar);
        }
    }

    /* renamed from: androidx.paging.c$c  reason: collision with other inner class name */
    public interface C0119c {
        @AnyThread
        void a();
    }

    static class d<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f12854a;

        /* renamed from: b  reason: collision with root package name */
        private final c f12855b;

        /* renamed from: c  reason: collision with root package name */
        final PageResult.a<T> f12856c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f12857d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Executor f12858e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f12859f = false;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ PageResult f12860a;

            a(PageResult pageResult) {
                this.f12860a = pageResult;
            }

            public void run() {
                d dVar = d.this;
                dVar.f12856c.a(dVar.f12854a, this.f12860a);
            }
        }

        d(@NonNull c cVar, int i10, @Nullable Executor executor, @NonNull PageResult.a<T> aVar) {
            this.f12855b = cVar;
            this.f12854a = i10;
            this.f12858e = executor;
            this.f12856c = aVar;
        }

        static void d(@NonNull List<?> list, int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Position must be non-negative");
            } else if (list.size() + i10 > i11) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            } else if (list.size() == 0 && i11 > 0) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            if (!this.f12855b.f()) {
                return false;
            }
            b(PageResult.b());
            return true;
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull PageResult<T> pageResult) {
            Executor executor;
            synchronized (this.f12857d) {
                if (!this.f12859f) {
                    this.f12859f = true;
                    executor = this.f12858e;
                } else {
                    throw new IllegalStateException("callback.onResult already called, cannot call again.");
                }
            }
            if (executor != null) {
                executor.execute(new a(pageResult));
            } else {
                this.f12856c.a(this.f12854a, pageResult);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(Executor executor) {
            synchronized (this.f12857d) {
                this.f12858e = executor;
            }
        }
    }

    c() {
    }

    static <A, B> List<B> b(m.a<List<A>, List<B>> aVar, List<A> list) {
        List<B> apply = aVar.apply(list);
        if (apply.size() == list.size()) {
            return apply;
        }
        throw new IllegalStateException("Invalid Function " + aVar + " changed return size. This is not supported.");
    }

    @NonNull
    static <X, Y> m.a<List<X>, List<Y>> c(@NonNull m.a<X, Y> aVar) {
        return new a(aVar);
    }

    @AnyThread
    public void a(@NonNull C0119c cVar) {
        this.f12850b.add(cVar);
    }

    @AnyThread
    public void d() {
        if (this.f12849a.compareAndSet(false, true)) {
            Iterator<C0119c> it2 = this.f12850b.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public abstract boolean e();

    @WorkerThread
    public boolean f() {
        return this.f12849a.get();
    }

    @NonNull
    public abstract <ToValue> c<Key, ToValue> g(@NonNull m.a<Value, ToValue> aVar);

    @NonNull
    public abstract <ToValue> c<Key, ToValue> h(@NonNull m.a<List<Value>, List<ToValue>> aVar);

    @AnyThread
    public void i(@NonNull C0119c cVar) {
        this.f12850b.remove(cVar);
    }
}
