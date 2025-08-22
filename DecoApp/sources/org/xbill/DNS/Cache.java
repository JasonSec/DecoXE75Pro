package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Cache {
    private static final int defaultMaxEntries = 50000;
    private CacheMap data;
    private int dclass;
    private int maxcache;
    private int maxncache;

    private static class CacheMap extends LinkedHashMap {
        private int maxsize;

        CacheMap(int i10) {
            super(16, 0.75f, true);
            this.maxsize = i10;
        }

        /* access modifiers changed from: package-private */
        public int getMaxSize() {
            return this.maxsize;
        }

        /* access modifiers changed from: protected */
        public boolean removeEldestEntry(Map.Entry entry) {
            return this.maxsize >= 0 && size() > this.maxsize;
        }

        /* access modifiers changed from: package-private */
        public void setMaxSize(int i10) {
            this.maxsize = i10;
        }
    }

    private static class CacheRRset extends RRset implements Element {
        private static final long serialVersionUID = 5971755205903597024L;
        int credibility;
        int expire;

        public CacheRRset(RRset rRset, int i10, long j10) {
            super(rRset);
            this.credibility = i10;
            this.expire = Cache.limitExpire(rRset.getTTL(), j10);
        }

        public CacheRRset(Record record, int i10, long j10) {
            this.credibility = i10;
            this.expire = Cache.limitExpire(record.getTTL(), j10);
            addRR(record);
        }

        public final int compareCredibility(int i10) {
            return this.credibility - i10;
        }

        public final boolean expired() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.expire;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(super.toString());
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.credibility);
            return stringBuffer.toString();
        }
    }

    private interface Element {
        int compareCredibility(int i10);

        boolean expired();

        int getType();
    }

    private static class NegativeElement implements Element {
        int credibility;
        int expire;
        Name name;
        int type;

        public NegativeElement(Name name2, int i10, SOARecord sOARecord, int i11, long j10) {
            this.name = name2;
            this.type = i10;
            long minimum = sOARecord != null ? sOARecord.getMinimum() : 0;
            this.credibility = i11;
            this.expire = Cache.limitExpire(minimum, j10);
        }

        public final int compareCredibility(int i10) {
            return this.credibility - i10;
        }

        public final boolean expired() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.expire;
        }

        public int getType() {
            return this.type;
        }

        public String toString() {
            StringBuffer stringBuffer;
            StringBuffer stringBuffer2 = new StringBuffer();
            if (this.type == 0) {
                stringBuffer = new StringBuffer();
                stringBuffer.append("NXDOMAIN ");
                stringBuffer.append(this.name);
            } else {
                stringBuffer = new StringBuffer();
                stringBuffer.append("NXRRSET ");
                stringBuffer.append(this.name);
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                stringBuffer.append(Type.string(this.type));
            }
            stringBuffer2.append(stringBuffer.toString());
            stringBuffer2.append(" cl = ");
            stringBuffer2.append(this.credibility);
            return stringBuffer2.toString();
        }
    }

    public Cache() {
        this(1);
    }

    public Cache(int i10) {
        this.maxncache = -1;
        this.maxcache = -1;
        this.dclass = i10;
        this.data = new CacheMap(50000);
    }

    public Cache(String str) throws IOException {
        this.maxncache = -1;
        this.maxcache = -1;
        this.data = new CacheMap(50000);
        Master master = new Master(str);
        while (true) {
            Record nextRecord = master.nextRecord();
            if (nextRecord != null) {
                addRecord(nextRecord, 0, master);
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0058, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void addElement(org.xbill.DNS.Name r4, org.xbill.DNS.Cache.Element r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            org.xbill.DNS.Cache$CacheMap r0 = r3.data     // Catch:{ all -> 0x0059 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0059 }
            if (r0 != 0) goto L_0x0010
            org.xbill.DNS.Cache$CacheMap r0 = r3.data     // Catch:{ all -> 0x0059 }
            r0.put(r4, r5)     // Catch:{ all -> 0x0059 }
            monitor-exit(r3)
            return
        L_0x0010:
            int r1 = r5.getType()     // Catch:{ all -> 0x0059 }
            boolean r2 = r0 instanceof java.util.List     // Catch:{ all -> 0x0059 }
            if (r2 == 0) goto L_0x0039
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x0059 }
            r4 = 0
        L_0x001b:
            int r2 = r0.size()     // Catch:{ all -> 0x0059 }
            if (r4 >= r2) goto L_0x0035
            java.lang.Object r2 = r0.get(r4)     // Catch:{ all -> 0x0059 }
            org.xbill.DNS.Cache$Element r2 = (org.xbill.DNS.Cache.Element) r2     // Catch:{ all -> 0x0059 }
            int r2 = r2.getType()     // Catch:{ all -> 0x0059 }
            if (r2 != r1) goto L_0x0032
            r0.set(r4, r5)     // Catch:{ all -> 0x0059 }
            monitor-exit(r3)
            return
        L_0x0032:
            int r4 = r4 + 1
            goto L_0x001b
        L_0x0035:
            r0.add(r5)     // Catch:{ all -> 0x0059 }
            goto L_0x0057
        L_0x0039:
            org.xbill.DNS.Cache$Element r0 = (org.xbill.DNS.Cache.Element) r0     // Catch:{ all -> 0x0059 }
            int r2 = r0.getType()     // Catch:{ all -> 0x0059 }
            if (r2 != r1) goto L_0x0047
            org.xbill.DNS.Cache$CacheMap r0 = r3.data     // Catch:{ all -> 0x0059 }
            r0.put(r4, r5)     // Catch:{ all -> 0x0059 }
            goto L_0x0057
        L_0x0047:
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch:{ all -> 0x0059 }
            r1.<init>()     // Catch:{ all -> 0x0059 }
            r1.add(r0)     // Catch:{ all -> 0x0059 }
            r1.add(r5)     // Catch:{ all -> 0x0059 }
            org.xbill.DNS.Cache$CacheMap r5 = r3.data     // Catch:{ all -> 0x0059 }
            r5.put(r4, r1)     // Catch:{ all -> 0x0059 }
        L_0x0057:
            monitor-exit(r3)
            return
        L_0x0059:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Cache.addElement(org.xbill.DNS.Name, org.xbill.DNS.Cache$Element):void");
    }

    private synchronized Element[] allElements(Object obj) {
        if (obj instanceof List) {
            List list = (List) obj;
            return (Element[]) list.toArray(new Element[list.size()]);
        }
        return new Element[]{(Element) obj};
    }

    private synchronized Object exactName(Name name) {
        return this.data.get(name);
    }

    private synchronized Element findElement(Name name, int i10, int i11) {
        Object exactName = exactName(name);
        if (exactName == null) {
            return null;
        }
        return oneElement(name, exactName, i10, i11);
    }

    private RRset[] findRecords(Name name, int i10, int i11) {
        SetResponse lookupRecords = lookupRecords(name, i10, i11);
        if (lookupRecords.isSuccessful()) {
            return lookupRecords.answers();
        }
        return null;
    }

    private final int getCred(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 4 : 3;
        }
        if (i10 == 2) {
            return z10 ? 4 : 3;
        }
        if (i10 == 3) {
            return 1;
        }
        throw new IllegalArgumentException("getCred: invalid section");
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

    private static void markAdditional(RRset rRset, Set set) {
        if (rRset.first().getAdditionalName() != null) {
            Iterator rrs = rRset.rrs();
            while (rrs.hasNext()) {
                Name additionalName = ((Record) rrs.next()).getAdditionalName();
                if (additionalName != null) {
                    set.add(additionalName);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r2.getType() == r7) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0042, code lost:
        if (r2.compareCredibility(r8) >= 0) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0044, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0045, code lost:
        return r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0030 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0032 A[SYNTHETIC, Splitter:B:19:0x0032] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized org.xbill.DNS.Cache.Element oneElement(org.xbill.DNS.Name r5, java.lang.Object r6, int r7, int r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 255(0xff, float:3.57E-43)
            if (r7 == r0) goto L_0x0048
            boolean r0 = r6 instanceof java.util.List     // Catch:{ all -> 0x0046 }
            r1 = 0
            if (r0 == 0) goto L_0x0023
            java.util.List r6 = (java.util.List) r6     // Catch:{ all -> 0x0046 }
            r0 = 0
        L_0x000d:
            int r2 = r6.size()     // Catch:{ all -> 0x0046 }
            if (r0 >= r2) goto L_0x002d
            java.lang.Object r2 = r6.get(r0)     // Catch:{ all -> 0x0046 }
            org.xbill.DNS.Cache$Element r2 = (org.xbill.DNS.Cache.Element) r2     // Catch:{ all -> 0x0046 }
            int r3 = r2.getType()     // Catch:{ all -> 0x0046 }
            if (r3 != r7) goto L_0x0020
            goto L_0x002e
        L_0x0020:
            int r0 = r0 + 1
            goto L_0x000d
        L_0x0023:
            r2 = r6
            org.xbill.DNS.Cache$Element r2 = (org.xbill.DNS.Cache.Element) r2     // Catch:{ all -> 0x0046 }
            int r6 = r2.getType()     // Catch:{ all -> 0x0046 }
            if (r6 != r7) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            if (r2 != 0) goto L_0x0032
            monitor-exit(r4)
            return r1
        L_0x0032:
            boolean r6 = r2.expired()     // Catch:{ all -> 0x0046 }
            if (r6 == 0) goto L_0x003d
            r4.removeElement(r5, r7)     // Catch:{ all -> 0x0046 }
            monitor-exit(r4)
            return r1
        L_0x003d:
            int r5 = r2.compareCredibility(r8)     // Catch:{ all -> 0x0046 }
            monitor-exit(r4)
            if (r5 >= 0) goto L_0x0045
            return r1
        L_0x0045:
            return r2
        L_0x0046:
            r5 = move-exception
            goto L_0x0050
        L_0x0048:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0046 }
            java.lang.String r6 = "oneElement(ANY)"
            r5.<init>(r6)     // Catch:{ all -> 0x0046 }
            throw r5     // Catch:{ all -> 0x0046 }
        L_0x0050:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Cache.oneElement(org.xbill.DNS.Name, java.lang.Object, int, int):org.xbill.DNS.Cache$Element");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0047, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void removeElement(org.xbill.DNS.Name r4, int r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            org.xbill.DNS.Cache$CacheMap r0 = r3.data     // Catch:{ all -> 0x0048 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0048 }
            if (r0 != 0) goto L_0x000b
            monitor-exit(r3)
            return
        L_0x000b:
            boolean r1 = r0 instanceof java.util.List     // Catch:{ all -> 0x0048 }
            if (r1 == 0) goto L_0x0037
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x0048 }
            r1 = 0
        L_0x0012:
            int r2 = r0.size()     // Catch:{ all -> 0x0048 }
            if (r1 >= r2) goto L_0x0046
            java.lang.Object r2 = r0.get(r1)     // Catch:{ all -> 0x0048 }
            org.xbill.DNS.Cache$Element r2 = (org.xbill.DNS.Cache.Element) r2     // Catch:{ all -> 0x0048 }
            int r2 = r2.getType()     // Catch:{ all -> 0x0048 }
            if (r2 != r5) goto L_0x0034
            r0.remove(r1)     // Catch:{ all -> 0x0048 }
            int r5 = r0.size()     // Catch:{ all -> 0x0048 }
            if (r5 != 0) goto L_0x0032
            org.xbill.DNS.Cache$CacheMap r5 = r3.data     // Catch:{ all -> 0x0048 }
            r5.remove(r4)     // Catch:{ all -> 0x0048 }
        L_0x0032:
            monitor-exit(r3)
            return
        L_0x0034:
            int r1 = r1 + 1
            goto L_0x0012
        L_0x0037:
            org.xbill.DNS.Cache$Element r0 = (org.xbill.DNS.Cache.Element) r0     // Catch:{ all -> 0x0048 }
            int r0 = r0.getType()     // Catch:{ all -> 0x0048 }
            if (r0 == r5) goto L_0x0041
            monitor-exit(r3)
            return
        L_0x0041:
            org.xbill.DNS.Cache$CacheMap r5 = r3.data     // Catch:{ all -> 0x0048 }
            r5.remove(r4)     // Catch:{ all -> 0x0048 }
        L_0x0046:
            monitor-exit(r3)
            return
        L_0x0048:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Cache.removeElement(org.xbill.DNS.Name, int):void");
    }

    private synchronized void removeName(Name name) {
        this.data.remove(name);
    }

    public SetResponse addMessage(Message message) {
        char c10;
        Message message2 = message;
        char c11 = 5;
        boolean flag = message.getHeader().getFlag(5);
        Record question = message.getQuestion();
        int rcode = message.getHeader().getRcode();
        boolean check = Options.check("verbosecache");
        if ((rcode != 0 && rcode != 3) || question == null) {
            return null;
        }
        Name name = question.getName();
        int type = question.getType();
        int dClass = question.getDClass();
        HashSet hashSet = new HashSet();
        int i10 = 1;
        RRset[] sectionRRsets = message2.getSectionRRsets(1);
        SetResponse setResponse = null;
        Name name2 = name;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < sectionRRsets.length) {
            if (sectionRRsets[i11].getDClass() != dClass) {
                c10 = c11;
            } else {
                int type2 = sectionRRsets[i11].getType();
                Name name3 = sectionRRsets[i11].getName();
                int cred = getCred(i10, flag);
                if ((type2 == type || type == 255) && name3.equals(name2)) {
                    addRRset(sectionRRsets[i11], cred);
                    if (name2 == name) {
                        SetResponse setResponse2 = setResponse == null ? new SetResponse(6) : setResponse;
                        setResponse2.addRRset(sectionRRsets[i11]);
                        setResponse = setResponse2;
                    }
                    markAdditional(sectionRRsets[i11], hashSet);
                    c10 = 5;
                    z10 = true;
                } else {
                    if (type2 == 5 && name3.equals(name2)) {
                        addRRset(sectionRRsets[i11], cred);
                        if (name2 == name) {
                            setResponse = new SetResponse(4, sectionRRsets[i11]);
                        }
                        name2 = ((CNAMERecord) sectionRRsets[i11].first()).getTarget();
                    } else if (type2 == 39 && name2.subdomain(name3)) {
                        addRRset(sectionRRsets[i11], cred);
                        if (name2 == name) {
                            c10 = 5;
                            setResponse = new SetResponse(5, sectionRRsets[i11]);
                        } else {
                            c10 = 5;
                        }
                        try {
                            name2 = name2.fromDNAME((DNAMERecord) sectionRRsets[i11].first());
                        } catch (NameTooLongException unused) {
                        }
                    }
                    c10 = 5;
                }
            }
            i11++;
            c11 = c10;
            i10 = 1;
        }
        int i12 = 2;
        RRset[] sectionRRsets2 = message2.getSectionRRsets(2);
        RRset rRset = null;
        RRset rRset2 = null;
        for (int i13 = 0; i13 < sectionRRsets2.length; i13++) {
            if (sectionRRsets2[i13].getType() == 6 && name2.subdomain(sectionRRsets2[i13].getName())) {
                rRset2 = sectionRRsets2[i13];
            } else if (sectionRRsets2[i13].getType() == 2 && name2.subdomain(sectionRRsets2[i13].getName())) {
                rRset = sectionRRsets2[i13];
            }
        }
        if (!z10) {
            if (rcode == 3) {
                type = 0;
            }
            if (rcode == 3 || rRset2 != null || rRset == null) {
                addNegative(name2, type, rRset2 != null ? (SOARecord) rRset2.first() : null, getCred(2, flag));
                if (setResponse == null) {
                    if (rcode == 3) {
                        i12 = 1;
                    }
                    setResponse = SetResponse.ofType(i12);
                }
            } else {
                addRRset(rRset, getCred(2, flag));
                markAdditional(rRset, hashSet);
                if (setResponse == null) {
                    setResponse = new SetResponse(3, rRset);
                }
            }
        } else if (rcode == 0 && rRset != null) {
            addRRset(rRset, getCred(2, flag));
            markAdditional(rRset, hashSet);
        }
        SetResponse setResponse3 = setResponse;
        RRset[] sectionRRsets3 = message2.getSectionRRsets(3);
        for (int i14 = 0; i14 < sectionRRsets3.length; i14++) {
            int type3 = sectionRRsets3[i14].getType();
            if ((type3 == 1 || type3 == 28 || type3 == 38) && hashSet.contains(sectionRRsets3[i14].getName())) {
                addRRset(sectionRRsets3[i14], getCred(3, flag));
            }
        }
        if (check) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("addMessage: ");
            stringBuffer.append(setResponse3);
            printStream.println(stringBuffer.toString());
        }
        return setResponse3;
    }

    public synchronized void addNegative(Name name, int i10, SOARecord sOARecord, int i11) {
        Name name2 = name;
        int i12 = i11;
        synchronized (this) {
            long ttl = sOARecord != null ? sOARecord.getTTL() : 0;
            int i13 = i10;
            Element findElement = findElement(name, i10, 0);
            if (ttl != 0) {
                if (findElement != null && findElement.compareCredibility(i12) <= 0) {
                    findElement = null;
                }
                if (findElement == null) {
                    addElement(name, new NegativeElement(name, i10, sOARecord, i11, (long) this.maxncache));
                }
            } else if (findElement != null && findElement.compareCredibility(i12) <= 0) {
                removeElement(name, i10);
            }
        }
    }

    public synchronized void addRRset(RRset rRset, int i10) {
        long ttl = rRset.getTTL();
        Name name = rRset.getName();
        int type = rRset.getType();
        Element findElement = findElement(name, type, 0);
        if (ttl != 0) {
            if (findElement != null && findElement.compareCredibility(i10) <= 0) {
                findElement = null;
            }
            if (findElement == null) {
                addElement(name, rRset instanceof CacheRRset ? (CacheRRset) rRset : new CacheRRset(rRset, i10, (long) this.maxcache));
            }
        } else if (findElement != null && findElement.compareCredibility(i10) <= 0) {
            removeElement(name, type);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0033, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void addRecord(org.xbill.DNS.Record r3, int r4, java.lang.Object r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            org.xbill.DNS.Name r5 = r3.getName()     // Catch:{ all -> 0x0034 }
            int r0 = r3.getRRsetType()     // Catch:{ all -> 0x0034 }
            boolean r1 = org.xbill.DNS.Type.isRR(r0)     // Catch:{ all -> 0x0034 }
            if (r1 != 0) goto L_0x0011
            monitor-exit(r2)
            return
        L_0x0011:
            org.xbill.DNS.Cache$Element r5 = r2.findElement(r5, r0, r4)     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0023
            org.xbill.DNS.Cache$CacheRRset r5 = new org.xbill.DNS.Cache$CacheRRset     // Catch:{ all -> 0x0034 }
            int r0 = r2.maxcache     // Catch:{ all -> 0x0034 }
            long r0 = (long) r0     // Catch:{ all -> 0x0034 }
            r5.<init>((org.xbill.DNS.Record) r3, (int) r4, (long) r0)     // Catch:{ all -> 0x0034 }
            r2.addRRset(r5, r4)     // Catch:{ all -> 0x0034 }
            goto L_0x0032
        L_0x0023:
            int r4 = r5.compareCredibility(r4)     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x0032
            boolean r4 = r5 instanceof org.xbill.DNS.Cache.CacheRRset     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x0032
            org.xbill.DNS.Cache$CacheRRset r5 = (org.xbill.DNS.Cache.CacheRRset) r5     // Catch:{ all -> 0x0034 }
            r5.addRR(r3)     // Catch:{ all -> 0x0034 }
        L_0x0032:
            monitor-exit(r2)
            return
        L_0x0034:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Cache.addRecord(org.xbill.DNS.Record, int, java.lang.Object):void");
    }

    public synchronized void clearCache() {
        this.data.clear();
    }

    public RRset[] findAnyRecords(Name name, int i10) {
        return findRecords(name, i10, 2);
    }

    public RRset[] findRecords(Name name, int i10) {
        return findRecords(name, i10, 3);
    }

    public void flushName(Name name) {
        removeName(name);
    }

    public void flushSet(Name name, int i10) {
        removeElement(name, i10);
    }

    public int getDClass() {
        return this.dclass;
    }

    public int getMaxCache() {
        return this.maxcache;
    }

    public int getMaxEntries() {
        return this.data.getMaxSize();
    }

    public int getMaxNCache() {
        return this.maxncache;
    }

    public int getSize() {
        return this.data.size();
    }

    /* access modifiers changed from: protected */
    public synchronized SetResponse lookup(Name name, int i10, int i11) {
        Name name2;
        int i12 = i10;
        int i13 = i11;
        synchronized (this) {
            int labels = name.labels();
            int i14 = labels;
            while (i14 >= 1) {
                boolean z10 = i14 == 1;
                boolean z11 = i14 == labels;
                if (z10) {
                    name2 = Name.root;
                    Name name3 = name;
                } else if (z11) {
                    name2 = name;
                    Name name4 = name2;
                } else {
                    name2 = new Name(name, labels - i14);
                }
                Object obj = this.data.get(name2);
                if (obj != null) {
                    if (z11 && i12 == 255) {
                        SetResponse setResponse = new SetResponse(6);
                        Element[] allElements = allElements(obj);
                        int i15 = 0;
                        for (Element element : allElements) {
                            if (element.expired()) {
                                removeElement(name2, element.getType());
                            } else if (element instanceof CacheRRset) {
                                if (element.compareCredibility(i13) >= 0) {
                                    setResponse.addRRset((CacheRRset) element);
                                    i15++;
                                }
                            }
                        }
                        if (i15 > 0) {
                            return setResponse;
                        }
                    } else if (z11) {
                        Element oneElement = oneElement(name2, obj, i12, i13);
                        if (oneElement != null && (oneElement instanceof CacheRRset)) {
                            SetResponse setResponse2 = new SetResponse(6);
                            setResponse2.addRRset((CacheRRset) oneElement);
                            return setResponse2;
                        } else if (oneElement != null) {
                            SetResponse setResponse3 = new SetResponse(2);
                            return setResponse3;
                        } else {
                            Element oneElement2 = oneElement(name2, obj, 5, i13);
                            if (oneElement2 != null && (oneElement2 instanceof CacheRRset)) {
                                SetResponse setResponse4 = new SetResponse(4, (CacheRRset) oneElement2);
                                return setResponse4;
                            }
                        }
                    } else {
                        Element oneElement3 = oneElement(name2, obj, 39, i13);
                        if (oneElement3 != null && (oneElement3 instanceof CacheRRset)) {
                            SetResponse setResponse5 = new SetResponse(5, (CacheRRset) oneElement3);
                            return setResponse5;
                        }
                    }
                    Element oneElement4 = oneElement(name2, obj, 2, i13);
                    if (oneElement4 != null && (oneElement4 instanceof CacheRRset)) {
                        SetResponse setResponse6 = new SetResponse(3, (CacheRRset) oneElement4);
                        return setResponse6;
                    } else if (!z11) {
                        continue;
                    } else if (oneElement(name2, obj, 0, i13) != null) {
                        SetResponse ofType = SetResponse.ofType(1);
                        return ofType;
                    }
                }
                i14--;
            }
            SetResponse ofType2 = SetResponse.ofType(0);
            return ofType2;
        }
    }

    public SetResponse lookupRecords(Name name, int i10, int i11) {
        return lookup(name, i10, i11);
    }

    public void setMaxCache(int i10) {
        this.maxcache = i10;
    }

    public void setMaxEntries(int i10) {
        this.data.setMaxSize(i10);
    }

    public void setMaxNCache(int i10) {
        this.maxncache = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this) {
            for (Object allElements : this.data.values()) {
                Element[] allElements2 = allElements(allElements);
                for (Element append : allElements2) {
                    stringBuffer.append(append);
                    stringBuffer.append("\n");
                }
            }
        }
        return stringBuffer.toString();
    }
}
