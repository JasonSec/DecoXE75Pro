package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import tl.g;

public class y extends a {
    private String A1 = "";
    private String B1 = "";
    private String C1 = "";
    private boolean D1;
    private byte[] E1 = null;

    public y(g gVar, c cVar) {
        super(gVar, cVar);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        int i11;
        if (G0()) {
            byte[] bArr2 = this.E1;
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
            i11 = this.E1.length + i10;
        } else {
            i11 = i10;
        }
        String N0 = N0(bArr, i11);
        this.A1 = N0;
        int Z0 = i11 + Z0(N0, i11);
        String O0 = O0(bArr, Z0, i10 + this.f91112u0, 255, J0());
        this.B1 = O0;
        int Z02 = Z0 + Z0(O0, Z0);
        if (!G0()) {
            String O02 = O0(bArr, Z02, i10 + this.f91112u0, 255, J0());
            this.C1 = O02;
            Z02 += Z0(O02, Z02);
        }
        return Z02 - i10;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        boolean z10 = true;
        if ((bArr[i10] & 1) != 1) {
            z10 = false;
        }
        this.D1 = z10;
        int i11 = i10 + 2;
        if (G0()) {
            int a10 = wl.a.a(bArr, i11);
            i11 += 2;
            this.E1 = new byte[a10];
        }
        return i11 - i10;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public final byte[] k1() {
        return this.E1;
    }

    public final String l1() {
        return this.B1;
    }

    public final String m1() {
        return this.A1;
    }

    public final String n1() {
        return this.C1;
    }

    public final boolean o1() {
        return this.D1;
    }

    public String toString() {
        return new String("SmbComSessionSetupAndXResponse[" + super.toString() + ",isLoggedInAsGuest=" + this.D1 + ",nativeOs=" + this.A1 + ",nativeLanMan=" + this.B1 + ",primaryDomain=" + this.C1 + "]");
    }
}
