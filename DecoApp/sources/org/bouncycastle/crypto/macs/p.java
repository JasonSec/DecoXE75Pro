package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.s;

public class p implements a0 {

    /* renamed from: e  reason: collision with root package name */
    private static final int f50587e = 64;

    /* renamed from: f  reason: collision with root package name */
    private static final byte f50588f = 54;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f50589g = 92;

    /* renamed from: a  reason: collision with root package name */
    private s f50590a;

    /* renamed from: b  reason: collision with root package name */
    private int f50591b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50592c = new byte[64];

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50593d = new byte[64];

    public p(s sVar) {
        this.f50590a = sVar;
        this.f50591b = sVar.e();
    }

    public void a(k kVar) {
        this.f50590a.reset();
        byte[] a10 = ((n1) kVar).a();
        if (a10.length <= 64) {
            System.arraycopy(a10, 0, this.f50592c, 0, a10.length);
            int length = a10.length;
            while (true) {
                byte[] bArr = this.f50592c;
                if (length >= bArr.length) {
                    break;
                }
                bArr[length] = 0;
                length++;
            }
        } else {
            this.f50590a.update(a10, 0, a10.length);
            this.f50590a.doFinal(this.f50592c, 0);
            int i10 = this.f50591b;
            while (true) {
                byte[] bArr2 = this.f50592c;
                if (i10 >= bArr2.length) {
                    break;
                }
                bArr2[i10] = 0;
                i10++;
            }
        }
        byte[] bArr3 = this.f50592c;
        byte[] bArr4 = new byte[bArr3.length];
        this.f50593d = bArr4;
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        int i11 = 0;
        while (true) {
            byte[] bArr5 = this.f50592c;
            if (i11 >= bArr5.length) {
                break;
            }
            bArr5[i11] = (byte) (bArr5[i11] ^ f50588f);
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[] bArr6 = this.f50593d;
            if (i12 < bArr6.length) {
                bArr6[i12] = (byte) (bArr6[i12] ^ f50589g);
                i12++;
            } else {
                s sVar = this.f50590a;
                byte[] bArr7 = this.f50592c;
                sVar.update(bArr7, 0, bArr7.length);
                return;
            }
        }
    }

    public String b() {
        return this.f50590a.b() + "/HMAC";
    }

    public int c() {
        return this.f50591b;
    }

    public s d() {
        return this.f50590a;
    }

    public int doFinal(byte[] bArr, int i10) {
        int i11 = this.f50591b;
        byte[] bArr2 = new byte[i11];
        this.f50590a.doFinal(bArr2, 0);
        s sVar = this.f50590a;
        byte[] bArr3 = this.f50593d;
        sVar.update(bArr3, 0, bArr3.length);
        this.f50590a.update(bArr2, 0, i11);
        int doFinal = this.f50590a.doFinal(bArr, i10);
        reset();
        return doFinal;
    }

    public void reset() {
        this.f50590a.reset();
        s sVar = this.f50590a;
        byte[] bArr = this.f50592c;
        sVar.update(bArr, 0, bArr.length);
    }

    public void update(byte b10) {
        this.f50590a.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f50590a.update(bArr, i10, i11);
    }
}
