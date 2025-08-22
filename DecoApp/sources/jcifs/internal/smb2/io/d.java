package jcifs.internal.smb2.io;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import wl.a;

public class d extends jcifs.internal.smb2.d {

    /* renamed from: r1  reason: collision with root package name */
    public static final int f91440r1 = 80;

    /* renamed from: n1  reason: collision with root package name */
    private int f91441n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91442o1;

    /* renamed from: p1  reason: collision with root package name */
    private byte[] f91443p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f91444q1;

    public d(g gVar, byte[] bArr, int i10) {
        super(gVar);
        this.f91443p1 = bArr;
        this.f91444q1 = i10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return N0() != -2147483643 && super.Q0();
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int a10 = a.a(bArr, i10);
        if (a10 == 9) {
            return U0(bArr, i10);
        }
        if (a10 == 17) {
            int i11 = i10 + 4;
            this.f91442o1 = a.b(bArr, i11);
            int i12 = i11 + 4;
            this.f91441n1 = a.b(bArr, i12);
            int i13 = i12 + 4 + 4;
            int H0 = H0() + ((short) bArr[i10 + 2]);
            int i14 = this.f91442o1;
            int i15 = this.f91444q1;
            int i16 = i14 + i15;
            byte[] bArr2 = this.f91443p1;
            if (i16 <= bArr2.length) {
                System.arraycopy(bArr, H0, bArr2, i15, i14);
                return Math.max(i13, H0 + this.f91442o1) - i10;
            }
            throw new SMBProtocolDecodingException("Buffer to small for read response");
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 17");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public int i1() {
        return this.f91442o1;
    }

    public int j1() {
        return this.f91441n1;
    }
}
