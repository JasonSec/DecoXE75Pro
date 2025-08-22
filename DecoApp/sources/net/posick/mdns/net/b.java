package net.posick.mdns.net;

import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.utils.c;
import org.xbill.DNS.Options;

public abstract class b implements Runnable, Closeable {

    /* renamed from: l  reason: collision with root package name */
    public static final int f93170l = 1500;

    /* renamed from: m  reason: collision with root package name */
    public static final int f93171m = 2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f93172n = 10;

    /* renamed from: o  reason: collision with root package name */
    public static final int f93173o = 100000;

    /* renamed from: p  reason: collision with root package name */
    protected static final Logger f93174p = c.c(b.class.getName(), Options.check("mdns_network_verbose") || Options.check("network_verbose") || Options.check("mdns_verbose") || Options.check("dns_verbose") || Options.check("verbose"));

    /* renamed from: a  reason: collision with root package name */
    protected net.posick.mdns.utils.b f93175a = net.posick.mdns.utils.b.f();

    /* renamed from: b  reason: collision with root package name */
    protected InetAddress f93176b;

    /* renamed from: c  reason: collision with root package name */
    protected InetAddress f93177c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f93178d;

    /* renamed from: e  reason: collision with root package name */
    protected int f93179e;

    /* renamed from: f  reason: collision with root package name */
    protected int f93180f = 1500;

    /* renamed from: g  reason: collision with root package name */
    protected transient boolean f93181g;

    /* renamed from: h  reason: collision with root package name */
    protected d f93182h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f93183i;

    /* renamed from: j  reason: collision with root package name */
    protected Thread f93184j;

    /* renamed from: k  reason: collision with root package name */
    private ScheduledFuture<?> f93185k;

    class a implements Runnable {
        a() {
        }

        public void run() {
            if (!b.this.f93181g) {
                long currentTimeMillis = System.currentTimeMillis();
                long a10 = C0587b.f93187c;
                boolean G = b.this.G();
                if (currentTimeMillis > 100000 + a10) {
                    String str = "Network Processor has not received a mDNS packet in " + (((double) (currentTimeMillis - a10)) / 1000.0d) + " seconds";
                    if (!b.this.f93175a.d()) {
                        str = str + " - NetworkProcessorExecutor has shutdown!";
                    }
                    b.f93174p.logp(Level.WARNING, getClass().getPackage().getName() + ".ThreadMonitor", "run", str);
                }
                if (!G) {
                    b.f93174p.logp(Level.WARNING, getClass().getPackage().getName() + ".ThreadMonitor", "run", "NetworkProcessor is NOT operational, closing it!");
                    try {
                        b.this.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: net.posick.mdns.net.b$b  reason: collision with other inner class name */
    protected static class C0587b implements Runnable {
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public static long f93187c = -1;

        /* renamed from: a  reason: collision with root package name */
        private final c[] f93188a;

        /* renamed from: b  reason: collision with root package name */
        d f93189b;

        protected C0587b(d dVar, c... cVarArr) {
            this.f93189b = dVar;
            this.f93188a = cVarArr;
            if (f93187c <= 0) {
                f93187c = System.currentTimeMillis();
            }
        }

        public void run() {
            b.f93174p.logp(Level.FINE, getClass().getName(), "run", "Running " + this.f93188a.length + " on a single thread");
            f93187c = System.currentTimeMillis();
            d dVar = this.f93189b;
            for (c cVar : this.f93188a) {
                try {
                    Logger logger = b.f93174p;
                    Level level = Level.FINE;
                    if (logger.isLoggable(level)) {
                        double d10 = cVar.f93195e.d(TimeUnit.MILLISECONDS);
                        logger.logp(level, getClass().getName(), "run", "NetworkProcessor took " + d10 + " milliseconds to start packet " + cVar.f93194d + com.alibaba.android.arouter.utils.b.f17338h);
                        net.posick.mdns.utils.a.a();
                        logger.logp(level, getClass().getName(), "run", "-----> Dispatching Packet " + cVar.f93194d + " <-----");
                    }
                    dVar.a(cVar);
                    if (logger.isLoggable(level)) {
                        logger.logp(level, getClass().getName(), "run", "Packet " + cVar.f93194d + " took " + net.posick.mdns.utils.a.b(TimeUnit.MILLISECONDS) + " milliseconds to be dispatched to Listeners.");
                    }
                } catch (Throwable th2) {
                    b.f93174p.log(Level.WARNING, "Error dispatching data packet - " + th2.getMessage(), th2);
                }
            }
        }
    }

    public b(InetAddress inetAddress, InetAddress inetAddress2, int i10, d dVar) throws IOException {
        boolean z10 = false;
        this.f93181g = false;
        this.f93183i = false;
        this.f93184j = null;
        this.f93183i = Options.check("mdns_network_thread_monitor");
        j(inetAddress);
        this.f93177c = inetAddress2;
        l(i10);
        if (inetAddress.getAddress().length == inetAddress2.getAddress().length) {
            this.f93178d = inetAddress2.getAddress().length > 4 ? true : z10;
            this.f93182h = dVar;
            return;
        }
        throw new IOException("Interface Address and bind address bust be the same IP specifciation!");
    }

    public boolean G() {
        return !this.f93181g && this.f93175a.d();
    }

    public boolean G0() {
        return !this.f93178d;
    }

    public boolean Z2() {
        return this.f93178d;
    }

    public InetAddress a() {
        return this.f93177c;
    }

    public InetAddress c() {
        return this.f93176b;
    }

    public void close() throws IOException {
        ScheduledFuture<?> scheduledFuture = this.f93185k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.f93181g = true;
    }

    public int e() {
        return this.f93180f;
    }

    public int g() {
        return this.f93179e;
    }

    public abstract void h(byte[] bArr) throws IOException;

    public void j(InetAddress inetAddress) {
        this.f93176b = inetAddress;
    }

    public void l(int i10) {
        this.f93179e = i10;
    }

    public void m() {
        this.f93181g = false;
        if (this.f93183i) {
            this.f93185k = this.f93175a.g(new a(), 1, TimeUnit.SECONDS);
        }
        Thread thread = new Thread(this);
        thread.setName("NetworkProcessor IO Read Thread");
        thread.setPriority(7);
        thread.setDaemon(true);
        thread.start();
        this.f93184j = thread;
    }
}
