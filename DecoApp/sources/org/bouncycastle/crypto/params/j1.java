package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;
import org.bouncycastle.util.a;

public final class j1 implements r {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51055a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51056b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f51057c;

    /* renamed from: d  reason: collision with root package name */
    private int f51058d;

    public j1(byte[] bArr, byte[] bArr2, int i10) {
        this(bArr, (byte[]) null, bArr2, i10);
    }

    public j1(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        if (bArr != null) {
            this.f51055a = a.p(bArr);
            if (bArr2 == null) {
                this.f51056b = new byte[0];
            } else {
                this.f51056b = a.p(bArr2);
            }
            if (bArr3 == null) {
                this.f51057c = new byte[0];
            } else {
                this.f51057c = a.p(bArr3);
            }
            if (i10 == 8 || i10 == 16 || i10 == 24 || i10 == 32) {
                this.f51058d = i10;
                return;
            }
            throw new IllegalArgumentException("Length of counter should be 8, 16, 24 or 32");
        }
        throw new IllegalArgumentException("A KDF requires Ki (a seed) as input");
    }

    public byte[] a() {
        return a.p(this.f51057c);
    }

    public byte[] b() {
        return a.p(this.f51056b);
    }

    public byte[] c() {
        return a.p(this.f51057c);
    }

    public byte[] d() {
        return this.f51055a;
    }

    public int e() {
        return this.f51058d;
    }
}
