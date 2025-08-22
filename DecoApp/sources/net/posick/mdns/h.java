package net.posick.mdns;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.utils.ListenerProcessor;
import org.xbill.DNS.ExtendedResolver;
import org.xbill.DNS.Header;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.Options;
import org.xbill.DNS.Record;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.TSIG;

public class h implements j {
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f93126i = net.posick.mdns.utils.c.b(h.class, Options.check("mds_verbose") || Options.check("verbose"));

    /* renamed from: a  reason: collision with root package name */
    private final boolean f93127a;

    /* renamed from: b  reason: collision with root package name */
    protected ListenerProcessor<ResolverListener> f93128b;

    /* renamed from: c  reason: collision with root package name */
    protected ResolverListener f93129c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f93130d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f93131e;

    /* renamed from: f  reason: collision with root package name */
    protected j[] f93132f;

    /* renamed from: g  reason: collision with root package name */
    protected Resolver[] f93133g;

    /* renamed from: h  reason: collision with root package name */
    protected ResolverListener f93134h;

    class a implements ResolverListener {
        a() {
        }

        public void handleException(Object obj, Exception exc) {
            h.this.f93129c.handleException(obj, exc);
        }

        public void receiveMessage(Object obj, Message message) {
            h.this.f93129c.receiveMessage(obj, message);
        }
    }

    class b implements ResolverListener {
        b() {
        }

        public void handleException(Object obj, Exception exc) {
            h.this.f93129c.handleException(obj, exc);
        }

        public void receiveMessage(Object obj, Message message) {
            h.this.f93129c.receiveMessage(obj, message);
        }
    }

    protected static class c implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedList f93137a = new LinkedList();

        /* renamed from: b  reason: collision with root package name */
        private final List f93138b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private h f93139c;

        /* renamed from: d  reason: collision with root package name */
        private Message f93140d;

        /* renamed from: e  reason: collision with root package name */
        private ResolverListener f93141e;

        /* renamed from: f  reason: collision with root package name */
        private int f93142f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f93143g = false;

        public c(h hVar, Message message, ResolverListener resolverListener) {
            this.f93139c = hVar;
            this.f93140d = message;
            this.f93141e = resolverListener;
            this.f93143g = Options.check("mdns_verbose");
        }

        public Message e(int i10) throws IOException {
            boolean z10;
            Message message = (Message) this.f93140d.clone();
            Header header = message.getHeader();
            int i11 = 1;
            try {
                Message[] f10 = f(true, i10);
                int i12 = 0;
                if (f10 == null || f10.length <= 0) {
                    z10 = false;
                } else {
                    header.setRcode(0);
                    header.setOpcode(0);
                    header.setFlag(0);
                    int length = f10.length;
                    int i13 = 0;
                    boolean z11 = false;
                    while (i13 < length) {
                        Message message2 = f10[i13];
                        Header header2 = message2.getHeader();
                        if (header2.getRcode() == 0) {
                            if (header2.getFlag(5)) {
                                header.setFlag(5);
                            }
                            if (header2.getFlag(10)) {
                                header.setFlag(10);
                            }
                            int[] iArr = new int[3];
                            iArr[i12] = i11;
                            iArr[i11] = 3;
                            iArr[2] = 2;
                            int i14 = i12;
                            while (i14 < 3) {
                                int i15 = iArr[i14];
                                Record[] sectionArray = message2.getSectionArray(i15);
                                if (sectionArray != null && sectionArray.length > 0) {
                                    int length2 = sectionArray.length;
                                    for (int i16 = i12; i16 < length2; i16++) {
                                        Record record = sectionArray[i16];
                                        if (!message.findRecord(record)) {
                                            message.addRecord(record, i15);
                                            z11 = true;
                                        }
                                    }
                                }
                                i14++;
                                i12 = 0;
                            }
                        }
                        i13++;
                        i11 = 1;
                        i12 = 0;
                    }
                    z10 = z11;
                }
                if (!z10) {
                    header.setRcode(3);
                }
                return message;
            } catch (Exception e10) {
                if (e10 instanceof IOException) {
                    throw ((IOException) e10);
                }
                IOException iOException = new IOException(e10.getMessage());
                iOException.setStackTrace(e10.getStackTrace());
                throw iOException;
            }
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(5:8|9|(2:11|12)|13|14) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0026 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.xbill.DNS.Message[] f(boolean r5, int r6) throws java.lang.Exception {
            /*
                r4 = this;
                if (r5 == 0) goto L_0x002b
                long r0 = java.lang.System.currentTimeMillis()
                long r5 = (long) r6
                long r0 = r0 + r5
            L_0x0008:
                boolean r5 = r4.g()
                if (r5 != 0) goto L_0x002b
                long r5 = java.lang.System.currentTimeMillis()
                int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r2 >= 0) goto L_0x002b
                java.util.LinkedList r2 = r4.f93137a
                monitor-enter(r2)
                boolean r3 = r4.g()     // Catch:{ all -> 0x0028 }
                if (r3 != 0) goto L_0x0026
                java.util.LinkedList r3 = r4.f93137a     // Catch:{ InterruptedException -> 0x0026 }
                long r5 = r0 - r5
                r3.wait(r5)     // Catch:{ InterruptedException -> 0x0026 }
            L_0x0026:
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                goto L_0x0008
            L_0x0028:
                r5 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                throw r5
            L_0x002b:
                java.util.LinkedList r5 = r4.f93137a
                int r5 = r5.size()
                if (r5 <= 0) goto L_0x0087
                java.util.LinkedList r5 = new java.util.LinkedList
                r5.<init>()
                java.util.LinkedList r6 = new java.util.LinkedList
                r6.<init>()
                java.util.LinkedList r0 = r4.f93137a
                java.util.Iterator r0 = r0.iterator()
            L_0x0043:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0065
                java.lang.Object r1 = r0.next()
                net.posick.mdns.h$d r1 = (net.posick.mdns.h.d) r1
                boolean r2 = r1.d()
                if (r2 == 0) goto L_0x005d
                java.lang.Exception r1 = r1.a()
                r6.add(r1)
                goto L_0x0043
            L_0x005d:
                org.xbill.DNS.Message r1 = r1.c()
                r5.add(r1)
                goto L_0x0043
            L_0x0065:
                int r0 = r5.size()
                if (r0 <= 0) goto L_0x0078
                int r6 = r5.size()
                org.xbill.DNS.Message[] r6 = new org.xbill.DNS.Message[r6]
                java.lang.Object[] r5 = r5.toArray(r6)
                org.xbill.DNS.Message[] r5 = (org.xbill.DNS.Message[]) r5
                return r5
            L_0x0078:
                int r5 = r6.size()
                if (r5 > 0) goto L_0x007f
                goto L_0x0087
            L_0x007f:
                r5 = 0
                java.lang.Object r5 = r6.get(r5)
                java.lang.Exception r5 = (java.lang.Exception) r5
                throw r5
            L_0x0087:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.h.c.f(boolean, int):org.xbill.DNS.Message[]");
        }

        public boolean g() {
            return this.f93137a.size() >= this.f93142f;
        }

        public boolean h() {
            Iterator it2 = this.f93137a.iterator();
            while (it2.hasNext()) {
                if (!((d) it2.next()).d()) {
                    return false;
                }
            }
            return true;
        }

        public void handleException(Object obj, Exception exc) {
            if (this.f93138b.size() != 0 && (!this.f93138b.contains(obj) || this != obj || !equals(obj))) {
                h.f93126i.logp(Level.FINE, getClass().getName(), "handleException", "!!!!! Exception Received for ID - " + obj + com.alibaba.android.arouter.utils.b.f17338h);
                synchronized (this.f93137a) {
                    this.f93137a.add(new d(obj, exc));
                    this.f93137a.notifyAll();
                }
                ResolverListener resolverListener = this.f93141e;
                if (resolverListener != null) {
                    resolverListener.handleException(this, exc);
                }
            } else if (this.f93143g) {
                String str = "!!!!! Exception Disgarded ";
                if (this.f93138b.size() == 0 || (this.f93138b.contains(obj) && this == obj && equals(obj))) {
                    str = str + "[Request ID does not match Response ID - " + obj + " ] ";
                }
                h.f93126i.logp(Level.FINE, getClass().getName(), "handleException", str, exc);
            }
        }

        public Object i() {
            boolean z10;
            j[] jVarArr;
            Resolver[] resolverArr;
            int i10 = 0;
            this.f93142f = 0;
            this.f93138b.clear();
            if (!i.l0(this.f93140d) || (resolverArr = this.f93139c.f93133g) == null || resolverArr.length <= 0) {
                z10 = false;
            } else {
                int length = resolverArr.length;
                int i11 = 0;
                z10 = false;
                while (i11 < length) {
                    this.f93138b.add(resolverArr[i11].sendAsync(this.f93140d, this));
                    this.f93142f++;
                    i11++;
                    z10 = true;
                }
            }
            if (i.d0(this.f93140d) && (jVarArr = this.f93139c.f93132f) != null && jVarArr.length > 0) {
                int length2 = jVarArr.length;
                int i12 = 0;
                while (i10 < length2) {
                    this.f93138b.add(jVarArr[i10].sendAsync(this.f93140d, this));
                    this.f93142f++;
                    i10++;
                    i12 = 1;
                }
                i10 = i12;
            }
            if (!z10 && i10 == 0) {
                h.f93126i.logp(Level.SEVERE, getClass().getName(), "start", "Could not execute query, no Unicast Resolvers or Multicast Queriers were available\n" + this.f93140d);
            }
            return this;
        }

        public void receiveMessage(Object obj, Message message) {
            if (this.f93138b.size() == 0 || this.f93138b.contains(obj) || this == obj || equals(obj) || MulticastDNSUtils.answersAny(this.f93140d, message)) {
                h.f93126i.logp(Level.FINE, getClass().getName(), "receiveMessage", "!!!! Message Received - " + obj + " - " + this.f93140d.getQuestion());
                synchronized (this.f93137a) {
                    this.f93137a.add(new d((Object) this, message));
                    this.f93137a.notifyAll();
                }
                ResolverListener resolverListener = this.f93141e;
                if (resolverListener != null) {
                    resolverListener.receiveMessage(this, message);
                }
            } else if (this.f93143g) {
                String str = "!!!!! Message Disgarded ";
                if (this.f93138b.size() != 0 && (!this.f93138b.contains(obj) || this != obj || !equals(obj))) {
                    str = str + "[Request ID does not match Response ID] ";
                }
                if (!MulticastDNSUtils.answersAny(this.f93140d, message)) {
                    str = str + "[Response does not answer Query]";
                }
                h.f93126i.logp(Level.FINE, getClass().getName(), "receiveMessage", str + "\n" + message);
            }
        }
    }

    protected static class d {

        /* renamed from: a  reason: collision with root package name */
        private Object f93144a;

        /* renamed from: b  reason: collision with root package name */
        private Message f93145b;

        /* renamed from: c  reason: collision with root package name */
        private Exception f93146c;

        protected d(Object obj, Exception exc) {
            this.f93145b = null;
            this.f93144a = obj;
            this.f93146c = exc;
        }

        protected d(Object obj, Message message) {
            this.f93146c = null;
            this.f93144a = obj;
            this.f93145b = message;
        }

        public Exception a() {
            return this.f93146c;
        }

        public Object b() {
            return this.f93144a;
        }

        public Message c() {
            return this.f93145b;
        }

        public boolean d() {
            return this.f93146c != null;
        }
    }

    public h() throws IOException {
        this(true, false, new Resolver[]{new ExtendedResolver()});
    }

    public h(boolean z10, boolean z11) throws IOException {
        this(z10, z11, (Resolver[]) null);
    }

    public h(boolean z10, boolean z11, Resolver resolver) throws IOException {
        this(z10, z11, new Resolver[]{resolver});
    }

    public h(boolean z10, boolean z11, Resolver[] resolverArr) throws IOException {
        g gVar;
        IOException iOException;
        IOException e10;
        ListenerProcessor<ResolverListener> listenerProcessor = new ListenerProcessor<>(ResolverListener.class);
        this.f93128b = listenerProcessor;
        this.f93129c = listenerProcessor.g();
        this.f93130d = false;
        this.f93131e = false;
        this.f93134h = new a();
        this.f93127a = Options.check("mdns_verbose");
        if (resolverArr == null || resolverArr.length == 0) {
            this.f93133g = new Resolver[]{new ExtendedResolver()};
        } else {
            this.f93133g = resolverArr;
        }
        g gVar2 = null;
        if (z10) {
            try {
                gVar = new g(false);
                this.f93130d = true;
                iOException = null;
            } catch (IOException e11) {
                if (this.f93127a) {
                    f93126i.log(Level.WARNING, "Error constructing IPv4 mDNS Responder - " + e11.getMessage(), e11);
                }
                iOException = e11;
                gVar = null;
            }
        } else {
            gVar = null;
            iOException = null;
        }
        if (z11) {
            try {
                g gVar3 = new g(true);
                this.f93131e = true;
                gVar2 = gVar3;
                e10 = null;
            } catch (IOException e12) {
                e10 = e12;
                if (this.f93127a) {
                    f93126i.log(Level.WARNING, "Error constructing IPv6 mDNS Responder - " + e10.getMessage(), e10);
                }
            }
        } else {
            e10 = null;
        }
        if (gVar != null && gVar2 != null) {
            this.f93132f = new j[]{gVar, gVar2};
            gVar.c2(this.f93134h);
        } else if (gVar != null) {
            this.f93132f = new j[]{gVar};
            gVar.c2(this.f93134h);
            return;
        } else if (gVar2 != null) {
            this.f93132f = new j[]{gVar2};
        } else if (iOException != null) {
            throw iOException;
        } else if (e10 != null) {
            throw e10;
        } else {
            return;
        }
        gVar2.c2(this.f93134h);
    }

    public void D1(int i10) {
        for (j timeout : this.f93132f) {
            timeout.setTimeout(i10);
        }
    }

    public boolean G() {
        for (j G : this.f93132f) {
            if (!G.G()) {
                return false;
            }
        }
        return true;
    }

    public boolean G0() {
        return this.f93130d;
    }

    public Name[] G2() {
        boolean z10 = this.f93130d;
        return (!z10 || !this.f93131e) ? z10 ? b.f93033p3 : this.f93131e ? b.f93034q3 : new Name[0] : b.f93032o3;
    }

    public ResolverListener S3(ResolverListener resolverListener) {
        for (j S3 : this.f93132f) {
            S3.S3(resolverListener);
        }
        return resolverListener;
    }

    public void Z1(int i10, int i11) {
        for (j timeout : this.f93132f) {
            timeout.setTimeout(i10, i11);
        }
    }

    public boolean Z2() {
        return this.f93131e;
    }

    public Resolver[] c() {
        return this.f93133g;
    }

    public ResolverListener c2(ResolverListener resolverListener) {
        for (j c22 : this.f93132f) {
            c22.c2(resolverListener);
        }
        return resolverListener;
    }

    public void close() {
        for (j close : this.f93132f) {
            try {
                close.close();
            } catch (Exception e10) {
                if (this.f93127a) {
                    f93126i.log(Level.WARNING, "Error closing Responder: " + e10.getMessage(), e10);
                }
            }
        }
    }

    public Message send(Message message) throws IOException {
        c cVar = new c(this, message, (ResolverListener) null);
        cVar.i();
        return cVar.e(j.D3);
    }

    public Object sendAsync(Message message, ResolverListener resolverListener) {
        c cVar = new c(this, message, resolverListener);
        cVar.i();
        return cVar;
    }

    public void setEDNS(int i10) {
        for (j edns : this.f93132f) {
            edns.setEDNS(i10);
        }
        for (Resolver edns2 : this.f93133g) {
            edns2.setEDNS(i10);
        }
    }

    public void setEDNS(int i10, int i11, int i12, List list) {
        for (j edns : this.f93132f) {
            edns.setEDNS(i10, i11, i12, list);
        }
        for (Resolver edns2 : this.f93133g) {
            edns2.setEDNS(i10, i11, i12, list);
        }
    }

    public void setIgnoreTruncation(boolean z10) {
        for (j ignoreTruncation : this.f93132f) {
            ignoreTruncation.setIgnoreTruncation(z10);
        }
        for (Resolver ignoreTruncation2 : this.f93133g) {
            ignoreTruncation2.setIgnoreTruncation(z10);
        }
    }

    public void setPort(int i10) {
        for (j port : this.f93132f) {
            port.setPort(i10);
        }
    }

    public void setTCP(boolean z10) {
        for (Resolver tcp : this.f93133g) {
            tcp.setTCP(z10);
        }
    }

    public void setTSIGKey(TSIG tsig) {
        for (j tSIGKey : this.f93132f) {
            tSIGKey.setTSIGKey(tsig);
        }
        for (Resolver tSIGKey2 : this.f93133g) {
            tSIGKey2.setTSIGKey(tsig);
        }
    }

    public void setTimeout(int i10) {
        for (j timeout : this.f93132f) {
            timeout.setTimeout(i10);
        }
        for (Resolver timeout2 : this.f93133g) {
            timeout2.setTimeout(i10);
        }
    }

    public void setTimeout(int i10, int i11) {
        for (j timeout : this.f93132f) {
            timeout.setTimeout(i10, i11);
        }
        for (Resolver timeout2 : this.f93133g) {
            timeout2.setTimeout(i10, i11);
        }
    }

    public void y1(Message message, boolean z10) throws IOException {
        IOException e10 = null;
        boolean z11 = false;
        for (j y12 : this.f93132f) {
            try {
                y12.y1(message, z10);
                z11 = true;
            } catch (IOException e11) {
                e10 = e11;
            }
        }
        for (Resolver sendAsync : this.f93133g) {
            sendAsync.sendAsync(message, new b());
        }
        if (!z11 && e10 != null) {
            throw e10;
        }
    }
}
