package jcifs.internal.smb1.trans;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;

public class h extends b {
    private final byte[] S1;

    public h(g gVar, byte[] bArr) {
        super(gVar);
        this.S1 = bArr;
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        byte[] bArr2 = this.S1;
        if (i11 <= bArr2.length) {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return i11;
        }
        throw new SMBProtocolDecodingException("Payload exceeds buffer size");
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
        return new String("TransTransactNamedPipeResponse[" + super.toString() + "]");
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
