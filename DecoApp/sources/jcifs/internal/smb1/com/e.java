package jcifs.internal.smb1.com;

import jcifs.internal.smb1.c;
import tl.g;

public class e extends c {
    public e(g gVar, String str) {
        super(gVar, (byte) 0, str);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = 4;
        return (i11 + d1(this.C0, bArr, i11)) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("SmbComCreateDirectory[" + super.toString() + ",directoryName=" + this.C0 + "]");
    }
}
