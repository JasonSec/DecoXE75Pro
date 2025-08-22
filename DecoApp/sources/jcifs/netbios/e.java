package jcifs.netbios;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jcifs.ResolverType;
import jcifs.RuntimeCIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.o;
import tl.p;

public class e implements Runnable, o {

    /* renamed from: w  reason: collision with root package name */
    private static final int f91608w = 137;

    /* renamed from: x  reason: collision with root package name */
    static final byte[] f91609x = {0, 0, 0, 0, 0, 0};

    /* renamed from: y  reason: collision with root package name */
    private static final Logger f91610y = LoggerFactory.getLogger((Class<?>) e.class);

    /* renamed from: a  reason: collision with root package name */
    private final Object f91611a;

    /* renamed from: b  reason: collision with root package name */
    private int f91612b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<b, b> f91613c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<b> f91614d;

    /* renamed from: e  reason: collision with root package name */
    private int f91615e;

    /* renamed from: f  reason: collision with root package name */
    private int f91616f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f91617g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f91618h;

    /* renamed from: i  reason: collision with root package name */
    private DatagramSocket f91619i;

    /* renamed from: j  reason: collision with root package name */
    private DatagramPacket f91620j;

    /* renamed from: k  reason: collision with root package name */
    private DatagramPacket f91621k;

    /* renamed from: l  reason: collision with root package name */
    private Map<Integer, f> f91622l;

    /* renamed from: m  reason: collision with root package name */
    private Thread f91623m;

    /* renamed from: n  reason: collision with root package name */
    private int f91624n;

    /* renamed from: o  reason: collision with root package name */
    private List<ResolverType> f91625o;

    /* renamed from: p  reason: collision with root package name */
    private InetAddress f91626p;

    /* renamed from: q  reason: collision with root package name */
    private InetAddress f91627q;

    /* renamed from: r  reason: collision with root package name */
    private tl.d f91628r;

    /* renamed from: s  reason: collision with root package name */
    private g f91629s;

    /* renamed from: t  reason: collision with root package name */
    private a f91630t;

    /* renamed from: u  reason: collision with root package name */
    private b f91631u;

    /* renamed from: v  reason: collision with root package name */
    private g f91632v;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f91633a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                jcifs.ResolverType[] r0 = jcifs.ResolverType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f91633a = r0
                jcifs.ResolverType r1 = jcifs.ResolverType.RESOLVER_LMHOSTS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f91633a     // Catch:{ NoSuchFieldError -> 0x001d }
                jcifs.ResolverType r1 = jcifs.ResolverType.RESOLVER_WINS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f91633a     // Catch:{ NoSuchFieldError -> 0x0028 }
                jcifs.ResolverType r1 = jcifs.ResolverType.RESOLVER_BCAST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f91633a     // Catch:{ NoSuchFieldError -> 0x0033 }
                jcifs.ResolverType r1 = jcifs.ResolverType.RESOLVER_DNS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.a.<clinit>():void");
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        b f91634a;

        /* renamed from: b  reason: collision with root package name */
        g f91635b;

        /* renamed from: c  reason: collision with root package name */
        long f91636c;

        b(b bVar, g gVar, long j10) {
            this.f91634a = bVar;
            this.f91635b = gVar;
            this.f91636c = j10;
        }
    }

    static class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private d f91637a;

        /* renamed from: b  reason: collision with root package name */
        private String f91638b;

        /* renamed from: c  reason: collision with root package name */
        private String f91639c;

        /* renamed from: d  reason: collision with root package name */
        private int f91640d;

        /* renamed from: e  reason: collision with root package name */
        private p f91641e = null;

        /* renamed from: f  reason: collision with root package name */
        private InetAddress f91642f;

        /* renamed from: g  reason: collision with root package name */
        private UnknownHostException f91643g;

        /* renamed from: h  reason: collision with root package name */
        private tl.d f91644h;

        c(d dVar, String str, int i10, String str2, InetAddress inetAddress, tl.d dVar2) {
            super("JCIFS-QueryThread: " + str);
            this.f91637a = dVar;
            this.f91638b = str;
            this.f91640d = i10;
            this.f91639c = str2;
            this.f91642f = inetAddress;
            this.f91644h = dVar2;
        }

        public p a() {
            return this.f91641e;
        }

        public UnknownHostException b() {
            return this.f91643g;
        }

        /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
                tl.d r0 = r5.f91644h     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                tl.o r0 = r0.g()     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                java.lang.String r1 = r5.f91638b     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                int r2 = r5.f91640d     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                java.lang.String r3 = r5.f91639c     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                java.net.InetAddress r4 = r5.f91642f     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                tl.p r0 = r0.l(r1, r2, r3, r4)     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                r5.f91641e = r0     // Catch:{ UnknownHostException -> 0x0048, Exception -> 0x0029 }
                jcifs.netbios.e$d r0 = r5.f91637a
                monitor-enter(r0)
                jcifs.netbios.e$d r1 = r5.f91637a     // Catch:{ all -> 0x0024 }
                int r2 = r1.f91645a     // Catch:{ all -> 0x0024 }
                int r2 = r2 + -1
                r1.f91645a = r2     // Catch:{ all -> 0x0024 }
                r1.notify()     // Catch:{ all -> 0x0024 }
                monitor-exit(r0)     // Catch:{ all -> 0x0024 }
                goto L_0x005a
            L_0x0024:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0024 }
                throw r1
            L_0x0027:
                r0 = move-exception
                goto L_0x005e
            L_0x0029:
                r0 = move-exception
                java.net.UnknownHostException r1 = new java.net.UnknownHostException     // Catch:{ all -> 0x0027 }
                java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0027 }
                r1.<init>(r0)     // Catch:{ all -> 0x0027 }
                r5.f91643g = r1     // Catch:{ all -> 0x0027 }
                jcifs.netbios.e$d r0 = r5.f91637a
                monitor-enter(r0)
                jcifs.netbios.e$d r1 = r5.f91637a     // Catch:{ all -> 0x0045 }
                int r2 = r1.f91645a     // Catch:{ all -> 0x0045 }
                int r2 = r2 + -1
                r1.f91645a = r2     // Catch:{ all -> 0x0045 }
                r1.notify()     // Catch:{ all -> 0x0045 }
                monitor-exit(r0)     // Catch:{ all -> 0x0045 }
                goto L_0x005a
            L_0x0045:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0045 }
                throw r1
            L_0x0048:
                r0 = move-exception
                r5.f91643g = r0     // Catch:{ all -> 0x0027 }
                jcifs.netbios.e$d r0 = r5.f91637a
                monitor-enter(r0)
                jcifs.netbios.e$d r1 = r5.f91637a     // Catch:{ all -> 0x005b }
                int r2 = r1.f91645a     // Catch:{ all -> 0x005b }
                int r2 = r2 + -1
                r1.f91645a = r2     // Catch:{ all -> 0x005b }
                r1.notify()     // Catch:{ all -> 0x005b }
                monitor-exit(r0)     // Catch:{ all -> 0x005b }
            L_0x005a:
                return
            L_0x005b:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x005b }
                throw r1
            L_0x005e:
                jcifs.netbios.e$d r1 = r5.f91637a
                monitor-enter(r1)
                jcifs.netbios.e$d r2 = r5.f91637a     // Catch:{ all -> 0x006e }
                int r3 = r2.f91645a     // Catch:{ all -> 0x006e }
                int r3 = r3 + -1
                r2.f91645a = r3     // Catch:{ all -> 0x006e }
                r2.notify()     // Catch:{ all -> 0x006e }
                monitor-exit(r1)     // Catch:{ all -> 0x006e }
                throw r0
            L_0x006e:
                r0 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x006e }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.c.run():void");
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        int f91645a;

        d(int i10) {
            this.f91645a = i10;
        }
    }

    e(int i10, InetAddress inetAddress, tl.d dVar) {
        this.f91611a = new Object();
        this.f91612b = 0;
        this.f91613c = new HashMap();
        this.f91614d = new HashSet();
        this.f91622l = new HashMap();
        this.f91624n = 0;
        this.f91625o = new ArrayList();
        this.f91630t = new a();
        this.f91615e = i10;
        this.f91626p = inetAddress;
        this.f91628r = dVar;
        this.f91627q = dVar.b().O();
        this.f91617g = new byte[dVar.b().y0()];
        this.f91618h = new byte[dVar.b().T()];
        this.f91621k = new DatagramPacket(this.f91617g, dVar.b().y0(), this.f91627q, 137);
        this.f91620j = new DatagramPacket(this.f91618h, dVar.b().T());
        this.f91625o = dVar.b().V();
        O(dVar);
    }

    public e(tl.d dVar) {
        this(dVar.b().I(), dVar.b().N(), dVar);
    }

    private void O(tl.d dVar) {
        this.f91631u = new b(dVar.b(), "0.0.0.0", 0, (String) null);
        g gVar = new g(this.f91631u, 0, false, 0);
        this.f91632v = gVar;
        Map<b, b> map = this.f91613c;
        b bVar = this.f91631u;
        map.put(bVar, new b(bVar, gVar, -1));
        InetAddress N = dVar.b().N();
        if (N == null) {
            try {
                N = InetAddress.getLocalHost();
            } catch (UnknownHostException unused) {
                try {
                    N = InetAddress.getByName("127.0.0.1");
                } catch (UnknownHostException e10) {
                    throw new RuntimeCIFSException((Throwable) e10);
                }
            }
        }
        String H = dVar.b().H();
        if (H == null || H.length() == 0) {
            byte[] address = N.getAddress();
            H = "JCIFS" + (address[2] & 255) + "_" + (address[3] & 255) + "_" + jcifs.util.e.c((int) (Math.random() * 255.0d), 2);
        }
        b bVar2 = new b(dVar.b(), H, 0, dVar.b().Q());
        g gVar2 = new g(bVar2, N.hashCode(), false, 0, false, false, true, false, f91609x);
        this.f91629s = gVar2;
        p(bVar2, gVar2, -1);
    }

    private static void P(c cVar) {
        try {
            cVar.interrupt();
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    private static boolean Q(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    private static void S(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    private void X(b bVar) {
        synchronized (this.f91614d) {
            this.f91614d.remove(bVar);
            this.f91614d.notifyAll();
        }
    }

    private static void Y(c cVar, c cVar2) {
        P(cVar);
        S(cVar);
        P(cVar2);
        S(cVar2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        r0 = z(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002f, code lost:
        if (r0 != null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        r1 = r4.f91614d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r4.f91614d.add(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x003e, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Object r(jcifs.netbios.b r5) {
        /*
            r4 = this;
            java.util.Set<jcifs.netbios.b> r0 = r4.f91614d
            monitor-enter(r0)
            java.util.Set<jcifs.netbios.b> r1 = r4.f91614d     // Catch:{ all -> 0x003f }
            boolean r1 = r1.contains(r5)     // Catch:{ all -> 0x003f }
            if (r1 != 0) goto L_0x0013
            java.util.Set<jcifs.netbios.b> r1 = r4.f91614d     // Catch:{ all -> 0x003f }
            r1.add(r5)     // Catch:{ all -> 0x003f }
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            r5 = 0
            return r5
        L_0x0013:
            java.util.Set<jcifs.netbios.b> r1 = r4.f91614d     // Catch:{ all -> 0x003f }
            boolean r1 = r1.contains(r5)     // Catch:{ all -> 0x003f }
            if (r1 == 0) goto L_0x002a
            java.util.Set<jcifs.netbios.b> r1 = r4.f91614d     // Catch:{ InterruptedException -> 0x0021 }
            r1.wait()     // Catch:{ InterruptedException -> 0x0021 }
            goto L_0x0013
        L_0x0021:
            r1 = move-exception
            org.slf4j.Logger r2 = f91610y     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "Interrupted"
            r2.trace((java.lang.String) r3, (java.lang.Throwable) r1)     // Catch:{ all -> 0x003f }
            goto L_0x0013
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            jcifs.netbios.g r0 = r4.z(r5)
            if (r0 != 0) goto L_0x003e
            java.util.Set<jcifs.netbios.b> r1 = r4.f91614d
            monitor-enter(r1)
            java.util.Set<jcifs.netbios.b> r2 = r4.f91614d     // Catch:{ all -> 0x003b }
            r2.add(r5)     // Catch:{ all -> 0x003b }
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            goto L_0x003e
        L_0x003b:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            throw r5
        L_0x003e:
            return r0
        L_0x003f:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.r(jcifs.netbios.b):java.lang.Object");
    }

    public a A() {
        return this.f91630t;
    }

    /* renamed from: B */
    public g a() {
        return this.f91629s;
    }

    /* renamed from: C */
    public b k() {
        g gVar = this.f91629s;
        if (gVar != null) {
            return gVar.f91680a;
        }
        return null;
    }

    /* renamed from: D */
    public g[] e(String str) throws UnknownHostException {
        return m(b(str, 0, (String) null));
    }

    /* renamed from: E */
    public g[] f(String str, int i10, String str2) throws UnknownHostException {
        return m(b(str, i10, str2));
    }

    /* renamed from: F */
    public g[] m(p pVar) throws UnknownHostException {
        String str;
        try {
            g[] L = n(pVar);
            q(L);
            return L;
        } catch (UnknownHostException unused) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("no name with type 0x");
            sb2.append(jcifs.util.e.c(pVar.a(), 2));
            if (pVar.getName().b() == null || pVar.getName().b().isEmpty()) {
                str = " with no scope";
            } else {
                str = " with scope " + pVar.getName().b();
            }
            sb2.append(str);
            sb2.append(" for host ");
            sb2.append(pVar.g());
            throw new UnknownHostException(sb2.toString());
        }
    }

    /* renamed from: G */
    public g[] d(String str, int i10, String str2, InetAddress inetAddress) throws UnknownHostException {
        return u(new b(this.f91628r.b(), str, i10, str2), inetAddress);
    }

    /* renamed from: H */
    public g i(String str) throws UnknownHostException {
        return b(str, 0, (String) null);
    }

    /* renamed from: I */
    public g b(String str, int i10, String str2) throws UnknownHostException {
        return l(str, i10, str2, (InetAddress) null);
    }

    /* renamed from: J */
    public g l(String str, int i10, String str2, InetAddress inetAddress) throws UnknownHostException {
        if (str == null || str.length() == 0) {
            return a();
        }
        b bVar = new b(this.f91628r.b(), str, i10, str2);
        if (!Character.isDigit(str.charAt(0))) {
            return s(bVar, inetAddress);
        }
        char[] charArray = str.toCharArray();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < charArray.length) {
            char c10 = charArray[i11];
            if (c10 < '0' || c10 > '9') {
                return s(bVar, inetAddress);
            }
            int i14 = 0;
            while (c10 != '.') {
                if (c10 < '0' || c10 > '9') {
                    return s(bVar, inetAddress);
                }
                i14 = ((i14 * 10) + c10) - 48;
                i11++;
                if (i11 >= charArray.length) {
                    break;
                }
                c10 = charArray[i11];
            }
            if (i14 > 255) {
                return s(bVar, inetAddress);
            }
            i13 = (i13 << 8) + i14;
            i12++;
            i11++;
        }
        return (i12 != 4 || str.endsWith(com.alibaba.android.arouter.utils.b.f17338h)) ? s(bVar, inetAddress) : new g(c(), i13, false, 0);
    }

    /* access modifiers changed from: package-private */
    public int K() {
        int i10 = this.f91624n + 1;
        this.f91624n = i10;
        if ((i10 & 65535) == 0) {
            this.f91624n = 1;
        }
        return this.f91624n;
    }

    /* renamed from: L */
    public g[] n(p pVar) throws UnknownHostException {
        i iVar = new i(this.f91628r.b(), (g) pVar.unwrap(g.class));
        int i10 = 0;
        h hVar = new h(this.f91628r.b(), new b(this.f91628r.b(), g.f91672l, 0, (String) null));
        hVar.f91670y = pVar.e();
        int B0 = this.f91628r.b().B0();
        while (true) {
            int i11 = B0 - 1;
            if (B0 > 0) {
                try {
                    U(hVar, iVar, this.f91628r.b().e0());
                    if (!iVar.f91655j || iVar.f91650e != 0) {
                        B0 = i11;
                    } else {
                        int hashCode = hVar.f91670y.hashCode();
                        while (true) {
                            g[] gVarArr = iVar.f91691a0;
                            if (i10 >= gVarArr.length) {
                                return gVarArr;
                            }
                            gVarArr[i10].f91680a.f91606d = hashCode;
                            i10++;
                        }
                    }
                } catch (IOException e10) {
                    f91610y.info("Failed to send node status request for " + pVar, (Throwable) e10);
                    throw new UnknownHostException(pVar.toString());
                }
            } else {
                throw new UnknownHostException(pVar.i());
            }
        }
    }

    /* renamed from: M */
    public b c() {
        return this.f91631u;
    }

    /* access modifiers changed from: protected */
    public InetAddress N() {
        if (this.f91628r.b().b0().length == 0) {
            return null;
        }
        return this.f91628r.b().b0()[this.f91612b];
    }

    /* access modifiers changed from: protected */
    public boolean R(InetAddress inetAddress) {
        int i10 = 0;
        while (inetAddress != null && i10 < this.f91628r.b().b0().length) {
            if (inetAddress.hashCode() == this.f91628r.b().b0()[i10].hashCode()) {
                return true;
            }
            i10++;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public p T(String str, InetAddress inetAddress) throws UnknownHostException {
        d dVar = new d(2);
        d dVar2 = dVar;
        String str2 = str;
        InetAddress inetAddress2 = inetAddress;
        c cVar = new c(dVar2, str2, R(inetAddress) ? 27 : 29, (String) null, inetAddress2, this.f91628r);
        c cVar2 = new c(dVar2, str2, 32, (String) null, inetAddress2, this.f91628r);
        cVar.setDaemon(true);
        cVar2.setDaemon(true);
        try {
            synchronized (dVar) {
                cVar.start();
                cVar2.start();
                while (dVar.f91645a > 0 && cVar.a() == null && cVar2.a() == null) {
                    dVar.wait();
                }
            }
            Y(cVar, cVar2);
            if (cVar.a() != null) {
                return cVar.a();
            }
            if (cVar2.a() != null) {
                return cVar2.a();
            }
            throw cVar.b();
        } catch (InterruptedException unused) {
            throw new UnknownHostException(str);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:55|56|57|58|59|61|62|63) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006b, code lost:
        if (r13 <= 0) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006d, code lost:
        r6 = (long) r13;
        r12.wait(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0073, code lost:
        if (r12.f91655j == false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        if (r11.f91664s != r12.f91666u) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r10.f91622l.remove(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0081, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r12.f91655j = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0088, code lost:
        r13 = (int) (r6 - (java.lang.System.currentTimeMillis() - r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r10.f91622l.remove(r4);
        r0 = r10.f91611a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0093, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009a, code lost:
        if (R(r11.f91670y) != false) goto L_0x009e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x009c, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a4, code lost:
        if (r11.f91670y != N()) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a6, code lost:
        V();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a9, code lost:
        r11.f91670y = N();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00af, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b7, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b8, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ba, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00c2, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r10.f91622l.remove(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00cf, code lost:
        throw r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00d1, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00c4 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void U(jcifs.netbios.f r11, jcifs.netbios.f r12, int r13) throws java.io.IOException {
        /*
            r10 = this;
            tl.d r0 = r10.f91628r
            tl.g r0 = r0.b()
            java.net.InetAddress[] r0 = r0.b0()
            int r0 = r0.length
            if (r0 != 0) goto L_0x000e
            r0 = 1
        L_0x000e:
            monitor-enter(r12)
            r1 = 0
        L_0x0010:
            int r2 = r0 + -1
            if (r0 <= 0) goto L_0x00d0
            java.lang.Object r0 = r10.f91611a     // Catch:{ InterruptedException -> 0x00c4 }
            monitor-enter(r0)     // Catch:{ InterruptedException -> 0x00c4 }
            int r3 = r10.K()     // Catch:{ all -> 0x00bf }
            r11.f91648c = r3     // Catch:{ all -> 0x00bf }
            java.lang.Integer r4 = new java.lang.Integer     // Catch:{ all -> 0x00bf }
            r4.<init>(r3)     // Catch:{ all -> 0x00bf }
            java.net.DatagramPacket r1 = r10.f91621k     // Catch:{ all -> 0x00bc }
            java.net.InetAddress r3 = r11.f91670y     // Catch:{ all -> 0x00bc }
            r1.setAddress(r3)     // Catch:{ all -> 0x00bc }
            java.net.DatagramPacket r1 = r10.f91621k     // Catch:{ all -> 0x00bc }
            byte[] r3 = r10.f91617g     // Catch:{ all -> 0x00bc }
            r5 = 0
            int r3 = r11.q(r3, r5)     // Catch:{ all -> 0x00bc }
            r1.setLength(r3)     // Catch:{ all -> 0x00bc }
            r12.f91655j = r5     // Catch:{ all -> 0x00bc }
            java.util.Map<java.lang.Integer, jcifs.netbios.f> r1 = r10.f91622l     // Catch:{ all -> 0x00bc }
            r1.put(r4, r12)     // Catch:{ all -> 0x00bc }
            int r1 = r13 + 1000
            r10.t(r1)     // Catch:{ all -> 0x00bc }
            java.net.DatagramSocket r1 = r10.f91619i     // Catch:{ all -> 0x00bc }
            java.net.DatagramPacket r3 = r10.f91621k     // Catch:{ all -> 0x00bc }
            r1.send(r3)     // Catch:{ all -> 0x00bc }
            org.slf4j.Logger r1 = f91610y     // Catch:{ all -> 0x00bc }
            boolean r3 = r1.isTraceEnabled()     // Catch:{ all -> 0x00bc }
            if (r3 == 0) goto L_0x0066
            java.lang.String r3 = r11.toString()     // Catch:{ all -> 0x00bc }
            r1.trace(r3)     // Catch:{ all -> 0x00bc }
            byte[] r3 = r10.f91617g     // Catch:{ all -> 0x00bc }
            java.net.DatagramPacket r6 = r10.f91621k     // Catch:{ all -> 0x00bc }
            int r6 = r6.getLength()     // Catch:{ all -> 0x00bc }
            java.lang.String r3 = jcifs.util.e.f(r3, r5, r6)     // Catch:{ all -> 0x00bc }
            r1.trace(r3)     // Catch:{ all -> 0x00bc }
        L_0x0066:
            monitor-exit(r0)     // Catch:{ all -> 0x00bc }
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
        L_0x006b:
            if (r13 <= 0) goto L_0x008c
            long r6 = (long) r13     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            r12.wait(r6)     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            boolean r13 = r12.f91655j     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            if (r13 == 0) goto L_0x0082
            int r13 = r11.f91664s     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            int r3 = r12.f91666u     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            if (r13 != r3) goto L_0x0082
            java.util.Map<java.lang.Integer, jcifs.netbios.f> r11 = r10.f91622l     // Catch:{ all -> 0x00d2 }
            r11.remove(r4)     // Catch:{ all -> 0x00d2 }
            monitor-exit(r12)     // Catch:{ all -> 0x00d2 }
            return
        L_0x0082:
            r12.f91655j = r5     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ InterruptedException -> 0x00ba, all -> 0x00b7 }
            long r8 = r8 - r0
            long r6 = r6 - r8
            int r13 = (int) r6
            goto L_0x006b
        L_0x008c:
            java.util.Map<java.lang.Integer, jcifs.netbios.f> r0 = r10.f91622l     // Catch:{ all -> 0x00d2 }
            r0.remove(r4)     // Catch:{ all -> 0x00d2 }
            java.lang.Object r0 = r10.f91611a     // Catch:{ all -> 0x00d2 }
            monitor-enter(r0)     // Catch:{ all -> 0x00d2 }
            java.net.InetAddress r1 = r11.f91670y     // Catch:{ all -> 0x00b4 }
            boolean r1 = r10.R(r1)     // Catch:{ all -> 0x00b4 }
            if (r1 != 0) goto L_0x009e
            monitor-exit(r0)     // Catch:{ all -> 0x00b4 }
            goto L_0x00d0
        L_0x009e:
            java.net.InetAddress r1 = r11.f91670y     // Catch:{ all -> 0x00b4 }
            java.net.InetAddress r3 = r10.N()     // Catch:{ all -> 0x00b4 }
            if (r1 != r3) goto L_0x00a9
            r10.V()     // Catch:{ all -> 0x00b4 }
        L_0x00a9:
            java.net.InetAddress r1 = r10.N()     // Catch:{ all -> 0x00b4 }
            r11.f91670y = r1     // Catch:{ all -> 0x00b4 }
            monitor-exit(r0)     // Catch:{ all -> 0x00b4 }
            r0 = r2
            r1 = r4
            goto L_0x0010
        L_0x00b4:
            r11 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00b4 }
            throw r11     // Catch:{ all -> 0x00d2 }
        L_0x00b7:
            r11 = move-exception
            r1 = r4
            goto L_0x00ca
        L_0x00ba:
            r1 = r4
            goto L_0x00c4
        L_0x00bc:
            r11 = move-exception
            r1 = r4
            goto L_0x00c0
        L_0x00bf:
            r11 = move-exception
        L_0x00c0:
            monitor-exit(r0)     // Catch:{ all -> 0x00bf }
            throw r11     // Catch:{ InterruptedException -> 0x00c4 }
        L_0x00c2:
            r11 = move-exception
            goto L_0x00ca
        L_0x00c4:
            java.io.InterruptedIOException r11 = new java.io.InterruptedIOException     // Catch:{ all -> 0x00c2 }
            r11.<init>()     // Catch:{ all -> 0x00c2 }
            throw r11     // Catch:{ all -> 0x00c2 }
        L_0x00ca:
            java.util.Map<java.lang.Integer, jcifs.netbios.f> r13 = r10.f91622l     // Catch:{ all -> 0x00d2 }
            r13.remove(r1)     // Catch:{ all -> 0x00d2 }
            throw r11     // Catch:{ all -> 0x00d2 }
        L_0x00d0:
            monitor-exit(r12)     // Catch:{ all -> 0x00d2 }
            return
        L_0x00d2:
            r11 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x00d2 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.U(jcifs.netbios.f, jcifs.netbios.f, int):void");
    }

    /* access modifiers changed from: protected */
    public InetAddress V() {
        this.f91612b = this.f91612b + 1 < this.f91628r.b().b0().length ? this.f91612b + 1 : 0;
        if (this.f91628r.b().b0().length == 0) {
            return null;
        }
        return this.f91628r.b().b0()[this.f91612b];
    }

    /* access modifiers changed from: package-private */
    public void W() {
        synchronized (this.f91611a) {
            DatagramSocket datagramSocket = this.f91619i;
            if (datagramSocket != null) {
                datagramSocket.close();
                this.f91619i = null;
            }
            this.f91623m = null;
            this.f91622l.clear();
        }
    }

    /* access modifiers changed from: package-private */
    public void o(b bVar, g gVar) {
        if (this.f91628r.b().Z() != 0) {
            p(bVar, gVar, this.f91628r.b().Z() != -1 ? System.currentTimeMillis() + ((long) (this.f91628r.b().Z() * 1000)) : -1);
        }
    }

    /* access modifiers changed from: package-private */
    public void p(b bVar, g gVar, long j10) {
        if (this.f91628r.b().Z() != 0) {
            synchronized (this.f91613c) {
                b bVar2 = this.f91613c.get(bVar);
                if (bVar2 == null) {
                    this.f91613c.put(bVar, new b(bVar, gVar, j10));
                } else {
                    bVar2.f91635b = gVar;
                    bVar2.f91636c = j10;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void q(g[] gVarArr) {
        if (this.f91628r.b().Z() != 0) {
            long currentTimeMillis = this.f91628r.b().Z() != -1 ? System.currentTimeMillis() + ((long) (this.f91628r.b().Z() * 1000)) : -1;
            synchronized (this.f91613c) {
                for (int i10 = 0; i10 < gVarArr.length; i10++) {
                    b bVar = this.f91613c.get(gVarArr[i10].f91680a);
                    if (bVar == null) {
                        g gVar = gVarArr[i10];
                        this.f91613c.put(gVarArr[i10].f91680a, new b(gVar.f91680a, gVar, currentTimeMillis));
                    } else {
                        bVar.f91635b = gVarArr[i10];
                        bVar.f91636c = currentTimeMillis;
                    }
                }
            }
        }
    }

    public void run() {
        while (this.f91623m == Thread.currentThread()) {
            try {
                this.f91620j.setLength(this.f91628r.b().T());
                this.f91619i.setSoTimeout(this.f91616f);
                this.f91619i.receive(this.f91620j);
                Logger logger = f91610y;
                logger.trace("NetBIOS: new data read from socket");
                f fVar = this.f91622l.get(new Integer(f.e(this.f91618h, 0)));
                if (fVar != null) {
                    if (!fVar.f91655j) {
                        synchronized (fVar) {
                            fVar.i(this.f91618h, 0);
                            fVar.f91655j = true;
                            if (logger.isTraceEnabled()) {
                                logger.trace(fVar.toString());
                                logger.trace(jcifs.util.e.f(this.f91618h, 0, this.f91620j.getLength()));
                            }
                            fVar.notify();
                        }
                    }
                }
            } catch (SocketTimeoutException e10) {
                f91610y.trace("Socket timeout", (Throwable) e10);
            } catch (Exception e11) {
                try {
                    f91610y.warn("Uncaught exception in NameServiceClient", (Throwable) e11);
                } catch (Throwable th2) {
                    W();
                    throw th2;
                }
            }
        }
        W();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r0 = r2.f91632v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0032, code lost:
        o(r3, r0);
        X(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0038, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        r0 = (jcifs.netbios.g) r(r3);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.netbios.g s(jcifs.netbios.b r3, java.net.InetAddress r4) throws java.net.UnknownHostException {
        /*
            r2 = this;
            int r0 = r3.f91605c
            r1 = 29
            if (r0 != r1) goto L_0x000a
            if (r4 != 0) goto L_0x000a
            java.net.InetAddress r4 = r2.f91627q
        L_0x000a:
            if (r4 == 0) goto L_0x0011
            int r0 = r4.hashCode()
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            r3.f91606d = r0
            jcifs.netbios.g r0 = r2.z(r3)
            if (r0 != 0) goto L_0x0039
            java.lang.Object r0 = r2.r(r3)
            jcifs.netbios.g r0 = (jcifs.netbios.g) r0
            if (r0 != 0) goto L_0x0039
            jcifs.netbios.g r0 = r2.w(r3, r4)     // Catch:{ UnknownHostException -> 0x002f }
        L_0x0026:
            r2.o(r3, r0)
            r2.X(r3)
            goto L_0x0039
        L_0x002d:
            r4 = move-exception
            goto L_0x0032
        L_0x002f:
            jcifs.netbios.g r0 = r2.f91632v     // Catch:{ all -> 0x002d }
            goto L_0x0026
        L_0x0032:
            r2.o(r3, r0)
            r2.X(r3)
            throw r4
        L_0x0039:
            jcifs.netbios.g r4 = r2.f91632v
            if (r0 == r4) goto L_0x003e
            return r0
        L_0x003e:
            java.net.UnknownHostException r4 = new java.net.UnknownHostException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.s(jcifs.netbios.b, java.net.InetAddress):jcifs.netbios.g");
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) throws IOException {
        this.f91616f = 0;
        if (this.f91628r.b().c0() != 0) {
            this.f91616f = Math.max(this.f91628r.b().c0(), i10);
        }
        if (this.f91619i == null) {
            this.f91619i = new DatagramSocket(this.f91615e, this.f91626p);
            Thread thread = new Thread(this, "JCIFS-NameServiceClient");
            this.f91623m = thread;
            thread.setDaemon(true);
            this.f91623m.start();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x003e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.netbios.g[] u(jcifs.netbios.b r6, java.net.InetAddress r7) throws java.net.UnknownHostException {
        /*
            r5 = this;
            tl.d r0 = r5.f91628r
            tl.g r0 = r0.b()
            jcifs.netbios.c r1 = new jcifs.netbios.c
            r1.<init>(r0, r6)
            jcifs.netbios.d r2 = new jcifs.netbios.d
            r2.<init>(r0)
            if (r7 == 0) goto L_0x0013
            goto L_0x0017
        L_0x0013:
            java.net.InetAddress r7 = r5.N()
        L_0x0017:
            r1.f91670y = r7
            r3 = 1
            r4 = 0
            if (r7 != 0) goto L_0x001f
            r7 = r3
            goto L_0x0020
        L_0x001f:
            r7 = r4
        L_0x0020:
            r1.f91661p = r7
            if (r7 == 0) goto L_0x002d
            java.net.InetAddress r7 = r5.f91627q
            r1.f91670y = r7
            int r3 = r0.B0()
            goto L_0x002f
        L_0x002d:
            r1.f91661p = r4
        L_0x002f:
            int r7 = r0.e0()     // Catch:{ IOException -> 0x0052 }
            r5.U(r1, r2, r7)     // Catch:{ IOException -> 0x0052 }
            boolean r7 = r2.f91655j
            if (r7 == 0) goto L_0x0041
            int r7 = r2.f91650e
            if (r7 != 0) goto L_0x0041
            jcifs.netbios.g[] r6 = r2.f91647b
            return r6
        L_0x0041:
            int r3 = r3 + -1
            if (r3 <= 0) goto L_0x004a
            boolean r7 = r1.f91661p
            if (r7 == 0) goto L_0x004a
            goto L_0x002f
        L_0x004a:
            java.net.UnknownHostException r7 = new java.net.UnknownHostException
            java.lang.String r6 = r6.f91603a
            r7.<init>(r6)
            throw r7
        L_0x0052:
            r7 = move-exception
            org.slf4j.Logger r0 = f91610y
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to send nameservice request for "
            r1.append(r2)
            java.lang.String r2 = r6.f91603a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info((java.lang.String) r1, (java.lang.Throwable) r7)
            java.net.UnknownHostException r7 = new java.net.UnknownHostException
            java.lang.String r6 = r6.f91603a
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.u(jcifs.netbios.b, java.net.InetAddress):jcifs.netbios.g[]");
    }

    /* renamed from: v */
    public m[] g(String str, boolean z10) throws UnknownHostException {
        Object obj;
        InetAddress N;
        InetAddress N2;
        if (str == null || str.length() == 0) {
            throw new UnknownHostException();
        } else if (m.o(str)) {
            return new m[]{new m(i(str))};
        } else {
            Logger logger = f91610y;
            if (logger.isTraceEnabled()) {
                logger.trace("Resolver order is " + this.f91628r.b().V());
            }
            for (ResolverType ordinal : this.f91628r.b().V()) {
                try {
                    int i10 = a.f91633a[ordinal.ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                if (i10 != 4) {
                                    throw new UnknownHostException(str);
                                } else if (!Q(str)) {
                                    InetAddress[] allByName = InetAddress.getAllByName(str);
                                    m[] mVarArr = new m[allByName.length];
                                    for (int i11 = 0; i11 < allByName.length; i11++) {
                                        mVarArr[i11] = new m(allByName[i11]);
                                    }
                                    return mVarArr;
                                } else {
                                    throw new UnknownHostException(str);
                                }
                            } else if (str.length() <= 15) {
                                if (z10) {
                                    N2 = this.f91628r.b().O();
                                } else {
                                    N = this.f91628r.b().O();
                                    obj = l(str, 32, (String) null, N);
                                }
                            }
                        } else if (str.equals(g.f91673m)) {
                            continue;
                        } else if (str.length() <= 15) {
                            if (z10) {
                                N2 = N();
                            } else {
                                N = N();
                                obj = l(str, 32, (String) null, N);
                            }
                        }
                        obj = T(str, N2);
                    } else {
                        obj = A().a(str, this.f91628r);
                        if (obj == null) {
                        }
                    }
                    return new m[]{new m(obj)};
                } catch (IOException unused) {
                }
            }
            throw new UnknownHostException(str);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x004a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.netbios.g w(jcifs.netbios.b r11, java.net.InetAddress r12) throws java.net.UnknownHostException {
        /*
            r10 = this;
            jcifs.netbios.c r0 = new jcifs.netbios.c
            tl.d r1 = r10.f91628r
            tl.g r1 = r1.b()
            r0.<init>(r1, r11)
            jcifs.netbios.d r1 = new jcifs.netbios.d
            tl.d r2 = r10.f91628r
            tl.g r2 = r2.b()
            r1.<init>(r2)
            java.lang.String r2 = "Failed to send nameservice request for "
            r3 = 3
            r4 = 1
            r5 = 0
            if (r12 == 0) goto L_0x00b3
            r0.f91670y = r12
            byte[] r6 = r12.getAddress()
            byte r3 = r6[r3]
            r6 = -1
            if (r3 != r6) goto L_0x0029
            r5 = r4
        L_0x0029:
            r0.f91661p = r5
            tl.d r3 = r10.f91628r
            tl.g r3 = r3.b()
            int r3 = r3.B0()
        L_0x0035:
            tl.d r5 = r10.f91628r     // Catch:{ InterruptedIOException -> 0x008c, IOException -> 0x006d }
            tl.g r5 = r5.b()     // Catch:{ InterruptedIOException -> 0x008c, IOException -> 0x006d }
            int r5 = r5.e0()     // Catch:{ InterruptedIOException -> 0x008c, IOException -> 0x006d }
            r10.U(r0, r1, r5)     // Catch:{ InterruptedIOException -> 0x008c, IOException -> 0x006d }
            boolean r5 = r1.f91655j
            if (r5 == 0) goto L_0x005d
            int r5 = r1.f91650e
            if (r5 != 0) goto L_0x005d
            jcifs.netbios.g[] r11 = r1.f91647b
            int r0 = r11.length
            int r0 = r0 - r4
            r11 = r11[r0]
            jcifs.netbios.b r11 = r11.f91680a
            int r12 = r12.hashCode()
            r11.f91606d = r12
            jcifs.netbios.g[] r11 = r1.f91647b
            r11 = r11[r0]
            return r11
        L_0x005d:
            int r3 = r3 + r6
            if (r3 <= 0) goto L_0x0065
            boolean r5 = r0.f91661p
            if (r5 == 0) goto L_0x0065
            goto L_0x0035
        L_0x0065:
            java.net.UnknownHostException r12 = new java.net.UnknownHostException
            java.lang.String r11 = r11.f91603a
            r12.<init>(r11)
            throw r12
        L_0x006d:
            r12 = move-exception
            org.slf4j.Logger r0 = f91610y
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = r11.f91603a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info((java.lang.String) r1, (java.lang.Throwable) r12)
            java.net.UnknownHostException r12 = new java.net.UnknownHostException
            java.lang.String r11 = r11.f91603a
            r12.<init>(r11)
            throw r12
        L_0x008c:
            r12 = move-exception
            org.slf4j.Logger r0 = f91610y
            boolean r1 = r0.isTraceEnabled()
            if (r1 == 0) goto L_0x00ab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Timeout waiting for response "
            r1.append(r2)
            java.lang.String r2 = r11.f91603a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.trace((java.lang.String) r1, (java.lang.Throwable) r12)
        L_0x00ab:
            java.net.UnknownHostException r12 = new java.net.UnknownHostException
            java.lang.String r11 = r11.f91603a
            r12.<init>(r11)
            throw r12
        L_0x00b3:
            java.util.List<jcifs.ResolverType> r12 = r10.f91625o
            java.util.Iterator r12 = r12.iterator()
        L_0x00b9:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L_0x0169
            java.lang.Object r6 = r12.next()
            jcifs.ResolverType r6 = (jcifs.ResolverType) r6
            int[] r7 = jcifs.netbios.e.a.f91633a     // Catch:{ IOException -> 0x015f }
            int r8 = r6.ordinal()     // Catch:{ IOException -> 0x015f }
            r7 = r7[r8]     // Catch:{ IOException -> 0x015f }
            if (r7 == r4) goto L_0x0150
            r8 = 2
            if (r7 == r8) goto L_0x00d5
            if (r7 == r3) goto L_0x00d5
            goto L_0x00b9
        L_0x00d5:
            jcifs.ResolverType r7 = jcifs.ResolverType.RESOLVER_WINS     // Catch:{ IOException -> 0x015f }
            if (r6 != r7) goto L_0x00ee
            java.lang.String r7 = r11.f91603a     // Catch:{ IOException -> 0x015f }
            java.lang.String r8 = "\u0001\u0002__MSBROWSE__\u0002"
            if (r7 == r8) goto L_0x00ee
            int r7 = r11.f91605c     // Catch:{ IOException -> 0x015f }
            r8 = 29
            if (r7 == r8) goto L_0x00ee
            java.net.InetAddress r7 = r10.N()     // Catch:{ IOException -> 0x015f }
            r0.f91670y = r7     // Catch:{ IOException -> 0x015f }
            r0.f91661p = r5     // Catch:{ IOException -> 0x015f }
            goto L_0x00f4
        L_0x00ee:
            java.net.InetAddress r7 = r10.f91627q     // Catch:{ IOException -> 0x015f }
            r0.f91670y = r7     // Catch:{ IOException -> 0x015f }
            r0.f91661p = r4     // Catch:{ IOException -> 0x015f }
        L_0x00f4:
            tl.d r7 = r10.f91628r     // Catch:{ IOException -> 0x015f }
            tl.g r7 = r7.b()     // Catch:{ IOException -> 0x015f }
            int r7 = r7.B0()     // Catch:{ IOException -> 0x015f }
        L_0x00fe:
            int r8 = r7 + -1
            if (r7 <= 0) goto L_0x00b9
            tl.d r7 = r10.f91628r     // Catch:{ IOException -> 0x0131 }
            tl.g r7 = r7.b()     // Catch:{ IOException -> 0x0131 }
            int r7 = r7.e0()     // Catch:{ IOException -> 0x0131 }
            r10.U(r0, r1, r7)     // Catch:{ IOException -> 0x0131 }
            boolean r7 = r1.f91655j     // Catch:{ IOException -> 0x015f }
            if (r7 == 0) goto L_0x012a
            int r7 = r1.f91650e     // Catch:{ IOException -> 0x015f }
            if (r7 != 0) goto L_0x012a
            jcifs.netbios.g[] r6 = r1.f91647b     // Catch:{ IOException -> 0x015f }
            r6 = r6[r5]     // Catch:{ IOException -> 0x015f }
            jcifs.netbios.b r6 = r6.f91680a     // Catch:{ IOException -> 0x015f }
            java.net.InetAddress r7 = r0.f91670y     // Catch:{ IOException -> 0x015f }
            int r7 = r7.hashCode()     // Catch:{ IOException -> 0x015f }
            r6.f91606d = r7     // Catch:{ IOException -> 0x015f }
            jcifs.netbios.g[] r6 = r1.f91647b     // Catch:{ IOException -> 0x015f }
            r11 = r6[r5]     // Catch:{ IOException -> 0x015f }
            return r11
        L_0x012a:
            jcifs.ResolverType r7 = jcifs.ResolverType.RESOLVER_WINS     // Catch:{ IOException -> 0x015f }
            if (r6 != r7) goto L_0x012f
            goto L_0x00b9
        L_0x012f:
            r7 = r8
            goto L_0x00fe
        L_0x0131:
            r6 = move-exception
            org.slf4j.Logger r7 = f91610y     // Catch:{ IOException -> 0x015f }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x015f }
            r8.<init>()     // Catch:{ IOException -> 0x015f }
            r8.append(r2)     // Catch:{ IOException -> 0x015f }
            java.lang.String r9 = r11.f91603a     // Catch:{ IOException -> 0x015f }
            r8.append(r9)     // Catch:{ IOException -> 0x015f }
            java.lang.String r8 = r8.toString()     // Catch:{ IOException -> 0x015f }
            r7.info((java.lang.String) r8, (java.lang.Throwable) r6)     // Catch:{ IOException -> 0x015f }
            java.net.UnknownHostException r6 = new java.net.UnknownHostException     // Catch:{ IOException -> 0x015f }
            java.lang.String r7 = r11.f91603a     // Catch:{ IOException -> 0x015f }
            r6.<init>(r7)     // Catch:{ IOException -> 0x015f }
            throw r6     // Catch:{ IOException -> 0x015f }
        L_0x0150:
            jcifs.netbios.a r6 = r10.f91630t     // Catch:{ IOException -> 0x015f }
            tl.d r7 = r10.f91628r     // Catch:{ IOException -> 0x015f }
            jcifs.netbios.g r6 = r6.b(r11, r7)     // Catch:{ IOException -> 0x015f }
            if (r6 == 0) goto L_0x00b9
            jcifs.netbios.b r7 = r6.f91680a     // Catch:{ IOException -> 0x015f }
            r7.f91606d = r5     // Catch:{ IOException -> 0x015f }
            return r6
        L_0x015f:
            r6 = move-exception
            org.slf4j.Logger r7 = f91610y
            java.lang.String r8 = "Failed to lookup name"
            r7.debug((java.lang.String) r8, (java.lang.Throwable) r6)
            goto L_0x00b9
        L_0x0169:
            java.net.UnknownHostException r12 = new java.net.UnknownHostException
            java.lang.String r11 = r11.f91603a
            r12.<init>(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.netbios.e.w(jcifs.netbios.b, java.net.InetAddress):jcifs.netbios.g");
    }

    /* renamed from: x */
    public m j(String str) throws UnknownHostException {
        return h(str, false);
    }

    /* renamed from: y */
    public m h(String str, boolean z10) throws UnknownHostException {
        return g(str, z10)[0];
    }

    /* access modifiers changed from: package-private */
    public g z(b bVar) {
        g gVar = null;
        if (this.f91628r.b().Z() == 0) {
            return null;
        }
        synchronized (this.f91613c) {
            b bVar2 = this.f91613c.get(bVar);
            if (bVar2 != null && bVar2.f91636c < System.currentTimeMillis() && bVar2.f91636c >= 0) {
                bVar2 = null;
            }
            if (bVar2 != null) {
                gVar = bVar2.f91635b;
            }
        }
        return gVar;
    }
}
