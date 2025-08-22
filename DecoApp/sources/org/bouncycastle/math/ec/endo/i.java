package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;

public class i {

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f100258a;

    /* renamed from: b  reason: collision with root package name */
    protected final BigInteger f100259b;

    /* renamed from: c  reason: collision with root package name */
    protected final BigInteger f100260c;

    /* renamed from: d  reason: collision with root package name */
    protected final BigInteger f100261d;

    /* renamed from: e  reason: collision with root package name */
    protected final BigInteger f100262e;

    /* renamed from: f  reason: collision with root package name */
    protected final BigInteger f100263f;

    /* renamed from: g  reason: collision with root package name */
    protected final int f100264g;

    public i(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        a(bigIntegerArr, "v1");
        a(bigIntegerArr2, "v2");
        this.f100258a = bigIntegerArr[0];
        this.f100259b = bigIntegerArr[1];
        this.f100260c = bigIntegerArr2[0];
        this.f100261d = bigIntegerArr2[1];
        this.f100262e = bigInteger;
        this.f100263f = bigInteger2;
        this.f100264g = i10;
    }

    private static void a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public int b() {
        return this.f100264g;
    }

    public BigInteger c() {
        return this.f100262e;
    }

    public BigInteger d() {
        return this.f100263f;
    }

    public BigInteger e() {
        return this.f100258a;
    }

    public BigInteger f() {
        return this.f100259b;
    }

    public BigInteger g() {
        return this.f100260c;
    }

    public BigInteger h() {
        return this.f100261d;
    }
}
