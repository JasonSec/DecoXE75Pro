package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi(21)
class h<V> implements e3.a<List<V>> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    List<? extends e3.a<? extends V>> f4454a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    List<V> f4455b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f4456c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f4457d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final e3.a<List<V>> f4458e = CallbackToFutureAdapter.a(new a());

    /* renamed from: f  reason: collision with root package name */
    CallbackToFutureAdapter.a<List<V>> f4459f;

    class a implements CallbackToFutureAdapter.b<List<V>> {
        a() {
        }

        public Object a(@NonNull CallbackToFutureAdapter.a<List<V>> aVar) {
            r.o(h.this.f4459f == null, "The result can only set once!");
            h.this.f4459f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            h hVar = h.this;
            hVar.f4455b = null;
            hVar.f4454a = null;
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4462a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e3.a f4463b;

        c(int i10, e3.a aVar) {
            this.f4462a = i10;
            this.f4463b = aVar;
        }

        public void run() {
            h.this.e(this.f4462a, this.f4463b);
        }
    }

    h(@NonNull List<? extends e3.a<? extends V>> list, boolean z10, @NonNull Executor executor) {
        this.f4454a = (List) r.l(list);
        this.f4455b = new ArrayList(list.size());
        this.f4456c = z10;
        this.f4457d = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() throws InterruptedException {
        List<? extends e3.a<? extends V>> list = this.f4454a;
        if (list != null && !isDone()) {
            for (e3.a aVar : list) {
                while (true) {
                    if (!aVar.isDone()) {
                        try {
                            aVar.get();
                        } catch (Error e10) {
                            throw e10;
                        } catch (InterruptedException e11) {
                            throw e11;
                        } catch (Throwable unused) {
                            if (this.f4456c) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private void d(@NonNull Executor executor) {
        addListener(new b(), androidx.camera.core.impl.utils.executor.a.a());
        if (this.f4454a.isEmpty()) {
            this.f4459f.c(new ArrayList(this.f4455b));
            return;
        }
        for (int i10 = 0; i10 < this.f4454a.size(); i10++) {
            this.f4455b.add((Object) null);
        }
        List<? extends e3.a<? extends V>> list = this.f4454a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            e3.a aVar = (e3.a) list.get(i11);
            aVar.addListener(new c(i11, aVar), executor);
        }
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f4458e.addListener(runnable, executor);
    }

    @Nullable
    /* renamed from: b */
    public List<V> get() throws InterruptedException, ExecutionException {
        a();
        return this.f4458e.get();
    }

    /* renamed from: c */
    public List<V> get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f4458e.get(j10, timeUnit);
    }

    public boolean cancel(boolean z10) {
        List<? extends e3.a<? extends V>> list = this.f4454a;
        if (list != null) {
            for (e3.a cancel : list) {
                cancel.cancel(z10);
            }
        }
        return this.f4458e.cancel(z10);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Missing exception handler attribute for start block: B:54:0x00ba */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(int r7, @androidx.annotation.NonNull java.util.concurrent.Future<? extends V> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "Less than 0 remaining futures"
            java.util.List<V> r1 = r6.f4455b
            boolean r2 = r6.isDone()
            if (r2 != 0) goto L_0x0104
            if (r1 != 0) goto L_0x000e
            goto L_0x0104
        L_0x000e:
            r2 = 1
            r3 = 0
            boolean r4 = r8.isDone()     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.lang.String r5 = "Tried to set value from future which is not done"
            androidx.core.util.r.o(r4, r5)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.lang.Object r8 = androidx.camera.core.impl.utils.futures.f.e(r8)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            r1.set(r7, r8)     // Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f4457d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            androidx.core.util.r.o(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f4455b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
        L_0x003a:
            r8.c(r0)
            goto L_0x00dd
        L_0x003f:
            boolean r7 = r6.isDone()
            androidx.core.util.r.n(r7)
            goto L_0x00dd
        L_0x0048:
            r7 = move-exception
            goto L_0x00de
        L_0x004b:
            r7 = move-exception
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f4457d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r2 = r3
        L_0x005b:
            androidx.core.util.r.o(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f4455b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x006c:
            r7 = move-exception
            boolean r8 = r6.f4456c     // Catch:{ all -> 0x0048 }
            if (r8 == 0) goto L_0x0076
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
        L_0x0076:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f4457d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r2 = r3
        L_0x0080:
            androidx.core.util.r.o(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f4455b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x0091:
            r7 = move-exception
            boolean r8 = r6.f4456c     // Catch:{ all -> 0x0048 }
            if (r8 == 0) goto L_0x009f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f     // Catch:{ all -> 0x0048 }
            java.lang.Throwable r7 = r7.getCause()     // Catch:{ all -> 0x0048 }
            r8.f(r7)     // Catch:{ all -> 0x0048 }
        L_0x009f:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f4457d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x00a8
            goto L_0x00a9
        L_0x00a8:
            r2 = r3
        L_0x00a9:
            androidx.core.util.r.o(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f4455b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x00ba:
            boolean r7 = r6.f4456c     // Catch:{ all -> 0x0048 }
            if (r7 == 0) goto L_0x00c1
            r6.cancel(r3)     // Catch:{ all -> 0x0048 }
        L_0x00c1:
            java.util.concurrent.atomic.AtomicInteger r7 = r6.f4457d
            int r7 = r7.decrementAndGet()
            if (r7 < 0) goto L_0x00ca
            goto L_0x00cb
        L_0x00ca:
            r2 = r3
        L_0x00cb:
            androidx.core.util.r.o(r2, r0)
            if (r7 != 0) goto L_0x00dd
            java.util.List<V> r7 = r6.f4455b
            if (r7 == 0) goto L_0x003f
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r8 = r6.f4459f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            goto L_0x003a
        L_0x00dd:
            return
        L_0x00de:
            java.util.concurrent.atomic.AtomicInteger r8 = r6.f4457d
            int r8 = r8.decrementAndGet()
            if (r8 < 0) goto L_0x00e7
            goto L_0x00e8
        L_0x00e7:
            r2 = r3
        L_0x00e8:
            androidx.core.util.r.o(r2, r0)
            if (r8 != 0) goto L_0x0103
            java.util.List<V> r8 = r6.f4455b
            if (r8 == 0) goto L_0x00fc
            androidx.concurrent.futures.CallbackToFutureAdapter$a<java.util.List<V>> r0 = r6.f4459f
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r8)
            r0.c(r1)
            goto L_0x0103
        L_0x00fc:
            boolean r8 = r6.isDone()
            androidx.core.util.r.n(r8)
        L_0x0103:
            throw r7
        L_0x0104:
            boolean r7 = r6.f4456c
            java.lang.String r8 = "Future was done before all dependencies completed"
            androidx.core.util.r.o(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.h.e(int, java.util.concurrent.Future):void");
    }

    public boolean isCancelled() {
        return this.f4458e.isCancelled();
    }

    public boolean isDone() {
        return this.f4458e.isDone();
    }
}
