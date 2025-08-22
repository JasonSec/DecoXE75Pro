package com.tplink.apps.network.kasa.base.threadpools;

import com.tplink.apps.network.kasa.util.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, ExecutorService> f44212a = new ConcurrentHashMap();

    private a() {
    }

    private static void a(String str) {
        if (g.Z(str)) {
            throw new IllegalArgumentException("key is required");
        }
    }

    private static ExecutorService b(String str) {
        ExecutorService executorService = f44212a.get(str);
        if (executorService == null) {
            return null;
        }
        if (!executorService.isShutdown() && !executorService.isTerminated()) {
            return executorService;
        }
        m(str);
        return null;
    }

    public static b c() {
        b bVar = new b();
        for (String next : f44212a.keySet()) {
            bVar.a(next, f44212a.get(next));
        }
        return bVar;
    }

    public static c d(String str) {
        if (!f44212a.containsKey(str)) {
            return null;
        }
        return new c(str, f44212a.get(str));
    }

    public static ExecutorService e(String str) {
        a(str);
        ExecutorService b10 = b(str);
        if (b10 != null) {
            return b10;
        }
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        l(str, newCachedThreadPool);
        return newCachedThreadPool;
    }

    public static ExecutorService f(String str, int i10) {
        a(str);
        ExecutorService b10 = b(str);
        if (b10 != null) {
            return b10;
        }
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(i10);
        l(str, newFixedThreadPool);
        return newFixedThreadPool;
    }

    public static ScheduledExecutorService g(String str, int i10) {
        a(str);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) b(str);
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(i10);
        l(str, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    public static ScheduledExecutorService h(String str, int i10, ThreadFactory threadFactory) {
        a(str);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) b(str);
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(i10, threadFactory);
        l(str, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    public static ExecutorService i(String str) {
        a(str);
        ExecutorService b10 = b(str);
        if (b10 != null) {
            return b10;
        }
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l(str, newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }

    public static ScheduledExecutorService j(String str) {
        a(str);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) b(str);
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        l(str, newSingleThreadScheduledExecutor);
        return newSingleThreadScheduledExecutor;
    }

    public static void k() {
        for (String next : f44212a.keySet()) {
            new c(next, f44212a.get(next)).a();
        }
    }

    private static void l(String str, ExecutorService executorService) {
        if (f44212a.containsKey(str)) {
            ExecutorService executorService2 = f44212a.get(str);
            if (!executorService2.isShutdown() || !executorService2.isTerminated()) {
                throw new IllegalStateException("Executor service already exists");
            }
        }
        f44212a.put(str, executorService);
    }

    private static ExecutorService m(String str) {
        return f44212a.remove(str);
    }

    public static void n(String str) {
        a(str);
        ExecutorService b10 = b(str);
        if (b10 != null) {
            b10.shutdown();
            m(str);
        }
    }

    public static void o() {
        for (ExecutorService shutdown : f44212a.values()) {
            shutdown.shutdown();
        }
    }

    public static void p() {
        for (ExecutorService shutdown : f44212a.values()) {
            shutdown.shutdown();
        }
    }

    public static void q(String str) {
        a(str);
        ExecutorService b10 = b(str);
        if (b10 != null) {
            b10.shutdownNow();
            m(str);
        }
    }
}
