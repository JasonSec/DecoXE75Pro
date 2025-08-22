package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class RRset implements Serializable {
    private static final long serialVersionUID = -3270249290171239695L;
    private short nsigs;
    private short position;
    private List rrs;

    public RRset() {
        this.rrs = new ArrayList(1);
        this.nsigs = 0;
        this.position = 0;
    }

    public RRset(RRset rRset) {
        synchronized (rRset) {
            this.rrs = (List) ((ArrayList) rRset.rrs).clone();
            this.nsigs = rRset.nsigs;
            this.position = rRset.position;
        }
    }

    public RRset(Record record) {
        this();
        safeAddRR(record);
    }

    private synchronized Iterator iterator(boolean z10, boolean z11) {
        int i10;
        List subList;
        int size = this.rrs.size();
        int i11 = z10 ? size - this.nsigs : this.nsigs;
        if (i11 == 0) {
            return Collections.EMPTY_LIST.iterator();
        }
        if (!z10) {
            i10 = size - this.nsigs;
        } else if (!z11) {
            i10 = 0;
        } else {
            if (this.position >= i11) {
                this.position = 0;
            }
            i10 = this.position;
            this.position = (short) (i10 + 1);
        }
        ArrayList arrayList = new ArrayList(i11);
        if (z10) {
            arrayList.addAll(this.rrs.subList(i10, i11));
            if (i10 != 0) {
                subList = this.rrs.subList(0, i10);
            }
            return arrayList.iterator();
        }
        subList = this.rrs.subList(i10, size);
        arrayList.addAll(subList);
        return arrayList.iterator();
    }

    private String iteratorToString(Iterator it2) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it2.hasNext()) {
            stringBuffer.append("[");
            stringBuffer.append(((Record) it2.next()).rdataToString());
            stringBuffer.append("]");
            if (it2.hasNext()) {
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    private void safeAddRR(Record record) {
        if (record instanceof RRSIGRecord) {
            this.rrs.add(record);
            this.nsigs = (short) (this.nsigs + 1);
        } else if (this.nsigs == 0) {
            this.rrs.add(record);
        } else {
            List list = this.rrs;
            list.add(list.size() - this.nsigs, record);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void addRR(org.xbill.DNS.Record r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.List r0 = r5.rrs     // Catch:{ all -> 0x0075 }
            int r0 = r0.size()     // Catch:{ all -> 0x0075 }
            if (r0 != 0) goto L_0x000e
            r5.safeAddRR(r6)     // Catch:{ all -> 0x0075 }
            monitor-exit(r5)
            return
        L_0x000e:
            org.xbill.DNS.Record r0 = r5.first()     // Catch:{ all -> 0x0075 }
            boolean r1 = r6.sameRRset(r0)     // Catch:{ all -> 0x0075 }
            if (r1 == 0) goto L_0x006d
            long r1 = r6.getTTL()     // Catch:{ all -> 0x0075 }
            long r3 = r0.getTTL()     // Catch:{ all -> 0x0075 }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0060
            long r1 = r6.getTTL()     // Catch:{ all -> 0x0075 }
            long r3 = r0.getTTL()     // Catch:{ all -> 0x0075 }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x003c
            org.xbill.DNS.Record r6 = r6.cloneRecord()     // Catch:{ all -> 0x0075 }
            long r0 = r0.getTTL()     // Catch:{ all -> 0x0075 }
            r6.setTTL(r0)     // Catch:{ all -> 0x0075 }
            goto L_0x0060
        L_0x003c:
            r0 = 0
        L_0x003d:
            java.util.List r1 = r5.rrs     // Catch:{ all -> 0x0075 }
            int r1 = r1.size()     // Catch:{ all -> 0x0075 }
            if (r0 >= r1) goto L_0x0060
            java.util.List r1 = r5.rrs     // Catch:{ all -> 0x0075 }
            java.lang.Object r1 = r1.get(r0)     // Catch:{ all -> 0x0075 }
            org.xbill.DNS.Record r1 = (org.xbill.DNS.Record) r1     // Catch:{ all -> 0x0075 }
            org.xbill.DNS.Record r1 = r1.cloneRecord()     // Catch:{ all -> 0x0075 }
            long r2 = r6.getTTL()     // Catch:{ all -> 0x0075 }
            r1.setTTL(r2)     // Catch:{ all -> 0x0075 }
            java.util.List r2 = r5.rrs     // Catch:{ all -> 0x0075 }
            r2.set(r0, r1)     // Catch:{ all -> 0x0075 }
            int r0 = r0 + 1
            goto L_0x003d
        L_0x0060:
            java.util.List r0 = r5.rrs     // Catch:{ all -> 0x0075 }
            boolean r0 = r0.contains(r6)     // Catch:{ all -> 0x0075 }
            if (r0 != 0) goto L_0x006b
            r5.safeAddRR(r6)     // Catch:{ all -> 0x0075 }
        L_0x006b:
            monitor-exit(r5)
            return
        L_0x006d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = "record does not match rrset"
            r6.<init>(r0)     // Catch:{ all -> 0x0075 }
            throw r6     // Catch:{ all -> 0x0075 }
        L_0x0075:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.RRset.addRR(org.xbill.DNS.Record):void");
    }

    public synchronized void clear() {
        this.rrs.clear();
        this.position = 0;
        this.nsigs = 0;
    }

    public synchronized void deleteRR(Record record) {
        if (this.rrs.remove(record) && (record instanceof RRSIGRecord)) {
            this.nsigs = (short) (this.nsigs - 1);
        }
    }

    public synchronized Record first() {
        if (this.rrs.size() != 0) {
        } else {
            throw new IllegalStateException("rrset is empty");
        }
        return (Record) this.rrs.get(0);
    }

    public int getDClass() {
        return first().getDClass();
    }

    public Name getName() {
        return first().getName();
    }

    public synchronized long getTTL() {
        return first().getTTL();
    }

    public int getType() {
        return first().getRRsetType();
    }

    public synchronized Iterator rrs() {
        return iterator(true, true);
    }

    public synchronized Iterator rrs(boolean z10) {
        return iterator(true, z10);
    }

    public synchronized Iterator sigs() {
        return iterator(false, false);
    }

    public synchronized int size() {
        return this.rrs.size() - this.nsigs;
    }

    public String toString() {
        if (this.rrs.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{ ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(getName());
        stringBuffer2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(getTTL());
        stringBuffer3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(DClass.string(getDClass()));
        stringBuffer4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(Type.string(getType()));
        stringBuffer5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append(iteratorToString(iterator(true, false)));
        if (this.nsigs > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(iteratorToString(iterator(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }
}
