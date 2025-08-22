package io.reactivex.internal.schedulers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    static final String f90258a = "rx2.purge-enabled";

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f90259b;

    /* renamed from: c  reason: collision with root package name */
    static final String f90260c = "rx2.purge-period-seconds";

    /* renamed from: d  reason: collision with root package name */
    public static final int f90261d;

    /* renamed from: e  reason: collision with root package name */
    static final AtomicReference<ScheduledExecutorService> f90262e = new AtomicReference<>();

    /* renamed from: f  reason: collision with root package name */
    static final Map<ScheduledThreadPoolExecutor, Object> f90263f = new ConcurrentHashMap();

    static final class a implements Runnable {
        a() {
        }

        public void run() {
            Iterator it2 = new ArrayList(j.f90263f.keySet()).iterator();
            while (it2.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it2.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    j.f90263f.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    static final class b implements o<String, String> {
        b() {
        }

        /* renamed from: a */
        public String apply(String str) throws Exception {
            return System.getProperty(str);
        }
    }

    static {
        b bVar = new b();
        boolean b10 = b(true, f90258a, true, true, bVar);
        f90259b = b10;
        f90261d = c(b10, f90260c, 1, 1, bVar);
        e();
    }

    private j() {
        throw new IllegalStateException("No instances!");
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        f(f90259b, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    static boolean b(boolean z10, String str, boolean z11, boolean z12, o<String, String> oVar) {
        if (!z10) {
            return z12;
        }
        try {
            String apply = oVar.apply(str);
            return apply == null ? z11 : ok.a.f87262g.equals(apply);
        } catch (Throwable unused) {
            return z11;
        }
    }

    static int c(boolean z10, String str, int i10, int i11, o<String, String> oVar) {
        if (!z10) {
            return i11;
        }
        try {
            String apply = oVar.apply(str);
            return apply == null ? i10 : Integer.parseInt(apply);
        } catch (Throwable unused) {
            return i10;
        }
    }

    public static void d() {
        ScheduledExecutorService andSet = f90262e.getAndSet((Object) null);
        if (andSet != null) {
            andSet.shutdownNow();
        }
        f90263f.clear();
    }

    public static void e() {
        g(f90259b);
    }

    static void f(boolean z10, ScheduledExecutorService scheduledExecutorService) {
        if (z10 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f90263f.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    static void g(boolean z10) {
        if (z10) {
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f90262e;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                    if (androidx.camera.view.o.a(atomicReference, scheduledExecutorService, newScheduledThreadPool)) {
                        a aVar = new a();
                        int i10 = f90261d;
                        newScheduledThreadPool.scheduleAtFixedRate(aVar, (long) i10, (long) i10, TimeUnit.SECONDS);
                        return;
                    }
                    newScheduledThreadPool.shutdownNow();
                } else {
                    return;
                }
            }
        }
    }
}
