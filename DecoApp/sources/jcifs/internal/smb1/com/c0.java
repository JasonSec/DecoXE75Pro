package jcifs.internal.smb1.com;

import java.io.UnsupportedEncodingException;
import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import tl.g;
import ul.m;

public class c0 extends a implements m {
    private static final int E1 = 1;
    private static final int F1 = 2;
    private boolean A1;
    private boolean B1;
    private String C1;
    private String D1 = "";

    public c0(g gVar, c cVar) {
        super(gVar, cVar);
    }

    public final String D() {
        return this.C1;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        int Q0 = Q0(bArr, i10, 32);
        try {
            this.C1 = new String(bArr, i10, Q0, "ASCII");
            return ((Q0 + 1) + i10) - i10;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    public final boolean M() {
        return this.B1;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        byte b10 = bArr[i10];
        boolean z10 = false;
        this.A1 = (b10 & 1) == 1;
        if ((b10 & 2) == 2) {
            z10 = true;
        }
        this.B1 = z10;
        return 2;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public boolean d0() {
        return q0() != 65535;
    }

    public final String k1() {
        return this.D1;
    }

    public final boolean l1() {
        return this.A1;
    }

    public String toString() {
        return new String("SmbComTreeConnectAndXResponse[" + super.toString() + ",supportSearchBits=" + this.A1 + ",shareIsInDfs=" + this.B1 + ",service=" + this.C1 + ",nativeFileSystem=" + this.D1 + "]");
    }
}
