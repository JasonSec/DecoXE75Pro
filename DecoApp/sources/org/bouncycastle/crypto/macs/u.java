package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class u implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte f50632a;

    /* renamed from: b  reason: collision with root package name */
    private byte f50633b = 0;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50634c = null;

    /* renamed from: d  reason: collision with root package name */
    private byte f50635d = 0;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50636e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50637f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50638g;

    /* renamed from: h  reason: collision with root package name */
    private byte f50639h;

    /* renamed from: i  reason: collision with root package name */
    private byte f50640i;

    /* renamed from: j  reason: collision with root package name */
    private byte f50641j;

    /* renamed from: k  reason: collision with root package name */
    private byte f50642k;

    private void d(byte[] bArr, byte[] bArr2) {
        this.f50635d = 0;
        this.f50634c = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            this.f50634c[i10] = (byte) i10;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr3 = this.f50634c;
            byte b10 = this.f50635d;
            int i12 = i11 & 255;
            byte b11 = bArr3[i12];
            byte b12 = bArr3[(b10 + b11 + bArr[i11 % bArr.length]) & 255];
            this.f50635d = b12;
            bArr3[i12] = bArr3[b12 & 255];
            bArr3[b12 & 255] = b11;
        }
        for (int i13 = 0; i13 < 768; i13++) {
            byte[] bArr4 = this.f50634c;
            byte b13 = this.f50635d;
            int i14 = i13 & 255;
            byte b14 = bArr4[i14];
            byte b15 = bArr4[(b13 + b14 + bArr2[i13 % bArr2.length]) & 255];
            this.f50635d = b15;
            bArr4[i14] = bArr4[b15 & 255];
            bArr4[b15 & 255] = b14;
        }
        this.f50633b = 0;
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            n1 n1Var = (n1) v1Var.b();
            if (v1Var.b() instanceof n1) {
                byte[] a10 = v1Var.a();
                this.f50637f = a10;
                if (a10 == null || a10.length < 1 || a10.length > 768) {
                    throw new IllegalArgumentException("VMPC-MAC requires 1 to 768 bytes of IV");
                }
                this.f50638g = n1Var.a();
                reset();
                return;
            }
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC-MAC Init parameters must include an IV");
    }

    public String b() {
        return "VMPC-MAC";
    }

    public int c() {
        return 20;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        for (int i11 = 1; i11 < 25; i11++) {
            byte[] bArr2 = this.f50634c;
            byte b10 = this.f50635d;
            byte b11 = this.f50633b;
            byte b12 = bArr2[(b10 + bArr2[b11 & 255]) & 255];
            this.f50635d = b12;
            byte b13 = this.f50642k;
            byte b14 = this.f50641j;
            byte b15 = bArr2[(b13 + b14 + i11) & 255];
            this.f50642k = b15;
            byte b16 = this.f50640i;
            byte b17 = bArr2[(b14 + b16 + i11) & 255];
            this.f50641j = b17;
            byte b18 = this.f50639h;
            byte b19 = bArr2[(b16 + b18 + i11) & 255];
            this.f50640i = b19;
            byte b20 = bArr2[(b18 + b12 + i11) & 255];
            this.f50639h = b20;
            byte[] bArr3 = this.f50636e;
            byte b21 = this.f50632a;
            bArr3[b21 & 31] = (byte) (b20 ^ bArr3[b21 & 31]);
            bArr3[(b21 + 1) & 31] = (byte) (b19 ^ bArr3[(b21 + 1) & 31]);
            bArr3[(b21 + 2) & 31] = (byte) (b17 ^ bArr3[(b21 + 2) & 31]);
            bArr3[(b21 + 3) & 31] = (byte) (b15 ^ bArr3[(b21 + 3) & 31]);
            this.f50632a = (byte) ((b21 + 4) & 31);
            byte b22 = bArr2[b11 & 255];
            bArr2[b11 & 255] = bArr2[b12 & 255];
            bArr2[b12 & 255] = b22;
            this.f50633b = (byte) ((b11 + 1) & 255);
        }
        for (int i12 = 0; i12 < 768; i12++) {
            byte[] bArr4 = this.f50634c;
            byte b23 = this.f50635d;
            int i13 = i12 & 255;
            byte b24 = bArr4[i13];
            byte b25 = bArr4[(b23 + b24 + this.f50636e[i12 & 31]) & 255];
            this.f50635d = b25;
            bArr4[i13] = bArr4[b25 & 255];
            bArr4[b25 & 255] = b24;
        }
        byte[] bArr5 = new byte[20];
        for (int i14 = 0; i14 < 20; i14++) {
            byte[] bArr6 = this.f50634c;
            int i15 = i14 & 255;
            byte b26 = bArr6[(this.f50635d + bArr6[i15]) & 255];
            this.f50635d = b26;
            bArr5[i14] = bArr6[(bArr6[bArr6[b26 & 255] & 255] + 1) & 255];
            byte b27 = bArr6[i15];
            bArr6[i15] = bArr6[b26 & 255];
            bArr6[b26 & 255] = b27;
        }
        System.arraycopy(bArr5, 0, bArr, i10, 20);
        reset();
        return 20;
    }

    public void reset() {
        d(this.f50638g, this.f50637f);
        this.f50633b = 0;
        this.f50642k = 0;
        this.f50641j = 0;
        this.f50640i = 0;
        this.f50639h = 0;
        this.f50632a = 0;
        this.f50636e = new byte[32];
        for (int i10 = 0; i10 < 32; i10++) {
            this.f50636e[i10] = 0;
        }
    }

    public void update(byte b10) throws IllegalStateException {
        byte[] bArr = this.f50634c;
        byte b11 = this.f50635d;
        byte b12 = this.f50633b;
        byte b13 = bArr[(b11 + bArr[b12 & 255]) & 255];
        this.f50635d = b13;
        byte b14 = this.f50642k;
        byte b15 = this.f50641j;
        byte b16 = bArr[(b14 + b15) & 255];
        this.f50642k = b16;
        byte b17 = this.f50640i;
        byte b18 = bArr[(b15 + b17) & 255];
        this.f50641j = b18;
        byte b19 = this.f50639h;
        byte b20 = bArr[(b17 + b19) & 255];
        this.f50640i = b20;
        byte b21 = bArr[(b19 + b13 + ((byte) (b10 ^ bArr[(bArr[bArr[b13 & 255] & 255] + 1) & 255]))) & 255];
        this.f50639h = b21;
        byte[] bArr2 = this.f50636e;
        byte b22 = this.f50632a;
        bArr2[b22 & 31] = (byte) (b21 ^ bArr2[b22 & 31]);
        bArr2[(b22 + 1) & 31] = (byte) (b20 ^ bArr2[(b22 + 1) & 31]);
        bArr2[(b22 + 2) & 31] = (byte) (b18 ^ bArr2[(b22 + 2) & 31]);
        bArr2[(b22 + 3) & 31] = (byte) (b16 ^ bArr2[(b22 + 3) & 31]);
        this.f50632a = (byte) ((b22 + 4) & 31);
        byte b23 = bArr[b12 & 255];
        bArr[b12 & 255] = bArr[b13 & 255];
        bArr[b13 & 255] = b23;
        this.f50633b = (byte) ((b12 + 1) & 255);
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        if (i10 + i11 <= bArr.length) {
            for (int i12 = 0; i12 < i11; i12++) {
                update(bArr[i10 + i12]);
            }
            return;
        }
        throw new DataLengthException("input buffer too short");
    }
}
