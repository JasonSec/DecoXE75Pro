package jcifs.internal.smb1.net;

import jcifs.internal.smb1.trans.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import wl.a;

public class d extends b {
    private static final Logger U1 = LoggerFactory.getLogger((Class<?>) d.class);
    private int S1;
    private int T1;

    public d(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        Y0(false);
        e[] eVarArr = new e[g1()];
        int i12 = i10;
        for (int i13 = 0; i13 < g1(); i13++) {
            e eVar = new e();
            eVarArr[i13] = eVar;
            eVar.f91188j0 = P0(bArr, i12, 13, false);
            int i14 = i12 + 14;
            eVar.f91189k0 = a.a(bArr, i14);
            int i15 = i14 + 2;
            int b10 = a.b(bArr, i15);
            i12 = i15 + 4;
            eVar.f91190l0 = P0(bArr, ((b10 & 65535) - this.S1) + i10, 128, false);
            Logger logger = U1;
            if (logger.isTraceEnabled()) {
                logger.trace(eVar.toString());
            }
        }
        s1(eVarArr);
        return i12 - i10;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        t1(a.a(bArr, i10));
        int i12 = i10 + 2;
        this.S1 = a.a(bArr, i12);
        int i13 = i12 + 2;
        r1(a.a(bArr, i13));
        int i14 = i13 + 2;
        this.T1 = a.a(bArr, i14);
        return (i14 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("NetShareEnumResponse[" + super.toString() + ",status=" + i1() + ",converter=" + this.S1 + ",entriesReturned=" + g1() + ",totalAvailableEntries=" + this.T1 + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }
}
