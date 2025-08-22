package jcifs.internal.smb1.trans2;

import jcifs.CIFSException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.trans.b;
import vl.g;
import vl.h;
import vl.j;

public class i extends b {
    private final int S1;
    private g T1;

    public i(tl.g gVar, int i10) {
        super(gVar);
        this.S1 = i10;
        u1((byte) 5);
    }

    private g y1() {
        int i10 = this.S1;
        if (i10 == 4) {
            return new vl.b();
        }
        if (i10 == 5) {
            return new j();
        }
        if (i10 != 6) {
            return null;
        }
        return new h();
    }

    public <T extends g> T A1(Class<T> cls) throws CIFSException {
        if (cls.isAssignableFrom(this.T1.getClass())) {
            return this.T1;
        }
        throw new CIFSException("Incompatible file information class");
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int i12;
        g y12 = y1();
        if (y12 != null) {
            i12 = y12.f(bArr, i10, f1()) + i10;
            this.T1 = y12;
        } else {
            i12 = i10;
        }
        return i12 - i10;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        return 2;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("Trans2QueryPathInformationResponse[" + super.toString() + "]");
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

    public final g z1() {
        return this.T1;
    }
}
