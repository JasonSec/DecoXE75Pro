package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.j;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public class d<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Executor f13349h = new c();

    /* renamed from: a  reason: collision with root package name */
    private final u f13350a;

    /* renamed from: b  reason: collision with root package name */
    final c<T> f13351b;

    /* renamed from: c  reason: collision with root package name */
    Executor f13352c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b<T>> f13353d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private List<T> f13354e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private List<T> f13355f;

    /* renamed from: g  reason: collision with root package name */
    int f13356g;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f13357a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f13358b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f13359c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Runnable f13360d;

        /* renamed from: androidx.recyclerview.widget.d$a$a  reason: collision with other inner class name */
        class C0126a extends j.b {
            C0126a() {
            }

            public boolean a(int i10, int i11) {
                Object obj = a.this.f13357a.get(i10);
                Object obj2 = a.this.f13358b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f13351b.b().a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            public boolean b(int i10, int i11) {
                Object obj = a.this.f13357a.get(i10);
                Object obj2 = a.this.f13358b.get(i11);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f13351b.b().b(obj, obj2);
            }

            @Nullable
            public Object c(int i10, int i11) {
                Object obj = a.this.f13357a.get(i10);
                Object obj2 = a.this.f13358b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f13351b.b().c(obj, obj2);
                }
                throw new AssertionError();
            }

            public int d() {
                return a.this.f13358b.size();
            }

            public int e() {
                return a.this.f13357a.size();
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j.e f13363a;

            b(j.e eVar) {
                this.f13363a = eVar;
            }

            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f13356g == aVar.f13359c) {
                    dVar.c(aVar.f13358b, this.f13363a, aVar.f13360d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f13357a = list;
            this.f13358b = list2;
            this.f13359c = i10;
            this.f13360d = runnable;
        }

        public void run() {
            d.this.f13352c.execute(new b(j.b(new C0126a())));
        }
    }

    public interface b<T> {
        void a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Handler f13365a = new Handler(Looper.getMainLooper());

        c() {
        }

        public void execute(@NonNull Runnable runnable) {
            this.f13365a.post(runnable);
        }
    }

    public d(@NonNull RecyclerView.Adapter adapter, @NonNull j.f<T> fVar) {
        this((u) new b(adapter), new c.a(fVar).a());
    }

    public d(@NonNull u uVar, @NonNull c<T> cVar) {
        this.f13353d = new CopyOnWriteArrayList();
        this.f13355f = Collections.emptyList();
        this.f13350a = uVar;
        this.f13351b = cVar;
        this.f13352c = cVar.c() != null ? cVar.c() : f13349h;
    }

    private void d(@NonNull List<T> list, @Nullable Runnable runnable) {
        for (b<T> a10 : this.f13353d) {
            a10.a(list, this.f13355f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(@NonNull b<T> bVar) {
        this.f13353d.add(bVar);
    }

    @NonNull
    public List<T> b() {
        return this.f13355f;
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull List<T> list, @NonNull j.e eVar, @Nullable Runnable runnable) {
        List<T> list2 = this.f13355f;
        this.f13354e = list;
        this.f13355f = Collections.unmodifiableList(list);
        eVar.d(this.f13350a);
        d(list2, runnable);
    }

    public void e(@NonNull b<T> bVar) {
        this.f13353d.remove(bVar);
    }

    public void f(@Nullable List<T> list) {
        g(list, (Runnable) null);
    }

    public void g(@Nullable List<T> list, @Nullable Runnable runnable) {
        int i10 = this.f13356g + 1;
        this.f13356g = i10;
        List<T> list2 = this.f13354e;
        if (list != list2) {
            List<T> list3 = this.f13355f;
            if (list == null) {
                int size = list2.size();
                this.f13354e = null;
                this.f13355f = Collections.emptyList();
                this.f13350a.b(0, size);
                d(list3, runnable);
            } else if (list2 == null) {
                this.f13354e = list;
                this.f13355f = Collections.unmodifiableList(list);
                this.f13350a.a(0, list.size());
                d(list3, runnable);
            } else {
                this.f13351b.a().execute(new a(list2, list, i10, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }
}
