package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;
import org.bouncycastle.util.a;

public final class k1 implements r {

    /* renamed from: e  reason: collision with root package name */
    private static final int f51073e = 32;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f51074a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f51075b;

    /* renamed from: c  reason: collision with root package name */
    private final int f51076c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f51077d;

    private k1(byte[] bArr, byte[] bArr2, int i10, boolean z10) {
        if (bArr != null) {
            this.f51074a = a.p(bArr);
            if (bArr2 == null) {
                this.f51077d = new byte[0];
            } else {
                this.f51077d = a.p(bArr2);
            }
            if (i10 == 8 || i10 == 16 || i10 == 24 || i10 == 32) {
                this.f51076c = i10;
                this.f51075b = z10;
                return;
            }
            throw new IllegalArgumentException("Length of counter should be 8, 16, 24 or 32");
        }
        throw new IllegalArgumentException("A KDF requires Ki (a seed) as input");
    }

    public static k1 a(byte[] bArr, byte[] bArr2, int i10) {
        return new k1(bArr, bArr2, i10, true);
    }

    public static k1 b(byte[] bArr, byte[] bArr2) {
        return new k1(bArr, bArr2, 32, false);
    }

    public byte[] c() {
        return a.p(this.f51077d);
    }

    public byte[] d() {
        return this.f51074a;
    }

    public int e() {
        return this.f51076c;
    }

    public boolean f() {
        return this.f51075b;
    }
}
