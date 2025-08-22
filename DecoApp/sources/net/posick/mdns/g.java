package net.posick.mdns;

import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis;
import com.tplink.tpm5.component.analysis.a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.e;
import net.posick.mdns.utils.ListenerProcessor;
import org.xbill.DNS.Cache;
import org.xbill.DNS.Header;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.OPTRecord;
import org.xbill.DNS.Opcode;
import org.xbill.DNS.Options;
import org.xbill.DNS.RRset;
import org.xbill.DNS.Rcode;
import org.xbill.DNS.Record;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.TSIG;
import org.xbill.DNS.TSIGRecord;
import org.xbill.DNS.WireParseException;

public class g implements j, net.posick.mdns.net.d {

    /* renamed from: s  reason: collision with root package name */
    public static final int f93085s = 1280;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final Logger f93086t = net.posick.mdns.utils.c.b(g.class, true);

    /* renamed from: a  reason: collision with root package name */
    protected boolean f93087a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f93088b;

    /* renamed from: c  reason: collision with root package name */
    protected ListenerProcessor<ResolverListener> f93089c;

    /* renamed from: d  reason: collision with root package name */
    protected ResolverListener f93090d;

    /* renamed from: e  reason: collision with root package name */
    protected e f93091e;

    /* renamed from: f  reason: collision with root package name */
    protected C0585g f93092f;

    /* renamed from: g  reason: collision with root package name */
    protected i f93093g;

    /* renamed from: h  reason: collision with root package name */
    protected InetAddress f93094h;

    /* renamed from: i  reason: collision with root package name */
    protected int f93095i;

    /* renamed from: j  reason: collision with root package name */
    protected OPTRecord f93096j;

    /* renamed from: k  reason: collision with root package name */
    protected TSIG f93097k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f93098l;

    /* renamed from: m  reason: collision with root package name */
    protected long f93099m;

    /* renamed from: n  reason: collision with root package name */
    protected long f93100n;

    /* renamed from: o  reason: collision with root package name */
    protected long f93101o;

    /* renamed from: p  reason: collision with root package name */
    protected List<net.posick.mdns.net.a> f93102p;

    /* renamed from: q  reason: collision with root package name */
    private final e.a f93103q;

    /* renamed from: r  reason: collision with root package name */
    protected net.posick.mdns.utils.b f93104r;

    class a implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private final List f93105a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private final List f93106b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private long f93107c = System.currentTimeMillis();

        a() {
        }

        public boolean G() {
            return System.currentTimeMillis() < this.f93107c + 10000;
        }

        public void H(RRset rRset, int i10) {
            g gVar = g.this;
            if (gVar.f93087a || gVar.f93088b) {
                Logger c10 = g.f93086t;
                Level level = Level.INFO;
                String name = getClass().getName();
                c10.logp(level, name, a.c.f59350d1, "CacheMonitor RRset expired : " + rRset);
            }
            List list = i10 >= 4 ? this.f93105a : this.f93106b;
            Record[] extractRecords = MulticastDNSUtils.extractRecords(rRset);
            if (extractRecords != null && extractRecords.length > 0) {
                for (int i11 = 0; i11 < extractRecords.length; i11++) {
                    try {
                        MulticastDNSUtils.setTLLForRecord(extractRecords[i11], 0);
                        list.add(extractRecords[i11]);
                    } catch (Exception e10) {
                        g.f93086t.log(Level.WARNING, e10.getMessage(), e10);
                    }
                }
            }
        }

        public void I(RRset rRset, int i10, int i11) {
            g gVar = g.this;
            if (gVar.f93087a || gVar.f93088b) {
                g.f93086t.logp(Level.INFO, getClass().getName(), "check", "CacheMonitor check RRset: expires in: " + i11 + " seconds : " + rRset);
            }
            long ttl = rRset.getTTL();
            if (i10 >= 4 && a(ttl, i11)) {
                for (Record record : MulticastDNSUtils.extractRecords(rRset)) {
                    try {
                        MulticastDNSUtils.setTLLForRecord(record, ttl);
                        this.f93105a.add(record);
                    } catch (Exception e10) {
                        g.f93086t.log(Level.WARNING, e10.getMessage(), e10);
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        public boolean a(long j10, int i10) {
            double d10 = ((double) i10) / ((double) j10);
            return d10 <= 0.07000000029802322d || (d10 >= 0.10000000149011612d && d10 <= 0.11999999731779099d) || ((d10 >= 0.15000000596046448d && d10 <= 0.17000000178813934d) || (d10 >= 0.20000000298023224d && d10 <= 0.2199999988079071d));
        }

        public void d() {
            g gVar = g.this;
            if (gVar.f93087a || gVar.f93088b) {
                StringBuilder sb2 = new StringBuilder();
                if (this.f93107c > 0) {
                    sb2.append("Last Poll " + (((double) (System.nanoTime() - this.f93107c)) / 1.0E9d) + " seconds ago. ");
                }
                sb2.append(" Cache Monitor Check ");
                g.f93086t.logp(Level.INFO, getClass().getName(), SubscriptionAnalysis.ACTION_IAP_PURCHASE_BEGIN, sb2.toString());
            }
            this.f93107c = System.currentTimeMillis();
            this.f93105a.clear();
            this.f93106b.clear();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0113, code lost:
            if (r9.f93108d.f93087a == false) goto L_0x0116;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void end() {
            /*
                r9 = this;
                java.util.List r0 = r9.f93105a     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r0 = r0.size()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r1 = "end"
                r2 = 2
                r3 = 0
                if (r0 <= 0) goto L_0x0061
                org.xbill.DNS.Message r0 = new org.xbill.DNS.Message     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r0.<init>()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                org.xbill.DNS.Header r4 = r0.getHeader()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r5 = 5
                r4.setOpcode(r5)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r4 = r3
            L_0x001a:
                java.util.List r5 = r9.f93105a     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r5 = r5.size()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r4 >= r5) goto L_0x0030
                java.util.List r5 = r9.f93105a     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Object r5 = r5.get(r4)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                org.xbill.DNS.Record r5 = (org.xbill.DNS.Record) r5     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r0.addRecord(r5, r2)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r4 = r4 + 1
                goto L_0x001a
            L_0x0030:
                net.posick.mdns.g r4 = net.posick.mdns.g.this     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                boolean r5 = r4.f93087a     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r5 != 0) goto L_0x003a
                boolean r4 = r4.f93088b     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r4 == 0) goto L_0x005c
            L_0x003a:
                java.util.logging.Logger r4 = net.posick.mdns.g.f93086t     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.util.logging.Level r5 = java.util.logging.Level.INFO     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Class r6 = r9.getClass()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r6 = r6.getName()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r7.<init>()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r8 = "CacheMonitor Broadcasting update for Authoritative Records:\n"
                r7.append(r8)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r7.append(r0)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r7 = r7.toString()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r4.logp(r5, r6, r1, r7)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
            L_0x005c:
                net.posick.mdns.g r4 = net.posick.mdns.g.this     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r4.y1(r0, r3)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
            L_0x0061:
                java.util.List r0 = r9.f93106b     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r0 = r0.size()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r0 <= 0) goto L_0x0116
                org.xbill.DNS.Message r0 = new org.xbill.DNS.Message     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r0.<init>()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                org.xbill.DNS.Header r4 = r0.getHeader()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r4.setOpcode(r3)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r4.setFlag(r3)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
            L_0x0078:
                java.util.List r5 = r9.f93106b     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r5 = r5.size()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r3 >= r5) goto L_0x008e
                java.util.List r5 = r9.f93106b     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Object r5 = r5.get(r3)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                org.xbill.DNS.Record r5 = (org.xbill.DNS.Record) r5     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r0.addRecord(r5, r2)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r3 = r3 + 1
                goto L_0x0078
            L_0x008e:
                net.posick.mdns.g r2 = net.posick.mdns.g.this     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                boolean r3 = r2.f93087a     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r3 != 0) goto L_0x0098
                boolean r2 = r2.f93088b     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                if (r2 == 0) goto L_0x00ba
            L_0x0098:
                java.util.logging.Logger r2 = net.posick.mdns.g.f93086t     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.util.logging.Level r3 = java.util.logging.Level.INFO     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Class r5 = r9.getClass()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r5 = r5.getName()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r6.<init>()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r7 = "CacheMonitor Locally Broadcasting Non-Authoritative Records:\n"
                r6.append(r7)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r6.append(r0)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.String r6 = r6.toString()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r2.logp(r3, r5, r1, r6)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
            L_0x00ba:
                net.posick.mdns.g r1 = net.posick.mdns.g.this     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                net.posick.mdns.utils.ListenerProcessor<org.xbill.DNS.ResolverListener> r1 = r1.f93089c     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Object r1 = r1.g()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                org.xbill.DNS.ResolverListener r1 = (org.xbill.DNS.ResolverListener) r1     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                int r2 = r4.getID()     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                r1.receiveMessage(r2, r0)     // Catch:{ IOException -> 0x00df, Exception -> 0x00d0 }
                goto L_0x0116
            L_0x00d0:
                r0 = move-exception
            L_0x00d1:
                java.util.logging.Logger r1 = net.posick.mdns.g.f93086t
                java.util.logging.Level r2 = java.util.logging.Level.WARNING
                java.lang.String r3 = r0.getMessage()
                r1.log(r2, r3, r0)
                goto L_0x0116
            L_0x00df:
                r0 = move-exception
                java.io.IOException r1 = new java.io.IOException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Exception \""
                r2.append(r3)
                java.lang.String r3 = r0.getMessage()
                r2.append(r3)
                java.lang.String r3 = "\" occured while refreshing cached entries."
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                java.lang.StackTraceElement[] r2 = r0.getStackTrace()
                r1.setStackTrace(r2)
                net.posick.mdns.g r2 = net.posick.mdns.g.this
                org.xbill.DNS.ResolverListener r2 = r2.f93090d
                java.lang.String r3 = ""
                r2.handleException(r3, r1)
                net.posick.mdns.g r1 = net.posick.mdns.g.this
                boolean r1 = r1.f93087a
                if (r1 == 0) goto L_0x0116
                goto L_0x00d1
            L_0x0116:
                java.util.List r0 = r9.f93105a
                r0.clear()
                java.util.List r0 = r9.f93106b
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.g.a.end():void");
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            boolean z10 = false;
            g.this.f93087a = Options.check("mdns_verbose") || Options.check("verbose");
            g gVar = g.this;
            if (Options.check("mdns_cache_verbose") || Options.check("cache_verbose")) {
                z10 = true;
            }
            gVar.f93088b = z10;
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            g.this.close();
        }
    }

    class d implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f93111a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f93112b;

        d(List list, List list2) {
            this.f93111a = list;
            this.f93112b = list2;
        }

        public void handleException(Object obj, Exception exc) {
            synchronized (this.f93111a) {
                this.f93112b.add(exc);
                this.f93111a.notifyAll();
            }
        }

        public void receiveMessage(Object obj, Message message) {
            synchronized (this.f93111a) {
                this.f93111a.add(message);
                this.f93111a.notifyAll();
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ResolverListener f93114a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f93115b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Message f93116c;

        e(ResolverListener resolverListener, Object obj, Message message) {
            this.f93114a = resolverListener;
            this.f93115b = obj;
            this.f93116c = message;
        }

        public void run() {
            this.f93114a.receiveMessage(this.f93115b, this.f93116c);
        }
    }

    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f93118a;

        f(h hVar) {
            this.f93118a = hVar;
        }

        public void run() {
            g.this.S3(this.f93118a);
        }
    }

    /* renamed from: net.posick.mdns.g$g  reason: collision with other inner class name */
    protected class C0585g implements ResolverListener {
        protected C0585g() {
        }

        public void handleException(Object obj, Exception exc) {
        }

        public void receiveMessage(Object obj, Message message) {
            Header header = message.getHeader();
            int rcode = message.getRcode();
            int opcode = header.getOpcode();
            if (!g.this.f93098l || !header.getFlag(6)) {
                if (opcode == 0 || opcode == 1 || opcode == 2 || opcode == 4) {
                    if (header.getFlag(0) || header.getFlag(5)) {
                        g.this.r(MulticastDNSUtils.extractRecords(message, 1, 2, 3), 3);
                    } else {
                        return;
                    }
                } else if (opcode == 5) {
                    g.f93086t.logp(Level.SEVERE, getClass().getName(), "receiveMessage", "Updates from the network are not allowed!");
                    return;
                }
                if (g.this.f93087a) {
                    Logger c10 = g.f93086t;
                    Level level = Level.INFO;
                    String name = getClass().getName();
                    c10.logp(level, name, "receiveMessage", "RCode: " + Rcode.string(rcode));
                    Logger c11 = g.f93086t;
                    Level level2 = Level.INFO;
                    String name2 = getClass().getName();
                    c11.logp(level2, name2, "receiveMessage", "Opcode: " + Opcode.string(opcode));
                    return;
                }
                return;
            }
            Logger c12 = g.f93086t;
            Level level3 = Level.WARNING;
            String name3 = getClass().getName();
            c12.logp(level3, name3, "receiveMessage", "Truncated Message Ignored : RCode: " + Rcode.string(rcode) + "; Opcode: " + Opcode.string(opcode));
        }
    }

    public class h implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        private final Object f93121a;

        /* renamed from: b  reason: collision with root package name */
        private final Message f93122b;

        /* renamed from: c  reason: collision with root package name */
        private final ResolverListener f93123c;

        public h(Object obj, Message message, ResolverListener resolverListener) {
            this.f93121a = obj;
            this.f93122b = message;
            this.f93123c = resolverListener;
        }

        public boolean equals(Object obj) {
            ResolverListener resolverListener;
            if (this == obj || (resolverListener = this.f93123c) == obj) {
                return true;
            }
            if (obj instanceof h) {
                return resolverListener == ((h) obj).f93123c;
            }
            return false;
        }

        public void handleException(Object obj, Exception exc) {
            Object obj2 = this.f93121a;
            if (obj2 == null || obj2.equals(obj)) {
                this.f93123c.handleException(this.f93121a, exc);
                g.this.S3(this);
            }
        }

        public int hashCode() {
            return this.f93123c.hashCode();
        }

        public void receiveMessage(Object obj, Message message) {
            Header header = message.getHeader();
            if ((header.getFlag(0) || header.getFlag(5) || header.getFlag(10)) && MulticastDNSUtils.answersAny(this.f93122b, message)) {
                this.f93123c.receiveMessage(this.f93121a, message);
                g.this.S3(this);
            }
        }
    }

    public class i implements ResolverListener {
        public i() {
        }

        public void handleException(Object obj, Exception exc) {
        }

        public void receiveMessage(Object obj, Message message) {
            Logger c10;
            Level level;
            String name;
            String str;
            int rcode = message.getRcode();
            Header header = message.getHeader();
            int opcode = header.getOpcode();
            if (!header.getFlag(0) && !header.getFlag(5)) {
                if (!header.getFlag(6) || !g.this.f93098l) {
                    if (g.this.f93087a) {
                        g.f93086t.logp(Level.INFO, getClass().getName(), "receiveMessage", "RCode: " + Rcode.string(rcode));
                        g.f93086t.logp(Level.INFO, getClass().getName(), "receiveMessage", "Opcode: " + Opcode.string(opcode));
                    }
                    if (opcode == 0 || opcode == 1) {
                        Message x10 = g.this.f93091e.x(message, 4);
                        if (x10 != null) {
                            Header header2 = x10.getHeader();
                            if (header2.getCount(1) <= 0 && header2.getCount(2) <= 0) {
                                if (header2.getCount(3) <= 0) {
                                    if (g.this.f93087a) {
                                        c10 = g.f93086t;
                                        level = Level.INFO;
                                        name = getClass().getName();
                                        str = "No response, client knows answer.";
                                    } else {
                                        return;
                                    }
                                }
                            }
                            if (g.this.f93087a) {
                                g.f93086t.logp(Level.INFO, getClass().getName(), "receiveMessage", "Query Reply ID: " + obj + "\n" + x10);
                            }
                            header2.setFlag(5);
                            header2.setFlag(0);
                            g.this.z(x10);
                            return;
                        }
                        return;
                    } else if (opcode == 2 || opcode == 4 || opcode == 5) {
                        try {
                            c10 = g.f93086t;
                            level = Level.WARNING;
                            name = getClass().getName();
                            str = "Received Invalid Request - Opcode: " + Opcode.string(opcode);
                        } catch (Exception e10) {
                            g.f93086t.log(Level.WARNING, "Error replying to query - " + e10.getMessage(), e10);
                            return;
                        }
                    } else {
                        return;
                    }
                    c10.logp(level, name, "receiveMessage", str);
                    return;
                }
                g.f93086t.logp(Level.WARNING, getClass().getName(), "receiveMessage", "Truncated Message : RCode: " + Rcode.string(rcode) + "; Opcode: " + Opcode.string(opcode) + " - Ignoring subsequent known answer records.");
            }
        }
    }

    public g() throws IOException {
        this(false);
    }

    public g(InetAddress inetAddress, InetAddress inetAddress2) throws IOException {
        byte[] hardwareAddress;
        this.f93087a = false;
        this.f93088b = false;
        ListenerProcessor<ResolverListener> listenerProcessor = new ListenerProcessor<>(ResolverListener.class);
        this.f93089c = listenerProcessor;
        this.f93090d = listenerProcessor.g();
        this.f93095i = b.f93035r3;
        this.f93098l = false;
        this.f93099m = 6000;
        this.f93100n = 500;
        this.f93101o = 1000;
        this.f93102p = new ArrayList();
        a aVar = new a();
        this.f93103q = aVar;
        this.f93104r = net.posick.mdns.utils.b.f();
        this.f93087a = Options.check("mdns_verbose") || Options.check("verbose");
        this.f93088b = Options.check("mdns_cache_verbose") || Options.check("cache_verbose");
        this.f93104r.h(new b(), 1, 1, TimeUnit.MINUTES);
        e eVar = e.f93056i;
        this.f93091e = eVar;
        if (eVar.m() == null) {
            this.f93091e.B(aVar);
        }
        m(inetAddress2);
        if (inetAddress != null) {
            this.f93102p.add(new net.posick.mdns.net.a(inetAddress, inetAddress2, this.f93095i, this));
        } else {
            HashSet<InetAddress> hashSet = new HashSet<>();
            HashSet hashSet2 = new HashSet();
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.isUp() && !nextElement.isVirtual() && !nextElement.isLoopback() && (hardwareAddress = nextElement.getHardwareAddress()) != null) {
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b10 : hardwareAddress) {
                        sb2.append(Integer.toHexString(b10 & 255));
                        sb2.append(":");
                    }
                    if (sb2.length() > 1) {
                        sb2.setLength(sb2.length() - 1);
                    }
                    String sb3 = sb2.toString();
                    if (!hashSet2.contains(sb3)) {
                        hashSet2.add(sb3);
                        Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement2 = inetAddresses.nextElement();
                            if (inetAddress2.getAddress().length == nextElement2.getAddress().length) {
                                hashSet.add(nextElement2);
                            }
                        }
                    }
                }
            }
            for (InetAddress inetAddress3 : hashSet) {
                if (inetAddress3.getAddress().length == inetAddress2.getAddress().length) {
                    try {
                        this.f93102p.add(new net.posick.mdns.net.a(inetAddress3, inetAddress2, this.f93095i, this));
                    } catch (Exception e10) {
                        f93086t.log(Level.WARNING, "Could not bind to address \"" + inetAddress3 + "\" - " + e10.getMessage(), e10);
                    }
                }
            }
        }
        Runtime.getRuntime().addShutdownHook(new Thread(new c(), getClass().getSimpleName() + " Shutdown Hook"));
        C0585g gVar = new C0585g();
        this.f93092f = gVar;
        c2(gVar);
        for (net.posick.mdns.net.a m10 : this.f93102p) {
            m10.m();
        }
        i iVar = new i();
        this.f93093g = iVar;
        c2(iVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public g(boolean z10) throws IOException {
        this((InetAddress) null, InetAddress.getByName(z10 ? b.f93037t3 : b.f93036s3));
    }

    /* access modifiers changed from: private */
    public void r(Record[] recordArr, int i10) {
        if (recordArr != null && recordArr.length > 0) {
            for (Record record : recordArr) {
                try {
                    Record clone = MulticastDNSUtils.clone(record);
                    MulticastDNSUtils.setDClassForRecord(clone, clone.getDClass() & 32767);
                    if (clone.getTTL() > 0) {
                        RRset[] answers = this.f93091e.lookupRecords(clone.getName(), clone.getType(), 1).answers();
                        if (answers != null) {
                            if (answers.length > 0) {
                                Record[] extractRecords = MulticastDNSUtils.extractRecords(answers);
                                if (extractRecords != null && extractRecords.length > 0) {
                                    if (this.f93087a) {
                                        f93086t.logp(Level.INFO, getClass().getName(), "updateCache", "Updating Cached Record: " + clone);
                                    }
                                    this.f93091e.C(clone, i10);
                                }
                            }
                        }
                        if (this.f93087a) {
                            f93086t.logp(Level.INFO, getClass().getName(), "updateCache", "Caching Record: " + clone);
                        }
                        this.f93091e.addRecord(clone, i10, (Object) null);
                    } else {
                        this.f93091e.z(clone.getName(), clone.getType());
                    }
                } catch (Exception e10) {
                    if (this.f93087a) {
                        f93086t.log(Level.INFO, "Error caching record - " + e10.getMessage() + kl.a.f87086c + record, e10);
                    }
                }
            }
        }
    }

    public void D1(int i10) {
        Z1(i10, 0);
    }

    public boolean G() {
        for (net.posick.mdns.net.a G : this.f93102p) {
            if (!G.G()) {
                return false;
            }
        }
        return this.f93103q.G() && this.f93104r.e() && this.f93104r.c();
    }

    public boolean G0() {
        for (net.posick.mdns.net.a G0 : this.f93102p) {
            if (G0.G0()) {
                return true;
            }
        }
        return false;
    }

    public Name[] G2() {
        boolean G0 = G0();
        boolean Z2 = Z2();
        return (!G0 || !Z2) ? G0 ? b.f93033p3 : Z2 ? b.f93034q3 : new Name[0] : b.f93032o3;
    }

    public ResolverListener S3(ResolverListener resolverListener) {
        return this.f93089c.j(resolverListener);
    }

    public void Z1(int i10, int i11) {
        this.f93100n = (((long) i10) * 1000) + ((long) i11);
    }

    public boolean Z2() {
        for (net.posick.mdns.net.a Z2 : this.f93102p) {
            if (Z2.Z2()) {
                return true;
            }
        }
        return false;
    }

    public void a(net.posick.mdns.net.c cVar) {
        if (this.f93087a) {
            f93086t.logp(Level.INFO, getClass().getName(), "packetReceived", "mDNS Datagram Received!");
        }
        byte[] b10 = cVar.b();
        if (b10.length <= 0) {
            return;
        }
        if (b10.length >= 12) {
            try {
                Message l10 = l(b10);
                this.f93090d.receiveMessage(Integer.valueOf(l10.getHeader().getID()), l10);
            } catch (IOException e10) {
                Logger logger = f93086t;
                Level level = Level.WARNING;
                logger.log(level, "Error parsing mDNS Packet - " + e10.getMessage() + "\nPacket Data [" + Arrays.toString(b10) + "]", e10);
            }
        } else if (this.f93087a) {
            f93086t.logp(Level.INFO, getClass().getName(), "packetReceived", "Error parsing mDNS Response - Invalid DNS header - too short");
        }
    }

    public ResolverListener c2(ResolverListener resolverListener) {
        return this.f93089c.h(resolverListener);
    }

    public void close() {
        try {
            this.f93091e.close();
        } catch (Exception e10) {
            if (this.f93087a) {
                Logger logger = f93086t;
                Level level = Level.WARNING;
                logger.log(level, "Error closing Cache - " + e10.getMessage(), e10);
            }
        }
        for (net.posick.mdns.net.a close : this.f93102p) {
            try {
                close.close();
            } catch (Exception e11) {
                if (this.f93087a) {
                    Logger logger2 = f93086t;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Error closing multicastProcessor - " + e11.getMessage(), e11);
                }
            }
        }
        this.f93089c.close();
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    /* access modifiers changed from: protected */
    public void g(Message message) {
        if (this.f93096j != null && message.getOPT() == null) {
            message.addRecord(this.f93096j, 3);
        }
    }

    /* access modifiers changed from: protected */
    public Message h(Message message) {
        Message message2 = new Message();
        Header header = message2.getHeader();
        header.setOpcode(0);
        header.setFlag(5);
        header.setFlag(0);
        Record[] sectionArray = message.getSectionArray(2);
        for (Record addRecord : sectionArray) {
            message2.addRecord(addRecord, 1);
        }
        Record[] sectionArray2 = message.getSectionArray(3);
        for (Record addRecord2 : sectionArray2) {
            message2.addRecord(addRecord2, 3);
        }
        return message2;
    }

    public Cache j() {
        return this.f93091e;
    }

    /* access modifiers changed from: protected */
    public Message l(byte[] bArr) throws WireParseException {
        WireParseException wireParseException;
        try {
            return new Message(bArr);
        } catch (IOException e10) {
            if (this.f93087a) {
                e10.printStackTrace(System.err);
            }
            if (!(e10 instanceof WireParseException)) {
                wireParseException = new WireParseException("Error parsing message - " + e10.getMessage());
                wireParseException.setStackTrace(e10.getStackTrace());
            } else {
                wireParseException = (WireParseException) e10;
            }
            throw wireParseException;
        }
    }

    public void m(InetAddress inetAddress) {
        this.f93094h = inetAddress;
    }

    public void q(Cache cache) {
        if (cache instanceof e) {
            e eVar = (e) cache;
            this.f93091e = eVar;
            if (eVar.m() == null) {
                this.f93091e.B(this.f93103q);
                return;
            }
            return;
        }
        try {
            e eVar2 = new e(cache);
            this.f93091e = eVar2;
            if (eVar2.m() == null) {
                this.f93091e.B(this.f93103q);
            }
        } catch (Exception e10) {
            if (this.f93087a) {
                f93086t.log(Level.WARNING, e10.getMessage(), e10);
            }
            throw new IllegalArgumentException("Could not set Cache - " + e10.getMessage());
        }
    }

    public Message send(Message message) throws IOException {
        if (message != null) {
            Message message2 = (Message) message.clone();
            int opcode = message2.getHeader().getOpcode();
            if (opcode == 0 || opcode == 1) {
                Message x10 = this.f93091e.x(message2, 1);
                if (MulticastDNSUtils.answersAll(message2, x10)) {
                    return x10;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                sendAsync(message2, new d(arrayList, arrayList2));
                net.posick.mdns.utils.d.a(arrayList);
                if (arrayList2.size() > 0) {
                    Exception exc = (Exception) arrayList2.get(0);
                    IOException iOException = new IOException(exc.getMessage());
                    iOException.setStackTrace(exc.getStackTrace());
                    throw iOException;
                }
            } else if (opcode == 5) {
                y1(message2, false);
            } else {
                throw new IOException("Don't know what to do with Opcode: " + Opcode.string(opcode) + " queries.");
            }
            return this.f93091e.x(message2, 1);
        }
        throw new IOException("Query is null");
    }

    public Object sendAsync(Message message, ResolverListener resolverListener) {
        Message message2 = (Message) message.clone();
        Integer valueOf = Integer.valueOf(message2.getHeader().getID());
        int opcode = message2.getHeader().getOpcode();
        h hVar = new h(valueOf, message2, resolverListener);
        c2(hVar);
        if (opcode == 0 || opcode == 1) {
            try {
                Message x10 = this.f93091e.x(message2, 1);
                if (x10 != null && x10.getRcode() == 0 && MulticastDNSUtils.answersAll(message2, x10)) {
                    this.f93104r.a(new e(resolverListener, valueOf, x10));
                }
                try {
                    y1(message2, false);
                } catch (IOException e10) {
                    S3(hVar);
                    resolverListener.handleException(valueOf, e10);
                }
                int intValue = Options.intValue("mdns_resolve_wait");
                long currentTimeMillis = System.currentTimeMillis();
                if (intValue <= 0) {
                    intValue = 500;
                }
                this.f93104r.g(new f(hVar), currentTimeMillis + ((long) intValue), TimeUnit.MILLISECONDS);
            } catch (Exception e11) {
                resolverListener.handleException(valueOf, e11);
            }
        } else {
            if (opcode != 5) {
                e = new IOException("Don't know what to do with Opcode: " + Opcode.string(opcode) + " queries.");
            } else {
                try {
                    y1(message2, false);
                } catch (Exception e12) {
                    e = e12;
                }
            }
            resolverListener.handleException(valueOf, e);
            S3(hVar);
        }
        return valueOf;
    }

    public void setEDNS(int i10) {
        setEDNS(i10, 0, 0, (List) null);
    }

    public void setEDNS(int i10, int i11, int i12, List list) {
        if (i10 == 0 || i10 == -1) {
            if (i11 == 0) {
                i11 = 1280;
            }
            this.f93096j = new OPTRecord(i11, 0, i10, i12, list);
            return;
        }
        throw new IllegalArgumentException("invalid EDNS level - must be 0 or -1");
    }

    public void setIgnoreTruncation(boolean z10) {
        this.f93098l = z10;
    }

    public void setPort(int i10) {
        this.f93095i = i10;
    }

    public void setTCP(boolean z10) {
    }

    public void setTSIGKey(TSIG tsig) {
        this.f93097k = tsig;
    }

    public void setTimeout(int i10) {
        setTimeout(i10, 0);
    }

    public void setTimeout(int i10, int i11) {
        this.f93099m = (((long) i10) * 1000) + ((long) i11);
    }

    /* access modifiers changed from: protected */
    public int x(Message message, Message message2, byte[] bArr, TSIG tsig) {
        if (tsig == null) {
            return 0;
        }
        int verify = tsig.verify(message2, bArr, message.getTSIG());
        if (this.f93087a) {
            Logger logger = f93086t;
            Level level = Level.INFO;
            String name = getClass().getName();
            logger.logp(level, name, "verifyTSIG", "TSIG verify: " + Rcode.TSIGstring(verify));
        }
        return verify;
    }

    /* access modifiers changed from: protected */
    public void y(Message message) throws IOException {
        Header header = message.getHeader();
        header.setID(0);
        g(message);
        TSIG tsig = this.f93097k;
        if (tsig != null) {
            tsig.apply(message, (TSIGRecord) null);
        }
        byte[] wire = message.toWire(65535);
        for (net.posick.mdns.net.a next : this.f93102p) {
            OPTRecord opt = message.getOPT();
            if (wire.length <= (opt != null ? opt.getPayloadSize() : next.q())) {
                try {
                    next.h(wire);
                } catch (Exception e10) {
                    this.f93090d.handleException(Integer.valueOf(message.getHeader().getID()), e10);
                }
            } else if (!header.getFlag(0)) {
                Message[] splitMessage = MulticastDNSUtils.splitMessage(message);
                for (Message y10 : splitMessage) {
                    y(y10);
                }
                return;
            } else {
                throw new IOException("DNS Message too large! - " + wire.length + " bytes in size.");
            }
        }
    }

    public void y1(Message message, boolean z10) throws IOException {
        if (this.f93087a) {
            f93086t.logp(Level.INFO, getClass().getName(), "broadcast", "Broadcasting Query to " + this.f93094h.getHostAddress() + ":" + this.f93095i);
        }
        if (message.getHeader().getOpcode() == 5) {
            r(MulticastDNSUtils.extractRecords(message, 0, 1, 2, 3), 4);
            message = h(message);
        } else if (z10) {
            Message x10 = this.f93091e.x(message, 1);
            Integer[] numArr = {1, 3, 2};
            for (int i10 = 0; i10 < 3; i10++) {
                Integer num = numArr[i10];
                Record[] sectionArray = x10.getSectionArray(num.intValue());
                if (sectionArray != null && sectionArray.length > 0) {
                    for (Record record : sectionArray) {
                        if (!message.findRecord(record)) {
                            message.addRecord(record, num.intValue());
                        }
                    }
                }
            }
        }
        y(message);
    }

    /* access modifiers changed from: protected */
    public void z(Message message) throws IOException {
        if (this.f93087a) {
            Logger logger = f93086t;
            Level level = Level.INFO;
            String name = getClass().getName();
            logger.logp(level, name, "writeResponse", "Writing Response to " + this.f93094h.getHostAddress() + ":" + this.f93095i);
        }
        Header header = message.getHeader();
        header.setFlag(5);
        header.setFlag(0);
        header.setRcode(0);
        y(message);
    }
}
