package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class o1 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    protected byte f50111a = 0;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f50112b = null;

    /* renamed from: c  reason: collision with root package name */
    protected byte f50113c = 0;

    /* renamed from: d  reason: collision with root package name */
    protected byte[] f50114d;

    /* renamed from: e  reason: collision with root package name */
    protected byte[] f50115e;

    public void a(boolean z10, k kVar) {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            if (v1Var.b() instanceof n1) {
                n1 n1Var = (n1) v1Var.b();
                byte[] a10 = v1Var.a();
                this.f50114d = a10;
                if (a10 == null || a10.length < 1 || a10.length > 768) {
                    throw new IllegalArgumentException("VMPC requires 1 to 768 bytes of IV");
                }
                byte[] a11 = n1Var.a();
                this.f50115e = a11;
                d(a11, this.f50114d);
                return;
            }
            throw new IllegalArgumentException("VMPC init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC init parameters must include an IV");
    }

    public String b() {
        return "VMPC";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                byte[] bArr3 = this.f50112b;
                byte b10 = this.f50113c;
                byte b11 = this.f50111a;
                byte b12 = bArr3[(b10 + bArr3[b11 & 255]) & 255];
                this.f50113c = b12;
                byte b13 = bArr3[(bArr3[bArr3[b12 & 255] & 255] + 1) & 255];
                byte b14 = bArr3[b11 & 255];
                bArr3[b11 & 255] = bArr3[b12 & 255];
                bArr3[b12 & 255] = b14;
                this.f50111a = (byte) ((b11 + 1) & 255);
                bArr2[i13 + i12] = (byte) (bArr[i13 + i10] ^ b13);
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    /* access modifiers changed from: protected */
    public void d(byte[] bArr, byte[] bArr2) {
        this.f50113c = 0;
        this.f50112b = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            this.f50112b[i10] = (byte) i10;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr3 = this.f50112b;
            byte b10 = this.f50113c;
            int i12 = i11 & 255;
            byte b11 = bArr3[i12];
            byte b12 = bArr3[(b10 + b11 + bArr[i11 % bArr.length]) & 255];
            this.f50113c = b12;
            bArr3[i12] = bArr3[b12 & 255];
            bArr3[b12 & 255] = b11;
        }
        for (int i13 = 0; i13 < 768; i13++) {
            byte[] bArr4 = this.f50112b;
            byte b13 = this.f50113c;
            int i14 = i13 & 255;
            byte b14 = bArr4[i14];
            byte b15 = bArr4[(b13 + b14 + bArr2[i13 % bArr2.length]) & 255];
            this.f50113c = b15;
            bArr4[i14] = bArr4[b15 & 255];
            bArr4[b15 & 255] = b14;
        }
        this.f50111a = 0;
    }

    public byte e(byte b10) {
        byte[] bArr = this.f50112b;
        byte b11 = this.f50113c;
        byte b12 = this.f50111a;
        byte b13 = bArr[(b11 + bArr[b12 & 255]) & 255];
        this.f50113c = b13;
        byte b14 = bArr[(bArr[bArr[b13 & 255] & 255] + 1) & 255];
        byte b15 = bArr[b12 & 255];
        bArr[b12 & 255] = bArr[b13 & 255];
        bArr[b13 & 255] = b15;
        this.f50111a = (byte) ((b12 + 1) & 255);
        return (byte) (b10 ^ b14);
    }

    public void reset() {
        d(this.f50115e, this.f50114d);
    }
}
