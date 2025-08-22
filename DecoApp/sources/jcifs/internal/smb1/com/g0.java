package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import tl.g;

public class g0 extends a {
    private long A1;

    public g0(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        this.A1 = ((long) wl.a.a(bArr, i10)) & 65535;
        return 8;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public final long k1() {
        return this.A1;
    }

    public String toString() {
        return new String("SmbComWriteAndXResponse[" + super.toString() + ",count=" + this.A1 + "]");
    }
}
