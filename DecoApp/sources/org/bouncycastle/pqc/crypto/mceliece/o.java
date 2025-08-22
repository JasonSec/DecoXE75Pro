package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.math.linearalgebra.z;

public class o implements k {

    /* renamed from: f  reason: collision with root package name */
    public static final int f101589f = 11;

    /* renamed from: g  reason: collision with root package name */
    public static final int f101590g = 50;

    /* renamed from: a  reason: collision with root package name */
    private int f101591a;

    /* renamed from: b  reason: collision with root package name */
    private int f101592b;

    /* renamed from: c  reason: collision with root package name */
    private int f101593c;

    /* renamed from: d  reason: collision with root package name */
    private int f101594d;

    /* renamed from: e  reason: collision with root package name */
    private s f101595e;

    public o() {
        this(11, 50);
    }

    public o(int i10) {
        this(i10, (s) null);
    }

    public o(int i10, int i11) {
        this(i10, i11, (s) null);
    }

    public o(int i10, int i11, int i12) {
        this(i10, i11, i12, (s) null);
    }

    public o(int i10, int i11, int i12, s sVar) {
        this.f101591a = i10;
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            int i13 = 1 << i10;
            this.f101593c = i13;
            this.f101592b = i11;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 > i13) {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            } else if (z.b(i12) != i10 || !z.f(i12)) {
                throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
            } else {
                this.f101594d = i12;
                this.f101595e = sVar;
            }
        } else {
            throw new IllegalArgumentException(" m is too large");
        }
    }

    public o(int i10, int i11, s sVar) {
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        } else if (i10 <= 32) {
            this.f101591a = i10;
            int i12 = 1 << i10;
            this.f101593c = i12;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            } else if (i11 <= i12) {
                this.f101592b = i11;
                this.f101594d = z.e(i10);
                this.f101595e = sVar;
            } else {
                throw new IllegalArgumentException("t must be less than n = 2^m");
            }
        } else {
            throw new IllegalArgumentException("m is too large");
        }
    }

    public o(int i10, s sVar) {
        if (i10 >= 1) {
            this.f101591a = 0;
            this.f101593c = 1;
            while (true) {
                int i11 = this.f101593c;
                if (i11 < i10) {
                    this.f101593c = i11 << 1;
                    this.f101591a++;
                } else {
                    int i12 = i11 >>> 1;
                    this.f101592b = i12;
                    int i13 = this.f101591a;
                    this.f101592b = i12 / i13;
                    this.f101594d = z.e(i13);
                    this.f101595e = sVar;
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("key size must be positive");
        }
    }

    public o(s sVar) {
        this(11, 50, sVar);
    }

    public int a() {
        return this.f101594d;
    }

    public int b() {
        return this.f101591a;
    }

    public int c() {
        return this.f101593c;
    }

    public int d() {
        return this.f101592b;
    }
}
