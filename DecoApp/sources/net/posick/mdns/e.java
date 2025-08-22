package net.posick.mdns;

import com.tplink.tpm5.component.analysis.a;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.xbill.DNS.Cache;
import org.xbill.DNS.Header;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.Options;
import org.xbill.DNS.RRset;
import org.xbill.DNS.Record;
import org.xbill.DNS.SetResponse;
import org.xbill.DNS.TTL;

public class e extends Cache implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final String f93054g;

    /* renamed from: h  reason: collision with root package name */
    protected static final Logger f93055h = net.posick.mdns.utils.c.c(e.class.getName(), Options.check("mdns_verbose") || Options.check("dns_verbose") || Options.check("verbose"));

    /* renamed from: i  reason: collision with root package name */
    protected static final e f93056i;

    /* renamed from: a  reason: collision with root package name */
    private a f93057a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public LinkedHashMap f93058b;

    /* renamed from: c  reason: collision with root package name */
    private Field f93059c;

    /* renamed from: d  reason: collision with root package name */
    private Method f93060d;

    /* renamed from: e  reason: collision with root package name */
    private Method f93061e;

    /* renamed from: f  reason: collision with root package name */
    private net.posick.mdns.utils.b f93062f;

    public interface a {
        boolean G();

        void H(RRset rRset, int i10);

        void I(RRset rRset, int i10, int i11);

        void d();

        void end();
    }

    protected static class b {

        /* renamed from: a  reason: collision with root package name */
        private Cache f93063a;

        /* renamed from: b  reason: collision with root package name */
        private Object f93064b;

        /* renamed from: c  reason: collision with root package name */
        private Class f93065c = null;

        /* renamed from: d  reason: collision with root package name */
        private Method f93066d = null;

        /* renamed from: e  reason: collision with root package name */
        private Method f93067e = null;

        /* renamed from: f  reason: collision with root package name */
        private Method f93068f = null;

        /* renamed from: g  reason: collision with root package name */
        private Method f93069g = null;

        /* renamed from: h  reason: collision with root package name */
        private Field f93070h = null;

        /* renamed from: i  reason: collision with root package name */
        private Field f93071i = null;

        protected b(Cache cache, Object obj) throws SecurityException, NoSuchMethodException, NoSuchFieldException, IllegalArgumentException {
            this.f93063a = cache;
            this.f93064b = obj;
            Class<?> cls = obj.getClass();
            this.f93065c = cls;
            this.f93070h = e.j(cls, "expire");
            this.f93071i = e.j(this.f93065c, "credibility");
            this.f93066d = e.l(this.f93065c, a.c.f59350d1, new Class[0]);
            this.f93067e = e.l(this.f93065c, "compareCredibility", new Class[]{Integer.TYPE});
            this.f93068f = e.l(this.f93065c, "getType", new Class[0]);
            this.f93069g = e.l(this.f93065c, "getTTL", new Class[0]);
            AccessibleObject.setAccessible(new AccessibleObject[]{this.f93070h, this.f93071i}, true);
            AccessibleObject.setAccessible(new AccessibleObject[]{this.f93066d, this.f93067e, this.f93068f, this.f93069g, this.f93070h, this.f93071i}, true);
        }

        /* access modifiers changed from: protected */
        public int a(int i10) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            return ((Integer) this.f93067e.invoke(this.f93064b, new Object[]{Integer.valueOf(i10)})).intValue();
        }

        /* access modifiers changed from: protected */
        public boolean b() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            return ((Boolean) this.f93066d.invoke(this.f93064b, new Object[0])).booleanValue();
        }

        public int c() throws IllegalArgumentException, IllegalAccessException {
            return this.f93071i.getInt(this.f93064b);
        }

        /* access modifiers changed from: protected */
        public Object d() {
            return this.f93064b;
        }

        /* access modifiers changed from: protected */
        public int e() throws IllegalArgumentException, IllegalAccessException {
            return this.f93070h.getInt(this.f93064b);
        }

        public int f() throws IllegalArgumentException, IllegalAccessException {
            return e() - ((int) (System.currentTimeMillis() / 1000));
        }

        public long g() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            Long l10;
            Method method = this.f93069g;
            if (method == null || (l10 = (Long) method.invoke(this.f93064b, new Object[0])) == null) {
                return 0;
            }
            return l10.longValue();
        }

        /* access modifiers changed from: protected */
        public int h() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            return ((Integer) this.f93068f.invoke(this.f93064b, new Object[0])).intValue();
        }

        public void i() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            this.f93070h.setInt(this.f93064b, e.limitExpire(g(), (long) this.f93063a.getMaxCache()));
        }
    }

    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private boolean f93072a;

        c(e eVar) {
            this(false);
        }

        c(boolean z10) {
            this.f93072a = z10;
        }

        private void a(b bVar) {
            try {
                if (bVar.d() instanceof RRset) {
                    RRset rRset = (RRset) bVar.d();
                    if (this.f93072a) {
                        for (Record record : MulticastDNSUtils.extractRecords(rRset)) {
                            if (bVar.c() >= 4) {
                                MulticastDNSUtils.setTLLForRecord(record, 0);
                            }
                        }
                    }
                    a m10 = e.this.m();
                    int f10 = bVar.f();
                    if (f10 > 0) {
                        if (rRset.getTTL() > 0) {
                            m10.I(rRset, bVar.c(), f10);
                            return;
                        }
                    }
                    m10.H(rRset, bVar.c());
                    return;
                }
                Logger logger = e.f93055h;
                Level level = Level.INFO;
                String name = getClass().getName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Element is an unexpected type \"");
                sb2.append(bVar.d() != null ? bVar.d().getClass().getName() : "null");
                sb2.append("\"");
                logger.logp(level, name, "processElement", sb2.toString());
            } catch (Exception e10) {
                e.f93055h.log(Level.WARNING, e10.getMessage(), e10);
            }
        }

        public void run() {
            Object[] array;
            Object[] array2;
            try {
                a m10 = e.this.m();
                if (m10 != null && !this.f93072a) {
                    m10.d();
                    synchronized (e.this) {
                        Collection values = e.this.f93058b.values();
                        array = values.toArray(new Object[values.size()]);
                    }
                    for (int i10 = 0; i10 < array.length; i10++) {
                        try {
                            Object obj = array[i10];
                            if (obj instanceof List) {
                                List list = (List) obj;
                                synchronized (e.this) {
                                    array2 = list.toArray(new Object[list.size()]);
                                }
                                for (Object bVar : array2) {
                                    a(new b(e.this, bVar));
                                }
                            } else {
                                a(new b(e.this, obj));
                            }
                        } catch (Exception e10) {
                            e.f93055h.log(Level.WARNING, e10.getMessage(), e10);
                        }
                    }
                    try {
                        m10.end();
                    } catch (Exception e11) {
                        e.f93055h.log(Level.WARNING, e11.getMessage(), e11);
                    }
                }
            } catch (Exception e12) {
                e.f93055h.log(Level.WARNING, e12.getMessage(), e12);
            } catch (Throwable th2) {
                e.f93055h.log(Level.WARNING, th2.getMessage(), th2);
            }
        }
    }

    static {
        e eVar;
        StringBuilder sb2;
        Level level;
        Logger logger;
        String str;
        Class<Cache> cls = Cache.class;
        String str2 = g.class.getSimpleName() + ".cache";
        f93054g = str2;
        e eVar2 = null;
        try {
            File file = new File(str2);
            eVar = (!file.exists() || !file.canRead()) ? new e() : new e(str2);
        } catch (IOException e10) {
            try {
                eVar = new e();
                try {
                    f93055h.log(Level.WARNING, "Error loading default cache values - " + e10.getMessage(), e10);
                } catch (NoSuchFieldException e11) {
                    e = e11;
                    eVar2 = eVar;
                } catch (NoSuchMethodException e12) {
                    e = e12;
                    eVar2 = eVar;
                    logger = f93055h;
                    level = Level.WARNING;
                    sb2 = new StringBuilder();
                    sb2.append("Unrecoverable Error: The base ");
                    sb2.append(cls);
                    str = " class does not implement required methods - ";
                    sb2.append(str);
                    sb2.append(e.getMessage());
                    logger.log(level, sb2.toString(), e);
                    eVar = eVar2;
                    f93056i = eVar;
                }
            } catch (NoSuchFieldException e13) {
                e = e13;
                logger = f93055h;
                level = Level.WARNING;
                sb2 = new StringBuilder();
                sb2.append("Unrecoverable Error: The base ");
                sb2.append(cls);
                str = " class does not implement required fields - ";
                sb2.append(str);
                sb2.append(e.getMessage());
                logger.log(level, sb2.toString(), e);
                eVar = eVar2;
                f93056i = eVar;
            } catch (NoSuchMethodException e14) {
                e = e14;
                logger = f93055h;
                level = Level.WARNING;
                sb2 = new StringBuilder();
                sb2.append("Unrecoverable Error: The base ");
                sb2.append(cls);
                str = " class does not implement required methods - ";
                sb2.append(str);
                sb2.append(e.getMessage());
                logger.log(level, sb2.toString(), e);
                eVar = eVar2;
                f93056i = eVar;
            }
        }
        f93056i = eVar;
    }

    public e() throws NoSuchFieldException, NoSuchMethodException {
        this.f93057a = null;
        this.f93059c = null;
        this.f93060d = null;
        this.f93061e = null;
        this.f93062f = net.posick.mdns.utils.b.f();
        q();
    }

    public e(int i10) throws NoSuchFieldException, NoSuchMethodException {
        super(i10);
        this.f93057a = null;
        this.f93059c = null;
        this.f93060d = null;
        this.f93061e = null;
        this.f93062f = net.posick.mdns.utils.b.f();
        q();
    }

    public e(String str) throws IOException, NoSuchFieldException, NoSuchMethodException {
        super(str);
        this.f93057a = null;
        this.f93059c = null;
        this.f93060d = null;
        this.f93061e = null;
        this.f93062f = net.posick.mdns.utils.b.f();
        q();
    }

    e(Cache cache) throws NoSuchFieldException, NoSuchMethodException, IllegalAccessException {
        this();
        Field declaredField = cache.getClass().getDeclaredField("data");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(cache);
        Field declaredField2 = super.getClass().getDeclaredField("data");
        declaredField2.setAccessible(true);
        declaredField2.set(this, obj);
        q();
    }

    private b h(Name name, int i10, int i11) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        Object invoke = this.f93060d.invoke(this, new Object[]{name, new Integer(i10), new Integer(i11)});
        if (invoke == null) {
            return null;
        }
        try {
            return new b(this, invoke);
        } catch (Exception e10) {
            f93055h.log(Level.WARNING, e10.getMessage(), e10);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static Field j(Class cls, String str) throws NoSuchFieldException {
        Field field = null;
        for (Class cls2 = cls; cls2 != null && field == null; cls2 = cls2.getSuperclass()) {
            try {
                field = cls2.getDeclaredField(str);
            } catch (NoSuchFieldException | SecurityException unused) {
            }
            if (field != null) {
                return field;
            }
        }
        throw new NoSuchFieldException("Field \"" + str + "\" does not exist in class \"" + cls.getName() + "\".");
    }

    /* access modifiers changed from: private */
    public static Method l(Class cls, String str, Class[] clsArr) throws NoSuchMethodException {
        Method method = null;
        for (Class cls2 = cls; cls2 != null && method == null; cls2 = cls2.getSuperclass()) {
            try {
                method = cls2.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException | SecurityException unused) {
            }
            if (method != null) {
                return method;
            }
        }
        throw new NoSuchMethodException("Method \"" + str + "\" does not exist in class \"" + cls.getName() + "\".");
    }

    /* access modifiers changed from: private */
    public static int limitExpire(long j10, long j11) {
        if (j11 >= 0 && j11 < j10) {
            j10 = j11;
        }
        long currentTimeMillis = (System.currentTimeMillis() / 1000) + j10;
        if (currentTimeMillis < 0 || currentTimeMillis > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) currentTimeMillis;
    }

    /* access modifiers changed from: package-private */
    public synchronized void A(RRset rRset) {
        z(rRset.getName(), rRset.getType());
    }

    public synchronized void B(a aVar) {
        if (aVar != null) {
            this.f93057a = aVar;
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void C(Record record, int i10) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        long ttl = record.getTTL();
        b h10 = h(record.getName(), record.getType(), 0);
        if (h10 != null) {
            if (h10.a(i10) <= 0) {
                if (h10.d() instanceof RRset) {
                    ((RRset) h10.d()).addRR(record);
                    if (h10.g() == ttl) {
                        h10.i();
                    }
                }
            }
        }
        addRecord(record, i10, this);
    }

    public synchronized void addRRset(RRset rRset, int i10) {
        super.addRRset(rRset, i10);
    }

    public synchronized void addRecord(Record record, int i10, Object obj) {
        super.addRecord(record, i10, obj);
    }

    public synchronized void close() {
        if (!(this == f93056i || this.f93057a == null)) {
            new c(true).run();
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        try {
            close();
            super.finalize();
        } catch (Throwable th2) {
            f93055h.log(Level.WARNING, th2.getMessage(), th2);
        }
    }

    public a m() {
        return this.f93057a;
    }

    /* access modifiers changed from: protected */
    public void q() throws NoSuchFieldException, NoSuchMethodException {
        Class<Name> cls = Name.class;
        this.f93062f.h(new c(this), 1, 1, TimeUnit.SECONDS);
        Class<? super Object> superclass = getClass().getSuperclass();
        try {
            Field j10 = j(superclass, "data");
            this.f93059c = j10;
            AccessibleObject.setAccessible(new AccessibleObject[]{j10}, true);
            this.f93058b = (LinkedHashMap) this.f93059c.get(this);
        } catch (NoSuchFieldException e10) {
            f93055h.log(Level.WARNING, e10.getMessage(), e10);
            throw e10;
        } catch (Exception e11) {
            f93055h.log(Level.WARNING, e11.getMessage(), e11);
        }
        try {
            Class cls2 = Integer.TYPE;
            this.f93060d = l(superclass, "findElement", new Class[]{cls, cls2, cls2});
            Method l10 = l(superclass, "removeElement", new Class[]{cls, cls2});
            this.f93061e = l10;
            AccessibleObject.setAccessible(new AccessibleObject[]{this.f93060d, l10}, true);
        } catch (NoSuchMethodException e12) {
            f93055h.log(Level.WARNING, e12.getMessage(), e12);
            throw e12;
        } catch (Exception e13) {
            f93055h.log(Level.WARNING, e13.getMessage(), e13);
        }
    }

    public Message r(Message message) {
        return x(message, 1);
    }

    public Message x(Message message, int i10) {
        Message message2 = message;
        int i11 = i10;
        int i12 = 255;
        int i13 = 1;
        if (message.getHeader().getOpcode() == 5) {
            Message message3 = new Message(message.getHeader().getID());
            Header header = message3.getHeader();
            header.setRcode(3);
            Stack stack = new Stack();
            for (Record name : MulticastDNSUtils.extractRecords(message2, 2)) {
                stack.push(name.getName());
            }
            while (!stack.isEmpty()) {
                SetResponse lookupRecords = lookupRecords((Name) stack.pop(), 255, i11);
                if (lookupRecords.isSuccessful()) {
                    header.setRcode(0);
                    header.setOpcode(0);
                    header.setFlag(0);
                    for (Record record : MulticastDNSUtils.extractRecords(lookupRecords.answers())) {
                        if (!message3.findRecord(record)) {
                            message3.addRecord(record, 1);
                        }
                        Name targetFromRecord = MulticastDNSUtils.getTargetFromRecord(record);
                        if (targetFromRecord != null) {
                            stack.push(targetFromRecord);
                        }
                    }
                }
            }
            return message3;
        }
        Message message4 = new Message(message.getHeader().getID());
        Header header2 = message4.getHeader();
        header2.setRcode(3);
        Record[] extractRecords = MulticastDNSUtils.extractRecords(message2, 0);
        if (extractRecords != null && extractRecords.length > 0) {
            int length = extractRecords.length;
            int i14 = 0;
            while (i14 < length) {
                Record record2 = extractRecords[i14];
                message4.addRecord(record2, 0);
                MulticastDNSUtils.setDClassForRecord(record2, record2.getDClass() & 32767);
                SetResponse lookupRecords2 = lookupRecords(record2.getName(), i12, i11);
                if (lookupRecords2.isSuccessful()) {
                    header2.setRcode(0);
                    header2.setOpcode(0);
                    header2.setFlag(0);
                    Record[] extractRecords2 = MulticastDNSUtils.extractRecords(lookupRecords2.answers());
                    if (extractRecords2 != null && extractRecords2.length > 0) {
                        int length2 = extractRecords2.length;
                        int i15 = 0;
                        while (i15 < length2) {
                            Record record3 = extractRecords2[i15];
                            if (!message4.findRecord(record3)) {
                                message4.addRecord(record3, i13);
                            }
                            for (Record record4 : y(record3, i11)) {
                                if (!message4.findRecord(record4)) {
                                    message4.addRecord(record4, 3);
                                }
                            }
                            i15++;
                            i13 = 1;
                        }
                    }
                }
                i14++;
                i12 = 255;
                i13 = 1;
            }
        }
        return message4;
    }

    public Record[] y(Record record, int i10) {
        if (record == null) {
            return MulticastDNSUtils.EMPTY_RECORDS;
        }
        LinkedList linkedList = new LinkedList();
        Name targetFromRecord = MulticastDNSUtils.getTargetFromRecord(record);
        if (targetFromRecord != null) {
            SetResponse lookupRecords = lookupRecords(targetFromRecord, 255, i10);
            if (lookupRecords.isSuccessful()) {
                for (Record record2 : MulticastDNSUtils.extractRecords(lookupRecords.answers())) {
                    linkedList.add(record2);
                    for (Record add : y(record2, i10)) {
                        linkedList.add(add);
                    }
                }
            }
        }
        return (Record[]) linkedList.toArray(new Record[linkedList.size()]);
    }

    public void z(Name name, int i10) {
        try {
            this.f93061e.invoke(this, new Object[]{name, new Integer(i10)});
        } catch (Exception e10) {
            f93055h.log(Level.WARNING, e10.getMessage(), e10);
        }
    }
}
