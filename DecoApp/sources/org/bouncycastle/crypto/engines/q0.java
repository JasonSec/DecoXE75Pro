package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;

public class q0 implements k0 {

    /* renamed from: e  reason: collision with root package name */
    private static final int f50129e = 256;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50130a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f50131b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f50132c = 0;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50133d = null;

    private void d(byte[] bArr) {
        this.f50133d = bArr;
        this.f50131b = 0;
        this.f50132c = 0;
        if (this.f50130a == null) {
            this.f50130a = new byte[256];
        }
        for (int i10 = 0; i10 < 256; i10++) {
            this.f50130a[i10] = (byte) i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            byte[] bArr2 = this.f50130a;
            byte b10 = bArr2[i13];
            i12 = ((bArr[i11] & 255) + b10 + i12) & 255;
            bArr2[i13] = bArr2[i12];
            bArr2[i12] = b10;
            i11 = (i11 + 1) % bArr.length;
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            this.f50133d = a10;
            d(a10);
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + kVar.getClass().getName());
    }

    public String b() {
        return "RC4";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = (this.f50131b + 1) & 255;
                this.f50131b = i14;
                byte[] bArr3 = this.f50130a;
                byte b10 = bArr3[i14];
                int i15 = (this.f50132c + b10) & 255;
                this.f50132c = i15;
                bArr3[i14] = bArr3[i15];
                bArr3[i15] = b10;
                bArr2[i13 + i12] = (byte) (bArr3[(bArr3[i14] + b10) & 255] ^ bArr[i13 + i10]);
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public byte e(byte b10) {
        int i10 = (this.f50131b + 1) & 255;
        this.f50131b = i10;
        byte[] bArr = this.f50130a;
        byte b11 = bArr[i10];
        int i11 = (this.f50132c + b11) & 255;
        this.f50132c = i11;
        bArr[i10] = bArr[i11];
        bArr[i11] = b11;
        return (byte) (b10 ^ bArr[(bArr[i10] + b11) & 255]);
    }

    public void reset() {
        d(this.f50133d);
    }
}
