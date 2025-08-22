package net.posick.mdns;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.utils.ListenerProcessor;
import net.posick.mdns.utils.b;
import org.xbill.DNS.Header;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;
import org.xbill.DNS.ResolverListener;

public class a extends f {

    /* renamed from: n  reason: collision with root package name */
    static final Logger f93017n = Logger.getLogger(a.class.getName());

    /* renamed from: l  reason: collision with root package name */
    protected List f93018l = new LinkedList();

    /* renamed from: m  reason: collision with root package name */
    b f93019m = b.f();

    /* renamed from: net.posick.mdns.a$a  reason: collision with other inner class name */
    protected class C0583a implements ResolverListener, Runnable {

        /* renamed from: a  reason: collision with root package name */
        private int f93020a;

        /* renamed from: b  reason: collision with root package name */
        private ListenerProcessor<ResolverListener> f93021b;

        /* renamed from: c  reason: collision with root package name */
        private long f93022c;

        C0583a(a aVar) {
            this((ResolverListener) null);
        }

        C0583a(ResolverListener resolverListener) {
            this.f93020a = 0;
            this.f93021b = new ListenerProcessor<>(ResolverListener.class);
            if (resolverListener != null) {
                i(resolverListener);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean e(Record record) {
            if (record != null) {
                for (Message extractRecords : a.this.f93084g) {
                    for (Record record2 : MulticastDNSUtils.extractRecords(extractRecords, 0)) {
                        Name name = record2.getName();
                        Name name2 = record.getName();
                        int type = record2.getType();
                        int type2 = record.getType();
                        int dClass = record2.getDClass();
                        int dClass2 = record.getDClass();
                        if (type == 255 || type == type2) {
                            if (!name.equals(name2) && !name.subdomain(name2)) {
                                if (!name2.toString().endsWith(com.alibaba.android.arouter.utils.b.f17338h + name.toString())) {
                                    continue;
                                }
                            }
                            if (dClass == 255 || (dClass & 32767) == (dClass2 & 32767)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        public void f() {
            this.f93021b.close();
        }

        /* access modifiers changed from: package-private */
        public Message[] g() {
            return a.this.f93084g;
        }

        /* access modifiers changed from: package-private */
        public boolean h(Message message) {
            for (Record e10 : MulticastDNSUtils.extractRecords(message, 1, 2, 3)) {
                if (e(e10)) {
                    return true;
                }
            }
            return false;
        }

        public void handleException(Object obj, Exception exc) {
            this.f93021b.g().handleException(obj, exc);
        }

        /* access modifiers changed from: package-private */
        public ResolverListener i(ResolverListener resolverListener) {
            return this.f93021b.h(resolverListener);
        }

        /* access modifiers changed from: package-private */
        public ResolverListener j(ResolverListener resolverListener) {
            return this.f93021b.j(resolverListener);
        }

        public void receiveMessage(Object obj, Message message) {
            if (message != null) {
                Header header = message.getHeader();
                if ((header.getFlag(0) || header.getFlag(5)) && h(message)) {
                    this.f93021b.g().receiveMessage(obj, message);
                }
            }
        }

        public void run() {
            String str;
            Logger logger = a.f93017n;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                long currentTimeMillis = System.currentTimeMillis();
                String name = getClass().getName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Broadcasting Query for Browse.");
                if (this.f93022c <= 0) {
                    str = "";
                } else {
                    str = " Last broadcast was " + (((double) (currentTimeMillis - this.f93022c)) / 1000.0d) + " seconds ago.";
                }
                sb2.append(str);
                logger.logp(level, name, "run", sb2.toString());
                this.f93022c = System.currentTimeMillis();
            }
            try {
                int i10 = this.f93020a;
                int min = i10 > 0 ? Math.min(i10 * 2, 3600) : 1;
                this.f93020a = min;
                a.this.f93019m.g(this, (long) min, TimeUnit.SECONDS);
                if (logger.isLoggable(level)) {
                    logger.logp(level, getClass().getName(), "run", "Broadcasting Query for Browse Operation.");
                }
                for (Message clone : a.this.f93084g) {
                    a.this.f93079b.y1((Message) clone.clone(), false);
                }
            } catch (Exception e10) {
                a.f93017n.log(Level.WARNING, "Error broadcasting query for browse - " + e10.getMessage(), e10);
            }
        }
    }

    protected a() {
    }

    protected a(Message message) {
        super(message);
    }

    public a(String... strArr) throws IOException {
        super(strArr);
    }

    public a(String[] strArr, int i10) throws IOException {
        super(strArr, i10);
    }

    public a(String[] strArr, int i10, int i11) throws IOException {
        super(strArr, i10, i11);
    }

    public a(Name... nameArr) {
        super(nameArr);
    }

    public a(Name[] nameArr, int i10) {
        super(nameArr, i10);
    }

    public a(Name[] nameArr, int i10, int i11) {
        super(nameArr, i10, i11);
    }

    public synchronized void N(ResolverListener resolverListener) {
        if (resolverListener == null) {
            Logger logger = f93017n;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                logger.logp(level, getClass().getName(), "start", "Error sending asynchronous query, listener is null!");
            }
            throw new NullPointerException("Error sending asynchronous query, listener is null!");
        }
        Message[] messageArr = this.f93084g;
        if (messageArr != null) {
            if (messageArr.length != 0) {
                C0583a aVar = new C0583a(resolverListener);
                this.f93018l.add(aVar);
                this.f93079b.c2(aVar);
                this.f93019m.a(aVar);
            }
        }
        Logger logger2 = f93017n;
        Level level2 = Level.FINE;
        if (logger2.isLoggable(level2)) {
            logger2.logp(level2, getClass().getName(), "start", "Error sending asynchronous query, No queries specified!");
        }
        throw new NullPointerException("Error sending asynchronous query, No queries specified!");
    }

    public void close() {
        for (C0583a f10 : this.f93018l) {
            try {
                f10.f();
            } catch (Exception unused) {
            }
        }
    }
}
