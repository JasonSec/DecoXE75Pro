package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;
import org.bouncycastle.util.a;

public final class l1 implements r {

    /* renamed from: f  reason: collision with root package name */
    private static final int f51082f = -1;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f51083a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f51084b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f51085c;

    /* renamed from: d  reason: collision with root package name */
    private final int f51086d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f51087e;

    private l1(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, boolean z10) {
        if (bArr != null) {
            this.f51083a = a.p(bArr);
            if (bArr3 == null) {
                this.f51087e = new byte[0];
            } else {
                this.f51087e = a.p(bArr3);
            }
            this.f51086d = i10;
            if (bArr2 == null) {
                this.f51084b = new byte[0];
            } else {
                this.f51084b = a.p(bArr2);
            }
            this.f51085c = z10;
            return;
        }
        throw new IllegalArgumentException("A KDF requires Ki (a seed) as input");
    }

    public static l1 a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        if (i10 == 8 || i10 == 16 || i10 == 24 || i10 == 32) {
            return new l1(bArr, bArr2, bArr3, i10, true);
        }
        throw new IllegalArgumentException("Length of counter should be 8, 16, 24 or 32");
    }

    public static l1 b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return new l1(bArr, bArr2, bArr3, -1, false);
    }

    public byte[] c() {
        return a.p(this.f51087e);
    }

    public byte[] d() {
        return this.f51084b;
    }

    public byte[] e() {
        return this.f51083a;
    }

    public int f() {
        return this.f51086d;
    }

    public boolean g() {
        return this.f51085c;
    }
}
