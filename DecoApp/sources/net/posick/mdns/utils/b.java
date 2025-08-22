package net.posick.mdns.utils;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.xbill.DNS.Options;

public class b {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f93209d = c.c(b.class.getName(), Options.check("executors"));

    /* renamed from: e  reason: collision with root package name */
    public static final int f93210e = 7;

    /* renamed from: f  reason: collision with root package name */
    public static final int f93211f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f93212g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    public static final int f93213h = 10000;

    /* renamed from: i  reason: collision with root package name */
    public static final int f93214i = 50;

    /* renamed from: j  reason: collision with root package name */
    public static final int f93215j = 5;

    /* renamed from: k  reason: collision with root package name */
    public static final int f93216k = 5;

    /* renamed from: l  reason: collision with root package name */
    public static final int f93217l = Integer.MAX_VALUE;

    /* renamed from: m  reason: collision with root package name */
    public static final int f93218m = 10000;

    /* renamed from: n  reason: collision with root package name */
    public static final int f93219n = 5;

    /* renamed from: o  reason: collision with root package name */
    public static final int f93220o = 5;

    /* renamed from: p  reason: collision with root package name */
    public static final int f93221p = 5;

    /* renamed from: q  reason: collision with root package name */
    public static final int f93222q = Integer.MAX_VALUE;

    /* renamed from: r  reason: collision with root package name */
    public static final int f93223r = 10000;

    /* renamed from: s  reason: collision with root package name */
    public static final TimeUnit f93224s = TimeUnit.MILLISECONDS;

    /* renamed from: t  reason: collision with root package name */
    private static b f93225t;

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f93226a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadPoolExecutor f93227b;

    /* renamed from: c  reason: collision with root package name */
    private final ThreadPoolExecutor f93228c;

    class a implements ThreadFactory {
        a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "mDNS Scheduled Thread");
            thread.setDaemon(true);
            int i10 = 5;
            try {
                String value = Options.value("mdns_scheduled_thread_priority");
                if (value == null || value.length() == 0) {
                    value = Options.value("mdns_thread_priority");
                }
                if (value != null && value.length() == 0) {
                    i10 = Integer.parseInt(value);
                }
            } catch (Exception unused) {
            }
            thread.setPriority(i10);
            thread.setContextClassLoader(getClass().getClassLoader());
            return thread;
        }
    }

    /* renamed from: net.posick.mdns.utils.b$b  reason: collision with other inner class name */
    class C0589b implements ThreadFactory {
        C0589b() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "mDNS Cached Thread");
            thread.setDaemon(true);
            int i10 = 5;
            try {
                String value = Options.value("mdns_cached_thread_priority");
                if (value == null || value.length() == 0) {
                    value = Options.value("mdns_thread_priority");
                }
                if (value != null && value.length() == 0) {
                    i10 = Integer.parseInt(value);
                }
            } catch (Exception unused) {
            }
            thread.setPriority(i10);
            thread.setContextClassLoader(net.posick.mdns.net.b.class.getClassLoader());
            return thread;
        }
    }

    class c implements RejectedExecutionHandler {
        c() {
        }

        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Logger logger = b.f93209d;
            Level level = Level.WARNING;
            String name = getClass().getName();
            logger.logp(level, name, "net.posick.mDNS.utils.RejectedExecutionHandler", "rejectedExecution", "Network Processing Queue Rejected Packet it is FULL. [size: " + threadPoolExecutor.getQueue().size() + "]");
        }
    }

    class d implements ThreadFactory {
        d() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Network Queue Processing Thread");
            thread.setDaemon(true);
            int i10 = 7;
            try {
                String value = Options.value("mdns_network_thread_priority");
                if (value == null || value.length() == 0) {
                    value = Options.value("mdns_thread_priority");
                }
                if (value != null && value.length() == 0) {
                    int parseInt = Integer.parseInt(value);
                }
                i10 = Integer.parseInt(value);
            } catch (Exception unused) {
            }
            thread.setPriority(i10);
            thread.setContextClassLoader(net.posick.mdns.net.b.class.getClassLoader());
            return thread;
        }
    }

    class e implements RejectedExecutionHandler {
        e() {
        }

        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            threadPoolExecutor.getThreadFactory().newThread(runnable).start();
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private b() {
        /*
            r17 = this;
            r0 = r17
            java.lang.String r1 = "mdns_thread_queue_size"
            java.lang.String r2 = "mdns_cached_thread_queue_size"
            r17.<init>()
            net.posick.mdns.utils.b$a r3 = new net.posick.mdns.utils.b$a
            r3.<init>()
            r4 = 5
            java.util.concurrent.ScheduledExecutorService r3 = java.util.concurrent.Executors.newScheduledThreadPool(r4, r3)
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = (java.util.concurrent.ScheduledThreadPoolExecutor) r3
            r0.f93226a = r3
            java.lang.String r5 = "mdns_scheduled_core_threads"
            java.lang.String r5 = org.xbill.DNS.Options.value(r5)
            if (r5 == 0) goto L_0x0030
            int r6 = r5.length()
            if (r6 < 0) goto L_0x0030
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ NumberFormatException -> 0x0030 }
            int r5 = r5.intValue()     // Catch:{ NumberFormatException -> 0x0030 }
            r3.setCorePoolSize(r5)     // Catch:{ NumberFormatException -> 0x0030 }
        L_0x0030:
            java.lang.String r3 = "mdns_scheduled_max_threads"
            java.lang.String r3 = org.xbill.DNS.Options.value(r3)
            if (r3 == 0) goto L_0x004b
            int r5 = r3.length()
            if (r5 <= 0) goto L_0x004b
            java.util.concurrent.ScheduledThreadPoolExecutor r5 = r0.f93226a     // Catch:{ NumberFormatException -> 0x004b }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x004b }
            int r3 = r3.intValue()     // Catch:{ NumberFormatException -> 0x004b }
            r5.setMaximumPoolSize(r3)     // Catch:{ NumberFormatException -> 0x004b }
        L_0x004b:
            java.lang.String r3 = "mdns_scheduled_thread_ttl"
            java.lang.String r3 = org.xbill.DNS.Options.value(r3)
            r5 = 10000(0x2710, double:4.9407E-320)
            if (r3 == 0) goto L_0x006c
            int r7 = r3.length()
            if (r7 <= 0) goto L_0x006c
            java.util.concurrent.ScheduledThreadPoolExecutor r7 = r0.f93226a     // Catch:{ NumberFormatException -> 0x0073 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x0073 }
            int r3 = r3.intValue()     // Catch:{ NumberFormatException -> 0x0073 }
            long r8 = (long) r3     // Catch:{ NumberFormatException -> 0x0073 }
            java.util.concurrent.TimeUnit r3 = f93224s     // Catch:{ NumberFormatException -> 0x0073 }
            r7.setKeepAliveTime(r8, r3)     // Catch:{ NumberFormatException -> 0x0073 }
            goto L_0x0073
        L_0x006c:
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = r0.f93226a
            java.util.concurrent.TimeUnit r7 = f93224s
            r3.setKeepAliveTime(r5, r7)
        L_0x0073:
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = r0.f93226a
            r7 = 1
            r3.allowCoreThreadTimeOut(r7)
            java.lang.String r3 = org.xbill.DNS.Options.value(r2)     // Catch:{ Exception -> 0x0096 }
            if (r3 == 0) goto L_0x0085
            int r8 = r3.length()     // Catch:{ Exception -> 0x0096 }
            if (r8 != 0) goto L_0x0089
        L_0x0085:
            java.lang.String r3 = org.xbill.DNS.Options.value(r1)     // Catch:{ Exception -> 0x0096 }
        L_0x0089:
            if (r3 == 0) goto L_0x0096
            int r8 = r3.length()     // Catch:{ Exception -> 0x0096 }
            if (r8 <= 0) goto L_0x0096
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ Exception -> 0x0096 }
            r4 = r3
        L_0x0096:
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor
            r9 = 5
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 10000(0x2710, double:4.9407E-320)
            java.util.concurrent.TimeUnit r13 = f93224s
            java.util.concurrent.ArrayBlockingQueue r14 = new java.util.concurrent.ArrayBlockingQueue
            r14.<init>(r4)
            net.posick.mdns.utils.b$b r15 = new net.posick.mdns.utils.b$b
            r15.<init>()
            net.posick.mdns.utils.b$c r4 = new net.posick.mdns.utils.b$c
            r4.<init>()
            r8 = r3
            r16 = r4
            r8.<init>(r9, r10, r11, r13, r14, r15, r16)
            r0.f93227b = r3
            java.lang.String r4 = "mdns_executor_core_threads"
            java.lang.String r4 = org.xbill.DNS.Options.value(r4)
            if (r4 == 0) goto L_0x00d0
            int r8 = r4.length()
            if (r8 < 0) goto L_0x00d0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00d0 }
            int r4 = r4.intValue()     // Catch:{ NumberFormatException -> 0x00d0 }
            r3.setCorePoolSize(r4)     // Catch:{ NumberFormatException -> 0x00d0 }
        L_0x00d0:
            java.lang.String r3 = "mdns_executor_max_threads"
            java.lang.String r3 = org.xbill.DNS.Options.value(r3)
            if (r3 == 0) goto L_0x00eb
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x00eb
            java.util.concurrent.ThreadPoolExecutor r4 = r0.f93227b     // Catch:{ NumberFormatException -> 0x00eb }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x00eb }
            int r3 = r3.intValue()     // Catch:{ NumberFormatException -> 0x00eb }
            r4.setMaximumPoolSize(r3)     // Catch:{ NumberFormatException -> 0x00eb }
        L_0x00eb:
            java.lang.String r3 = "mdns_executor_thread_ttl"
            java.lang.String r3 = org.xbill.DNS.Options.value(r3)
            if (r3 == 0) goto L_0x010a
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x010a
            java.util.concurrent.ThreadPoolExecutor r4 = r0.f93227b     // Catch:{ NumberFormatException -> 0x0111 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x0111 }
            int r3 = r3.intValue()     // Catch:{ NumberFormatException -> 0x0111 }
            long r8 = (long) r3     // Catch:{ NumberFormatException -> 0x0111 }
            java.util.concurrent.TimeUnit r3 = f93224s     // Catch:{ NumberFormatException -> 0x0111 }
            r4.setKeepAliveTime(r8, r3)     // Catch:{ NumberFormatException -> 0x0111 }
            goto L_0x0111
        L_0x010a:
            java.util.concurrent.ThreadPoolExecutor r3 = r0.f93227b
            java.util.concurrent.TimeUnit r4 = f93224s
            r3.setKeepAliveTime(r5, r4)
        L_0x0111:
            java.util.concurrent.ThreadPoolExecutor r3 = r0.f93227b
            r3.allowCoreThreadTimeOut(r7)
            r3 = 50
            java.lang.String r2 = org.xbill.DNS.Options.value(r2)     // Catch:{  }
            if (r2 == 0) goto L_0x0124
            int r4 = r2.length()     // Catch:{  }
            if (r4 != 0) goto L_0x0128
        L_0x0124:
            java.lang.String r2 = org.xbill.DNS.Options.value(r1)     // Catch:{  }
        L_0x0128:
            if (r2 == 0) goto L_0x0135
            int r1 = r2.length()     // Catch:{  }
            if (r1 <= 0) goto L_0x0135
            int r1 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x0135 }
            r3 = r1
        L_0x0135:
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            r9 = 5
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 10000(0x2710, double:4.9407E-320)
            java.util.concurrent.TimeUnit r13 = f93224s
            java.util.concurrent.ArrayBlockingQueue r14 = new java.util.concurrent.ArrayBlockingQueue
            r14.<init>(r3)
            net.posick.mdns.utils.b$d r15 = new net.posick.mdns.utils.b$d
            r15.<init>()
            r8 = r1
            r8.<init>(r9, r10, r11, r13, r14, r15)
            r0.f93228c = r1
            net.posick.mdns.utils.b$e r2 = new net.posick.mdns.utils.b$e
            r2.<init>()
            r1.setRejectedExecutionHandler(r2)
            java.lang.String r2 = "mdns_network_core_threads"
            java.lang.String r2 = org.xbill.DNS.Options.value(r2)
            if (r2 == 0) goto L_0x0170
            int r3 = r2.length()
            if (r3 < 0) goto L_0x0170
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x0170 }
            int r2 = r2.intValue()     // Catch:{ NumberFormatException -> 0x0170 }
            r1.setCorePoolSize(r2)     // Catch:{ NumberFormatException -> 0x0170 }
        L_0x0170:
            java.lang.String r1 = "mdns_network_max_threads"
            java.lang.String r1 = org.xbill.DNS.Options.value(r1)
            if (r1 == 0) goto L_0x018b
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x018b
            java.util.concurrent.ThreadPoolExecutor r2 = r0.f93228c     // Catch:{ NumberFormatException -> 0x018b }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x018b }
            int r1 = r1.intValue()     // Catch:{ NumberFormatException -> 0x018b }
            r2.setMaximumPoolSize(r1)     // Catch:{ NumberFormatException -> 0x018b }
        L_0x018b:
            java.lang.String r1 = "mdns_network_thread_ttl"
            java.lang.String r1 = org.xbill.DNS.Options.value(r1)
            if (r1 == 0) goto L_0x01aa
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x01aa
            java.util.concurrent.ThreadPoolExecutor r2 = r0.f93228c     // Catch:{ NumberFormatException -> 0x01b1 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x01b1 }
            int r1 = r1.intValue()     // Catch:{ NumberFormatException -> 0x01b1 }
            long r3 = (long) r1     // Catch:{ NumberFormatException -> 0x01b1 }
            java.util.concurrent.TimeUnit r1 = f93224s     // Catch:{ NumberFormatException -> 0x01b1 }
            r2.setKeepAliveTime(r3, r1)     // Catch:{ NumberFormatException -> 0x01b1 }
            goto L_0x01b1
        L_0x01aa:
            java.util.concurrent.ThreadPoolExecutor r1 = r0.f93227b
            java.util.concurrent.TimeUnit r2 = f93224s
            r1.setKeepAliveTime(r5, r2)
        L_0x01b1:
            java.util.concurrent.ThreadPoolExecutor r1 = r0.f93228c
            r1.allowCoreThreadTimeOut(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.utils.b.<init>():void");
    }

    public static b f() {
        if (f93225t == null) {
            f93225t = new b();
        }
        return f93225t;
    }

    public void a(Runnable runnable) {
        this.f93227b.execute(runnable);
    }

    public void b(Runnable runnable) {
        this.f93228c.execute(runnable);
    }

    public boolean c() {
        return !this.f93227b.isShutdown() && !this.f93227b.isTerminated() && !this.f93227b.isTerminating();
    }

    public boolean d() {
        return !this.f93228c.isShutdown() && !this.f93228c.isTerminated() && !this.f93228c.isTerminating();
    }

    public boolean e() {
        return !this.f93226a.isShutdown() && !this.f93226a.isTerminated() && !this.f93226a.isTerminating();
    }

    public ScheduledFuture<?> g(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f93226a.schedule(runnable, j10, timeUnit);
    }

    public ScheduledFuture<?> h(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.f93226a.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
    }

    public ScheduledFuture<?> i(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.f93226a.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
    }
}
