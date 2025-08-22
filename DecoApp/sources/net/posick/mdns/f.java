package net.posick.mdns;

import com.alibaba.android.arouter.utils.b;
import java.io.Closeable;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.posick.mdns.utils.c;
import org.xbill.DNS.AAAARecord;
import org.xbill.DNS.ARecord;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.NameTooLongException;
import org.xbill.DNS.Options;
import org.xbill.DNS.PTRRecord;
import org.xbill.DNS.Record;
import org.xbill.DNS.ResolverConfig;
import org.xbill.DNS.SRVRecord;
import org.xbill.DNS.TXTRecord;
import org.xbill.DNS.TextParseException;

public abstract class f implements Closeable, b {

    /* renamed from: h  reason: collision with root package name */
    protected static final Logger f93074h = c.c(f.class.getName(), Options.check("mdns_verbose") || Options.check("verbose"));

    /* renamed from: i  reason: collision with root package name */
    protected static final Comparator f93075i = new a();

    /* renamed from: j  reason: collision with root package name */
    protected static j f93076j;

    /* renamed from: k  reason: collision with root package name */
    protected static Name[] f93077k;

    /* renamed from: a  reason: collision with root package name */
    protected Name[] f93078a;

    /* renamed from: b  reason: collision with root package name */
    protected j f93079b;

    /* renamed from: c  reason: collision with root package name */
    protected Name[] f93080c;

    /* renamed from: d  reason: collision with root package name */
    protected int f93081d;

    /* renamed from: e  reason: collision with root package name */
    protected Object f93082e;

    /* renamed from: f  reason: collision with root package name */
    protected int f93083f;

    /* renamed from: g  reason: collision with root package name */
    protected Message[] f93084g;

    static class a implements Comparator {
        a() {
        }

        public int compare(Object obj, Object obj2) {
            if (!(obj instanceof Record) || !(obj2 instanceof Record)) {
                return -1;
            }
            int type = ((Record) obj).getType();
            int type2 = ((Record) obj2).getType();
            if (type != 1) {
                if (type != 12) {
                    if (type == 16) {
                        if (type2 != 12) {
                            if (type2 == 16) {
                                return 0;
                            }
                            if (type2 != 33) {
                                return -1;
                            }
                        }
                        return 1;
                    } else if (type != 28) {
                        if (type == 33) {
                            return type2 == 33 ? 0 : -1;
                        }
                        if (type != 47) {
                            return -1;
                        }
                        if (type2 == 1 || type2 == 12 || type2 == 16 || type2 == 28 || type2 == 33) {
                            return 1;
                        }
                        return type2 != 47 ? -1 : 0;
                    }
                } else if (type2 != 12) {
                    return type2 != 33 ? -1 : 1;
                } else {
                    return 0;
                }
            }
            if (type2 != 1) {
                if (!(type2 == 12 || type2 == 16)) {
                    if (type2 != 28) {
                        if (type2 != 33) {
                            return -1;
                        }
                    }
                }
                return 1;
            }
            return 0;
        }
    }

    protected f() {
        this.f93081d = 255;
        this.f93083f = 255;
        this.f93079b = m();
        this.f93080c = q();
    }

    public f(String str, int i10) throws IOException {
        this(new String[]{str}, i10, 255);
    }

    public f(String str, int i10, int i11) throws IOException {
        this(new String[]{str}, i10, i11);
    }

    protected f(Message message) {
        this();
        this.f93084g = new Message[]{(Message) message.clone()};
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        int i11 = -1;
        for (Record record : MulticastDNSUtils.extractRecords(message, 0)) {
            if (!arrayList.contains(record)) {
                arrayList.add(record.getName());
            }
            i10 = i10 < 0 ? record.getType() : 255;
            i11 = i11 < 0 ? record.getDClass() : 255;
        }
        if (arrayList.size() > 0) {
            this.f93081d = i10;
            this.f93083f = i11;
            this.f93078a = (Name[]) arrayList.toArray(new Record[arrayList.size()]);
        }
    }

    public f(String... strArr) throws IOException {
        this(strArr, 255, 255);
    }

    public f(String[] strArr, int i10) throws IOException {
        this(strArr, i10, 255);
    }

    public f(String[] strArr, int i10, int i11) throws IOException {
        this();
        if (strArr == null || strArr.length <= 0) {
            throw new UnknownHostException("Invalid Name(s) specified!");
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (strArr[i12].endsWith(b.f17338h)) {
                try {
                    arrayList.add(new Name(strArr[i12]));
                } catch (TextParseException e10) {
                    Logger logger = f93074h;
                    Level level = Level.FINE;
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Error parsing \"" + strArr[i12] + "\" - " + e10.getMessage(), e10);
                    }
                }
            } else {
                for (int i13 = 0; i13 < this.f93080c.length; i13++) {
                    try {
                        arrayList.add(new Name(strArr[i12] + b.f17338h + this.f93080c[i13]));
                    } catch (TextParseException e11) {
                        Logger logger2 = f93074h;
                        Level level2 = Level.FINE;
                        if (logger2.isLoggable(level2)) {
                            logger2.log(level2, "Error parsing \"" + strArr[i12] + b.f17338h + this.f93080c[i13] + "\" - " + e11.getMessage(), e11);
                        }
                    }
                }
            }
        }
        this.f93078a = (Name[]) arrayList.toArray(new Name[arrayList.size()]);
        this.f93081d = i10;
        this.f93083f = i11;
        h();
    }

    public f(Name... nameArr) {
        this(nameArr, 255, 255);
    }

    public f(Name[] nameArr, int i10) {
        this(nameArr, i10, 255);
    }

    public f(Name[] nameArr, int i10, int i11) {
        this();
        this.f93078a = nameArr;
        this.f93081d = i10;
        this.f93083f = i11;
        h();
    }

    public static synchronized void A(String[] strArr) throws TextParseException {
        synchronized (f.class) {
            if (strArr == null) {
                f93077k = null;
                return;
            }
            Name[] nameArr = new Name[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                nameArr[i10] = Name.fromString(strArr[i10], Name.root);
            }
            f93077k = nameArr;
        }
    }

    public static synchronized void B(Name[] nameArr) {
        synchronized (f.class) {
            f93077k = nameArr;
        }
    }

    protected static ServiceInstance[] j(Message... messageArr) {
        Record[] recordArr = null;
        for (Message extractRecords : messageArr) {
            Record[] extractRecords2 = MulticastDNSUtils.extractRecords(extractRecords, 2, 1, 3);
            if (recordArr == null) {
                recordArr = extractRecords2;
            } else {
                int length = recordArr.length + extractRecords2.length;
                Record[] recordArr2 = new Record[length];
                System.arraycopy(recordArr, 0, recordArr2, 0, length);
                System.arraycopy(extractRecords2, 0, recordArr2, length, extractRecords2.length);
                recordArr = recordArr2;
            }
        }
        return l(recordArr);
    }

    protected static ServiceInstance[] l(Record[] recordArr) {
        HashMap hashMap = new HashMap();
        Arrays.sort(recordArr, f93075i);
        for (SRVRecord sRVRecord : recordArr) {
            int type = sRVRecord.getType();
            if (type == 1) {
                ARecord aRecord = (ARecord) sRVRecord;
                for (ServiceInstance serviceInstance : hashMap.values()) {
                    if (aRecord.getName().equals(serviceInstance.getHost())) {
                        if (aRecord.getTTL() > 0) {
                            serviceInstance.addAddress(aRecord.getAddress());
                        } else {
                            serviceInstance.removeAddress(aRecord.getAddress());
                        }
                    }
                }
            } else if (type == 12) {
                PTRRecord pTRRecord = (PTRRecord) sRVRecord;
                ServiceInstance serviceInstance2 = (ServiceInstance) hashMap.get(pTRRecord.getTarget());
                if (serviceInstance2 != null) {
                    int i10 = (pTRRecord.getTTL() > 0 ? 1 : (pTRRecord.getTTL() == 0 ? 0 : -1));
                    Name name = pTRRecord.getName();
                    if (i10 > 0) {
                        serviceInstance2.addPointer(name);
                    } else {
                        serviceInstance2.removePointer(name);
                    }
                }
            } else if (type == 16) {
                TXTRecord tXTRecord = (TXTRecord) sRVRecord;
                ServiceInstance serviceInstance3 = (ServiceInstance) hashMap.get(tXTRecord.getName());
                if (serviceInstance3 != null) {
                    if (tXTRecord.getTTL() > 0) {
                        serviceInstance3.addTextRecords(tXTRecord);
                    } else {
                        serviceInstance3.removeTextRecords(tXTRecord);
                    }
                }
            } else if (type == 28) {
                AAAARecord aAAARecord = (AAAARecord) sRVRecord;
                for (ServiceInstance serviceInstance4 : hashMap.values()) {
                    if (aAAARecord.getName().equals(serviceInstance4.getHost())) {
                        if (aAAARecord.getTTL() > 0) {
                            serviceInstance4.addAddress(aAAARecord.getAddress());
                        } else {
                            serviceInstance4.removeAddress(aAAARecord.getAddress());
                        }
                    }
                }
            } else if (type == 33) {
                try {
                    ServiceInstance serviceInstance5 = new ServiceInstance(sRVRecord);
                    hashMap.put(serviceInstance5.getName(), serviceInstance5);
                } catch (TextParseException e10) {
                    f93074h.log(Level.WARNING, "Error processing SRV record \"" + sRVRecord.getName() + "\" - " + e10.getMessage(), e10);
                }
            }
        }
        return (ServiceInstance[]) hashMap.values().toArray(new ServiceInstance[hashMap.size()]);
    }

    public static synchronized j m() {
        j jVar;
        synchronized (f.class) {
            if (f93076j == null) {
                try {
                    f93076j = new h(true, true);
                } catch (IOException e10) {
                    f93074h.log(Level.WARNING, e10.getMessage(), e10);
                }
            }
            jVar = f93076j;
        }
        return jVar;
    }

    public static synchronized Name[] q() {
        Name[] nameArr;
        int i10;
        synchronized (f.class) {
            if (f93077k == null) {
                Name[] searchPath = ResolverConfig.getCurrentConfig().searchPath();
                f93077k = new Name[((searchPath != null ? searchPath.length : 0) + f93076j.G2().length)];
                if (searchPath != null) {
                    Name[] nameArr2 = new Name[(searchPath.length + f93076j.G2().length)];
                    f93077k = nameArr2;
                    System.arraycopy(searchPath, 0, nameArr2, 0, searchPath.length);
                    i10 = searchPath.length;
                } else {
                    f93077k = new Name[f93076j.G2().length];
                    i10 = 0;
                }
                System.arraycopy(f93076j.G2(), 0, f93077k, i10, f93076j.G2().length);
            }
            nameArr = f93077k;
        }
        return nameArr;
    }

    public static synchronized void z(j jVar) {
        synchronized (f.class) {
            f93076j = jVar;
        }
    }

    public void C(String[] strArr) throws TextParseException {
        if (strArr == null) {
            this.f93078a = null;
            return;
        }
        Name[] nameArr = new Name[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            nameArr[i10] = Name.fromString(strArr[i10], Name.root);
        }
        D(nameArr);
    }

    public void D(Name[] nameArr) {
        this.f93078a = nameArr;
        h();
    }

    public synchronized void F(j jVar) {
        this.f93079b = jVar;
    }

    public void I(String[] strArr) throws TextParseException {
        if (strArr == null) {
            this.f93080c = null;
            return;
        }
        Name[] nameArr = new Name[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            nameArr[i10] = Name.fromString(strArr[i10], Name.root);
        }
        M(nameArr);
    }

    public void M(Name[] nameArr) {
        this.f93080c = nameArr;
        h();
    }

    public void a(String[] strArr) throws TextParseException {
        if (strArr != null && strArr.length > 0) {
            Name[] nameArr = new Name[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                nameArr[i10] = Name.fromString(strArr[i10], Name.root);
            }
            c(nameArr);
        }
    }

    public void c(Name[] nameArr) {
        if (nameArr != null && nameArr.length > 0) {
            Name[] nameArr2 = this.f93078a;
            Name[] nameArr3 = new Name[(nameArr2.length + nameArr.length)];
            System.arraycopy(nameArr2, 0, nameArr3, 0, nameArr2.length);
            System.arraycopy(nameArr2, nameArr2.length, nameArr3, nameArr2.length, nameArr.length);
            this.f93078a = nameArr3;
            h();
        }
    }

    public void e(String[] strArr) throws TextParseException {
        if (strArr != null && strArr.length > 0) {
            Name[] nameArr = new Name[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                nameArr[i10] = Name.fromString(strArr[i10], Name.root);
            }
            g(nameArr);
        }
    }

    public void g(Name[] nameArr) {
        if (nameArr != null && nameArr.length > 0) {
            Name[] nameArr2 = this.f93080c;
            Name[] nameArr3 = new Name[(nameArr2.length + nameArr.length)];
            System.arraycopy(nameArr2, 0, nameArr3, 0, nameArr2.length);
            System.arraycopy(nameArr2, nameArr2.length, nameArr3, nameArr2.length, this.f93078a.length);
            this.f93080c = nameArr3;
            h();
        }
    }

    /* access modifiers changed from: protected */
    public void h() {
        if (this.f93078a != null && this.f93080c != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Message message = null;
            int i10 = 0;
            while (true) {
                Name[] nameArr = this.f93078a;
                if (i10 >= nameArr.length) {
                    break;
                }
                Name name = nameArr[i10];
                if (!name.isAbsolute()) {
                    int i11 = 0;
                    while (true) {
                        Name[] nameArr2 = this.f93080c;
                        if (i11 >= nameArr2.length) {
                            break;
                        }
                        try {
                            Name concatenate = Name.concatenate(name, nameArr2[i11]);
                            if (!i.x0(this.f93080c[i11])) {
                                arrayList2.add(Message.newQuery(Record.newRecord(concatenate, this.f93081d, this.f93083f)));
                            } else if (message == null) {
                                message = Message.newQuery(Record.newRecord(concatenate, this.f93081d, this.f93083f));
                            } else {
                                message.addRecord(Record.newRecord(concatenate, this.f93081d, this.f93083f), 0);
                            }
                            arrayList.add(concatenate);
                        } catch (NameTooLongException e10) {
                            Logger logger = f93074h;
                            Level level = Level.FINE;
                            if (logger.isLoggable(level)) {
                                logger.log(level, e10.getMessage(), e10);
                            }
                        }
                        i11++;
                    }
                } else {
                    if (!i.x0(name)) {
                        arrayList2.add(Message.newQuery(Record.newRecord(name, this.f93081d, this.f93083f)));
                    } else if (message == null) {
                        message = Message.newQuery(Record.newRecord(name, this.f93081d, this.f93083f));
                    } else {
                        message.addRecord(Record.newRecord(name, this.f93081d, this.f93083f), 0);
                    }
                    arrayList.add(name);
                }
                i10++;
            }
            if (message != null) {
                arrayList2.add(message);
            }
            this.f93078a = (Name[]) arrayList.toArray(new Name[arrayList.size()]);
            this.f93084g = (Message[]) arrayList2.toArray(new Message[arrayList2.size()]);
        }
    }

    public Name[] r() {
        return this.f93078a;
    }

    public synchronized j x() {
        return this.f93079b;
    }

    public Name[] y() {
        return this.f93080c;
    }
}
