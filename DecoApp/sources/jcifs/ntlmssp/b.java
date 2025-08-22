package jcifs.ntlmssp;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import jcifs.internal.smb1.trans.a;

public abstract class b implements a {
    protected static final byte[] B = {78, a.f91202l2, 76, 77, a.f91201k2, a.f91201k2, 80, 0};
    protected static final byte[] C = {6, 1, 0, 0, 0, 0, 0, BinaryMemcacheOpcodes.PREPEND};
    protected static final int D = 1;
    protected static final int E = 2;
    protected static final int F = 3;
    private static final String G = "Cp850";
    protected static final String H = "UTF-16LE";
    private int A;

    static String c() {
        return "Cp850";
    }

    static byte[] d(byte[] bArr, int i10) {
        int f10 = f(bArr, i10);
        byte[] bArr2 = new byte[f10];
        System.arraycopy(bArr, e(bArr, i10 + 4), bArr2, 0, f10);
        return bArr2;
    }

    static int e(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int f(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    static int j(byte[] bArr, int i10, byte[] bArr2) {
        int length = bArr2 != null ? bArr2.length : 0;
        if (length == 0) {
            return i10 + 4;
        }
        m(bArr, i10, length);
        m(bArr, i10 + 2, length);
        return i10 + 4;
    }

    static int k(byte[] bArr, int i10, int i11, byte[] bArr2) {
        l(bArr, i11, i10);
        if (bArr2 == null || bArr2.length <= 0) {
            return 0;
        }
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        return bArr2.length;
    }

    static void l(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
    }

    static void m(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
    }

    public boolean a(int i10) {
        return (i10 & b()) != 0;
    }

    public int b() {
        return this.A;
    }

    public void g(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = i10 | b();
        } else {
            i11 = (i10 ^ -1) & b();
        }
        h(i11);
    }

    public void h(int i10) {
        this.A = i10;
    }

    public abstract byte[] i() throws IOException;
}
