package org.bouncycastle.crypto;

import org.bouncycastle.util.Strings;

public abstract class c0 {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f34181a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f34182b;

    /* renamed from: c  reason: collision with root package name */
    protected int f34183c;

    protected c0() {
    }

    public static byte[] a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[((cArr.length + 1) * 2)];
        for (int i10 = 0; i10 != cArr.length; i10++) {
            int i11 = i10 * 2;
            char c10 = cArr[i10];
            bArr[i11] = (byte) (c10 >>> 8);
            bArr[i11 + 1] = (byte) c10;
        }
        return bArr;
    }

    public static byte[] b(char[] cArr) {
        if (cArr == null) {
            return new byte[0];
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) cArr[i10];
        }
        return bArr;
    }

    public static byte[] c(char[] cArr) {
        return cArr != null ? Strings.n(cArr) : new byte[0];
    }

    public abstract k d(int i10);

    public abstract k e(int i10);

    public abstract k f(int i10, int i11);

    public int g() {
        return this.f34183c;
    }

    public byte[] h() {
        return this.f34181a;
    }

    public byte[] i() {
        return this.f34182b;
    }

    public void j(byte[] bArr, byte[] bArr2, int i10) {
        this.f34181a = bArr;
        this.f34182b = bArr2;
        this.f34183c = i10;
    }
}
