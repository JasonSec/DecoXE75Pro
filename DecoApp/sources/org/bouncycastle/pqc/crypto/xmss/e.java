package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;

final class e {

    /* renamed from: a  reason: collision with root package name */
    private final s f101959a;

    /* renamed from: b  reason: collision with root package name */
    private final int f101960b;

    protected e(y yVar, int i10) {
        if (yVar != null) {
            this.f101959a = c.a(yVar);
            this.f101960b = i10;
            return;
        }
        throw new NullPointerException("digest == null");
    }

    private byte[] e(int i10, byte[] bArr, byte[] bArr2) {
        byte[] t10 = k0.t((long) i10, this.f101960b);
        this.f101959a.update(t10, 0, t10.length);
        this.f101959a.update(bArr, 0, bArr.length);
        this.f101959a.update(bArr2, 0, bArr2.length);
        int i11 = this.f101960b;
        byte[] bArr3 = new byte[i11];
        s sVar = this.f101959a;
        if (sVar instanceof m0) {
            ((m0) sVar).g(bArr3, 0, i11);
        } else {
            sVar.doFinal(bArr3, 0);
        }
        return bArr3;
    }

    /* access modifiers changed from: protected */
    public byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f101960b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i10) {
            return e(0, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f101960b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i10 * 2) {
            return e(1, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length == this.f101960b * 3) {
            return e(2, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong key length");
    }

    /* access modifiers changed from: protected */
    public byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f101960b) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == 32) {
            return e(3, bArr, bArr2);
        } else {
            throw new IllegalArgumentException("wrong address length");
        }
    }
}
