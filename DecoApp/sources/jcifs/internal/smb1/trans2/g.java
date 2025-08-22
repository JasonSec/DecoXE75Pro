package jcifs.internal.smb1.trans2;

import jcifs.CIFSException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.trans.b;
import ul.a;
import vl.e;
import vl.f;
import vl.k;
import vl.m;

public class g extends b {
    private int S1;
    private k T1;

    public g(tl.g gVar, int i10) {
        super(gVar);
        this.S1 = i10;
        l0(50);
        u1((byte) 3);
    }

    private a y1() {
        int i10 = this.S1;
        if (i10 == -1) {
            return new m();
        }
        if (i10 == 3) {
            return new f();
        }
        if (i10 != 7) {
            return null;
        }
        return new e();
    }

    public <T extends k> T A1(Class<T> cls) throws CIFSException {
        if (cls.isAssignableFrom(this.T1.getClass())) {
            return z1();
        }
        throw new CIFSException("Incompatible file information class");
    }

    public int B1() {
        return this.S1;
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int i12;
        a y12 = y1();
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
        return 0;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("Trans2QueryFSInformationResponse[" + super.toString() + "]");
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

    public k z1() {
        return this.T1;
    }
}
