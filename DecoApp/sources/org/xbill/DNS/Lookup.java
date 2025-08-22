package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Lookup {
    public static final int HOST_NOT_FOUND = 3;
    public static final int SUCCESSFUL = 0;
    public static final int TRY_AGAIN = 2;
    public static final int TYPE_NOT_FOUND = 4;
    public static final int UNRECOVERABLE = 1;
    static /* synthetic */ Class class$org$xbill$DNS$Lookup;
    private static Map defaultCaches;
    private static int defaultNdots;
    private static Resolver defaultResolver;
    private static Name[] defaultSearchPath;
    private static final Name[] noAliases = new Name[0];
    private List aliases;
    private Record[] answers;
    private boolean badresponse;
    private String badresponse_error;
    private Cache cache;
    private int credibility;
    private int dclass;
    private boolean done;
    private boolean doneCurrent;
    private String error;
    private boolean foundAlias;
    private int iterations;
    private Name name;
    private boolean nametoolong;
    private boolean networkerror;
    private boolean nxdomain;
    private boolean referral;
    private Resolver resolver;
    private int result;
    private Name[] searchPath;
    private boolean temporary_cache;
    private boolean timedout;
    private int type;
    private boolean verbose;

    static {
        refreshDefault();
    }

    public Lookup(String str) throws TextParseException {
        this(Name.fromString(str), 1, 1);
    }

    public Lookup(String str, int i10) throws TextParseException {
        this(Name.fromString(str), i10, 1);
    }

    public Lookup(String str, int i10, int i11) throws TextParseException {
        this(Name.fromString(str), i10, i11);
    }

    public Lookup(Name name2) {
        this(name2, 1, 1);
    }

    public Lookup(Name name2, int i10) {
        this(name2, i10, 1);
    }

    public Lookup(Name name2, int i10, int i11) {
        Type.check(i10);
        DClass.check(i11);
        if (Type.isRR(i10) || i10 == 255) {
            this.name = name2;
            this.type = i10;
            this.dclass = i11;
            Class cls = class$org$xbill$DNS$Lookup;
            if (cls == null) {
                cls = class$("org.xbill.DNS.Lookup");
                class$org$xbill$DNS$Lookup = cls;
            }
            synchronized (cls) {
                this.resolver = getDefaultResolver();
                this.searchPath = getDefaultSearchPath();
                this.cache = getDefaultCache(i11);
            }
            this.credibility = 3;
            this.verbose = Options.check("verbose");
            this.result = -1;
            return;
        }
        throw new IllegalArgumentException("Cannot query for meta-types other than ANY");
    }

    private void checkDone() {
        if (!this.done || this.result == -1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Lookup of ");
            stringBuffer.append(this.name);
            stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            StringBuffer stringBuffer2 = new StringBuffer(stringBuffer.toString());
            if (this.dclass != 1) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(DClass.string(this.dclass));
                stringBuffer3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                stringBuffer2.append(stringBuffer3.toString());
            }
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(Type.string(this.type));
            stringBuffer4.append(" isn't done");
            stringBuffer2.append(stringBuffer4.toString());
            throw new IllegalStateException(stringBuffer2.toString());
        }
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            throw new NoClassDefFoundError().initCause(e10);
        }
    }

    private void follow(Name name2, Name name3) {
        this.foundAlias = true;
        this.badresponse = false;
        this.networkerror = false;
        this.timedout = false;
        this.nxdomain = false;
        this.referral = false;
        int i10 = this.iterations + 1;
        this.iterations = i10;
        if (i10 >= 6 || name2.equals(name3)) {
            this.result = 1;
            this.error = "CNAME loop";
            this.done = true;
            return;
        }
        if (this.aliases == null) {
            this.aliases = new ArrayList();
        }
        this.aliases.add(name3);
        lookup(name2);
    }

    public static synchronized Cache getDefaultCache(int i10) {
        Cache cache2;
        synchronized (Lookup.class) {
            DClass.check(i10);
            cache2 = (Cache) defaultCaches.get(Mnemonic.toInteger(i10));
            if (cache2 == null) {
                cache2 = new Cache(i10);
                defaultCaches.put(Mnemonic.toInteger(i10), cache2);
            }
        }
        return cache2;
    }

    public static synchronized Resolver getDefaultResolver() {
        Resolver resolver2;
        synchronized (Lookup.class) {
            resolver2 = defaultResolver;
        }
        return resolver2;
    }

    public static synchronized Name[] getDefaultSearchPath() {
        Name[] nameArr;
        synchronized (Lookup.class) {
            nameArr = defaultSearchPath;
        }
        return nameArr;
    }

    private void lookup(Name name2) {
        String str;
        SetResponse lookupRecords = this.cache.lookupRecords(name2, this.type, this.credibility);
        if (this.verbose) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("lookup ");
            stringBuffer.append(name2);
            stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            stringBuffer.append(Type.string(this.type));
            printStream.println(stringBuffer.toString());
            System.err.println(lookupRecords);
        }
        processResponse(name2, lookupRecords);
        if (!this.done && !this.doneCurrent) {
            Message newQuery = Message.newQuery(Record.newRecord(name2, this.type, this.dclass));
            try {
                Message send = this.resolver.send(newQuery);
                int rcode = send.getHeader().getRcode();
                if (rcode != 0 && rcode != 3) {
                    this.badresponse = true;
                    str = Rcode.string(rcode);
                } else if (!newQuery.getQuestion().equals(send.getQuestion())) {
                    this.badresponse = true;
                    str = "response does not match query";
                } else {
                    SetResponse addMessage = this.cache.addMessage(send);
                    if (addMessage == null) {
                        addMessage = this.cache.lookupRecords(name2, this.type, this.credibility);
                    }
                    if (this.verbose) {
                        PrintStream printStream2 = System.err;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("queried ");
                        stringBuffer2.append(name2);
                        stringBuffer2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        stringBuffer2.append(Type.string(this.type));
                        printStream2.println(stringBuffer2.toString());
                        System.err.println(addMessage);
                    }
                    processResponse(name2, addMessage);
                    return;
                }
                this.badresponse_error = str;
            } catch (IOException e10) {
                if (e10 instanceof InterruptedIOException) {
                    this.timedout = true;
                } else {
                    this.networkerror = true;
                }
            }
        }
    }

    private void processResponse(Name name2, SetResponse setResponse) {
        if (setResponse.isSuccessful()) {
            RRset[] answers2 = setResponse.answers();
            ArrayList arrayList = new ArrayList();
            for (RRset rrs : answers2) {
                Iterator rrs2 = rrs.rrs();
                while (rrs2.hasNext()) {
                    arrayList.add(rrs2.next());
                }
            }
            this.result = 0;
            this.answers = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
        } else if (setResponse.isNXDOMAIN()) {
            this.nxdomain = true;
            this.doneCurrent = true;
            if (this.iterations > 0) {
                this.result = 3;
            } else {
                return;
            }
        } else if (setResponse.isNXRRSET()) {
            this.result = 4;
            this.answers = null;
        } else if (setResponse.isCNAME()) {
            follow(setResponse.getCNAME().getTarget(), name2);
            return;
        } else if (setResponse.isDNAME()) {
            try {
                follow(name2.fromDNAME(setResponse.getDNAME()), name2);
                return;
            } catch (NameTooLongException unused) {
                this.result = 1;
                this.error = "Invalid DNAME target";
            }
        } else if (setResponse.isDelegation()) {
            this.referral = true;
            return;
        } else {
            return;
        }
        this.done = true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:9|10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0030, code lost:
        throw new java.lang.RuntimeException("Failed to initialize resolver");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0029 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void refreshDefault() {
        /*
            java.lang.Class<org.xbill.DNS.Lookup> r0 = org.xbill.DNS.Lookup.class
            monitor-enter(r0)
            org.xbill.DNS.ExtendedResolver r1 = new org.xbill.DNS.ExtendedResolver     // Catch:{ UnknownHostException -> 0x0029 }
            r1.<init>()     // Catch:{ UnknownHostException -> 0x0029 }
            defaultResolver = r1     // Catch:{ UnknownHostException -> 0x0029 }
            org.xbill.DNS.ResolverConfig r1 = org.xbill.DNS.ResolverConfig.getCurrentConfig()     // Catch:{ all -> 0x0027 }
            org.xbill.DNS.Name[] r1 = r1.searchPath()     // Catch:{ all -> 0x0027 }
            defaultSearchPath = r1     // Catch:{ all -> 0x0027 }
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x0027 }
            r1.<init>()     // Catch:{ all -> 0x0027 }
            defaultCaches = r1     // Catch:{ all -> 0x0027 }
            org.xbill.DNS.ResolverConfig r1 = org.xbill.DNS.ResolverConfig.getCurrentConfig()     // Catch:{ all -> 0x0027 }
            int r1 = r1.ndots()     // Catch:{ all -> 0x0027 }
            defaultNdots = r1     // Catch:{ all -> 0x0027 }
            monitor-exit(r0)
            return
        L_0x0027:
            r1 = move-exception
            goto L_0x0031
        L_0x0029:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = "Failed to initialize resolver"
            r1.<init>(r2)     // Catch:{ all -> 0x0027 }
            throw r1     // Catch:{ all -> 0x0027 }
        L_0x0031:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Lookup.refreshDefault():void");
    }

    private final void reset() {
        this.iterations = 0;
        this.foundAlias = false;
        this.done = false;
        this.doneCurrent = false;
        this.aliases = null;
        this.answers = null;
        this.result = -1;
        this.error = null;
        this.nxdomain = false;
        this.badresponse = false;
        this.badresponse_error = null;
        this.networkerror = false;
        this.timedout = false;
        this.nametoolong = false;
        this.referral = false;
        if (this.temporary_cache) {
            this.cache.clearCache();
        }
    }

    private void resolve(Name name2, Name name3) {
        this.doneCurrent = false;
        if (name3 != null) {
            try {
                name2 = Name.concatenate(name2, name3);
            } catch (NameTooLongException unused) {
                this.nametoolong = true;
                return;
            }
        }
        lookup(name2);
    }

    public static synchronized void setDefaultCache(Cache cache2, int i10) {
        synchronized (Lookup.class) {
            DClass.check(i10);
            defaultCaches.put(Mnemonic.toInteger(i10), cache2);
        }
    }

    public static synchronized void setDefaultResolver(Resolver resolver2) {
        synchronized (Lookup.class) {
            defaultResolver = resolver2;
        }
    }

    public static synchronized void setDefaultSearchPath(String[] strArr) throws TextParseException {
        synchronized (Lookup.class) {
            if (strArr == null) {
                defaultSearchPath = null;
                return;
            }
            Name[] nameArr = new Name[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                nameArr[i10] = Name.fromString(strArr[i10], Name.root);
            }
            defaultSearchPath = nameArr;
        }
    }

    public static synchronized void setDefaultSearchPath(Name[] nameArr) {
        synchronized (Lookup.class) {
            defaultSearchPath = nameArr;
        }
    }

    public static synchronized void setPacketLogger(PacketLogger packetLogger) {
        synchronized (Lookup.class) {
            Client.setPacketLogger(packetLogger);
        }
    }

    public Name[] getAliases() {
        checkDone();
        List list = this.aliases;
        return list == null ? noAliases : (Name[]) list.toArray(new Name[list.size()]);
    }

    public Record[] getAnswers() {
        checkDone();
        return this.answers;
    }

    public String getErrorString() {
        checkDone();
        String str = this.error;
        if (str != null) {
            return str;
        }
        int i10 = this.result;
        if (i10 == 0) {
            return "successful";
        }
        if (i10 == 1) {
            return "unrecoverable error";
        }
        if (i10 == 2) {
            return "try again";
        }
        if (i10 == 3) {
            return "host not found";
        }
        if (i10 == 4) {
            return "type not found";
        }
        throw new IllegalStateException("unknown result");
    }

    public int getResult() {
        checkDone();
        return this.result;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.xbill.DNS.Record[] run() {
        /*
            r3 = this;
            boolean r0 = r3.done
            if (r0 == 0) goto L_0x0007
            r3.reset()
        L_0x0007:
            org.xbill.DNS.Name r0 = r3.name
            boolean r0 = r0.isAbsolute()
            if (r0 == 0) goto L_0x0016
            org.xbill.DNS.Name r0 = r3.name
            r1 = 0
        L_0x0012:
            r3.resolve(r0, r1)
            goto L_0x0053
        L_0x0016:
            org.xbill.DNS.Name[] r0 = r3.searchPath
            if (r0 != 0) goto L_0x001f
            org.xbill.DNS.Name r0 = r3.name
            org.xbill.DNS.Name r1 = org.xbill.DNS.Name.root
            goto L_0x0012
        L_0x001f:
            org.xbill.DNS.Name r0 = r3.name
            int r0 = r0.labels()
            int r1 = defaultNdots
            if (r0 <= r1) goto L_0x0030
            org.xbill.DNS.Name r0 = r3.name
            org.xbill.DNS.Name r1 = org.xbill.DNS.Name.root
            r3.resolve(r0, r1)
        L_0x0030:
            boolean r0 = r3.done
            if (r0 == 0) goto L_0x0037
            org.xbill.DNS.Record[] r0 = r3.answers
            return r0
        L_0x0037:
            r0 = 0
        L_0x0038:
            org.xbill.DNS.Name[] r1 = r3.searchPath
            int r2 = r1.length
            if (r0 >= r2) goto L_0x0053
            org.xbill.DNS.Name r2 = r3.name
            r1 = r1[r0]
            r3.resolve(r2, r1)
            boolean r1 = r3.done
            if (r1 == 0) goto L_0x004b
            org.xbill.DNS.Record[] r0 = r3.answers
            return r0
        L_0x004b:
            boolean r1 = r3.foundAlias
            if (r1 == 0) goto L_0x0050
            goto L_0x0053
        L_0x0050:
            int r0 = r0 + 1
            goto L_0x0038
        L_0x0053:
            boolean r0 = r3.done
            if (r0 != 0) goto L_0x0092
            boolean r0 = r3.badresponse
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L_0x0066
            r3.result = r1
            java.lang.String r0 = r3.badresponse_error
        L_0x0061:
            r3.error = r0
        L_0x0063:
            r3.done = r2
            goto L_0x0092
        L_0x0066:
            boolean r0 = r3.timedout
            if (r0 == 0) goto L_0x006f
            r3.result = r1
            java.lang.String r0 = "timed out"
            goto L_0x0061
        L_0x006f:
            boolean r0 = r3.networkerror
            if (r0 == 0) goto L_0x0078
            r3.result = r1
            java.lang.String r0 = "network error"
            goto L_0x0061
        L_0x0078:
            boolean r0 = r3.nxdomain
            if (r0 == 0) goto L_0x0080
            r0 = 3
            r3.result = r0
            goto L_0x0063
        L_0x0080:
            boolean r0 = r3.referral
            if (r0 == 0) goto L_0x0089
            r3.result = r2
            java.lang.String r0 = "referral"
            goto L_0x0061
        L_0x0089:
            boolean r0 = r3.nametoolong
            if (r0 == 0) goto L_0x0092
            r3.result = r2
            java.lang.String r0 = "name too long"
            goto L_0x0061
        L_0x0092:
            org.xbill.DNS.Record[] r0 = r3.answers
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Lookup.run():org.xbill.DNS.Record[]");
    }

    public void setCache(Cache cache2) {
        boolean z10;
        if (cache2 == null) {
            this.cache = new Cache(this.dclass);
            z10 = true;
        } else {
            this.cache = cache2;
            z10 = false;
        }
        this.temporary_cache = z10;
    }

    public void setCredibility(int i10) {
        this.credibility = i10;
    }

    public void setNdots(int i10) {
        if (i10 >= 0) {
            defaultNdots = i10;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Illegal ndots value: ");
        stringBuffer.append(i10);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public void setResolver(Resolver resolver2) {
        this.resolver = resolver2;
    }

    public void setSearchPath(String[] strArr) throws TextParseException {
        if (strArr == null) {
            this.searchPath = null;
            return;
        }
        Name[] nameArr = new Name[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            nameArr[i10] = Name.fromString(strArr[i10], Name.root);
        }
        this.searchPath = nameArr;
    }

    public void setSearchPath(Name[] nameArr) {
        this.searchPath = nameArr;
    }
}
