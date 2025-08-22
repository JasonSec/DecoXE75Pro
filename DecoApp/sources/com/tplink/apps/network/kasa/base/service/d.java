package com.tplink.apps.network.kasa.base.service;

import com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static List<e> f44208a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private static List<e> f44209b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static Map<String, b> f44210c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicInteger f44211d = new AtomicInteger(0);

    public static final class a implements Comparator<e> {
        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar.weight() - eVar2.weight();
        }
    }

    public static final class b implements Comparator<e> {
        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar2.weight() - eVar.weight();
        }
    }

    private d() {
    }

    private static String b(b bVar) {
        return bVar.getClass().getCanonicalName() + ":" + bVar.hashCode();
    }

    public static com.tplink.apps.network.kasa.base.threadpools.b c() {
        return com.tplink.apps.network.kasa.base.threadpools.a.c();
    }

    public static boolean d() {
        return f44211d.get() == 0;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e() {
        while (f44211d.get() == 1) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    public static int f() {
        return Integer.MAX_VALUE;
    }

    public static int g() {
        return Integer.MIN_VALUE;
    }

    public static int h() {
        return 0;
    }

    public static void i(b bVar) {
        String b10 = b(bVar);
        if (f44210c.get(b10) == null) {
            f44210c.put(b10, bVar);
            return;
        }
        throw new IOTRuntimeException(Integer.valueOf(na.b.f48974d), "Service already registered.");
    }

    public static int j() {
        AtomicInteger atomicInteger = f44211d;
        if (atomicInteger.get() > 1) {
            return atomicInteger.get();
        }
        if (atomicInteger.get() != 0) {
            return o();
        }
        atomicInteger.compareAndSet(0, 1);
        try {
            n();
            k(f44208a);
            k(f44210c.values());
            k(f44209b);
            p();
            atomicInteger.compareAndSet(1, 2);
        } catch (Exception unused) {
            f44211d.compareAndSet(1, 3);
        }
        return f44211d.get();
    }

    private static void k(Collection<? extends b> collection) {
        for (b shutdown : collection) {
            try {
                shutdown.shutdown();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static void l(e eVar) {
        f44209b.add(eVar);
    }

    public static void m(e eVar) {
        f44208a.add(eVar);
    }

    private static void n() {
        Collections.sort(f44208a, new b());
        Collections.sort(f44209b, new a());
    }

    private static int o() {
        Thread thread = new Thread(new c());
        thread.start();
        try {
            thread.wait(300000);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        return f44211d.get();
    }

    private static void p() {
        try {
            com.tplink.apps.network.kasa.base.threadpools.b c10 = c();
            if (c10 == null) {
                return;
            }
            if (c10.c() != null) {
                int i10 = Integer.MAX_VALUE;
                while (i10 > 0) {
                    i10 = c10.c().a();
                    if (i10 != 0) {
                        try {
                            com.tplink.apps.network.kasa.base.threadpools.a.k();
                            Thread.sleep(2000);
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
