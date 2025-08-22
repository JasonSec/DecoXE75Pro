package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import org.bouncycastle.asn1.y;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.util.j;

public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, BDS> bdsState = new TreeMap();
    private transient long maxIndex;

    BDSStateMap(long j10) {
        this.maxIndex = j10;
    }

    BDSStateMap(BDSStateMap bDSStateMap, long j10) {
        for (Integer next : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(next, new BDS(bDSStateMap.bdsState.get(next)));
        }
        this.maxIndex = j10;
    }

    BDSStateMap(w wVar, long j10, byte[] bArr, byte[] bArr2) {
        this.maxIndex = (1 << wVar.a()) - 1;
        for (long j11 = 0; j11 < j10; j11++) {
            updateState(wVar, j11, bArr, bArr2);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.maxIndex);
    }

    /* access modifiers changed from: package-private */
    public BDS get(int i10) {
        return this.bdsState.get(j.g(i10));
    }

    public long getMaxIndex() {
        return this.maxIndex;
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public void put(int i10, BDS bds) {
        this.bdsState.put(j.g(i10), bds);
    }

    /* access modifiers changed from: package-private */
    public BDS update(int i10, byte[] bArr, byte[] bArr2, g gVar) {
        return this.bdsState.put(j.g(i10), this.bdsState.get(j.g(i10)).getNextState(bArr, bArr2, gVar));
    }

    /* access modifiers changed from: package-private */
    public void updateState(w wVar, long j10, byte[] bArr, byte[] bArr2) {
        long j11 = j10;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        d0 j12 = wVar.j();
        int b10 = j12.b();
        long l10 = k0.l(j11, b10);
        int k10 = k0.k(j11, b10);
        g gVar = (g) ((g.b) new g.b().i(l10)).p(k10).e();
        int i10 = (1 << b10) - 1;
        if (k10 < i10) {
            if (get(0) == null || k10 == 0) {
                put(0, new BDS(j12, bArr3, bArr4, gVar));
            }
            update(0, bArr3, bArr4, gVar);
        }
        for (int i11 = 1; i11 < wVar.b(); i11++) {
            int k11 = k0.k(l10, b10);
            l10 = k0.l(l10, b10);
            g gVar2 = (g) ((g.b) ((g.b) new g.b().h(i11)).i(l10)).p(k11).e();
            if (this.bdsState.get(Integer.valueOf(i11)) == null || k0.p(j11, b10, i11)) {
                this.bdsState.put(Integer.valueOf(i11), new BDS(j12, bArr3, bArr4, gVar2));
            }
            if (k11 < i10 && k0.o(j11, b10, i11)) {
                update(i11, bArr3, bArr4, gVar2);
            }
        }
    }

    public BDSStateMap withWOTSDigest(y yVar) {
        BDSStateMap bDSStateMap = new BDSStateMap(this.maxIndex);
        for (Integer next : this.bdsState.keySet()) {
            bDSStateMap.bdsState.put(next, this.bdsState.get(next).withWOTSDigest(yVar));
        }
        return bDSStateMap;
    }
}
