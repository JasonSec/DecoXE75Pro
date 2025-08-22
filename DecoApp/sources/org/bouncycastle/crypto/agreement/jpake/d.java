package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import org.bouncycastle.util.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f34100a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f34101b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f34102c;

    /* renamed from: d  reason: collision with root package name */
    private final BigInteger[] f34103d;

    /* renamed from: e  reason: collision with root package name */
    private final BigInteger[] f34104e;

    public d(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2) {
        g.w(str, "participantId");
        g.w(bigInteger, "gx1");
        g.w(bigInteger2, "gx2");
        g.w(bigIntegerArr, "knowledgeProofForX1");
        g.w(bigIntegerArr2, "knowledgeProofForX2");
        this.f34100a = str;
        this.f34101b = bigInteger;
        this.f34102c = bigInteger2;
        this.f34103d = a.T(bigIntegerArr, bigIntegerArr.length);
        this.f34104e = a.T(bigIntegerArr2, bigIntegerArr2.length);
    }

    public BigInteger a() {
        return this.f34101b;
    }

    public BigInteger b() {
        return this.f34102c;
    }

    public BigInteger[] c() {
        BigInteger[] bigIntegerArr = this.f34103d;
        return a.T(bigIntegerArr, bigIntegerArr.length);
    }

    public BigInteger[] d() {
        BigInteger[] bigIntegerArr = this.f34104e;
        return a.T(bigIntegerArr, bigIntegerArr.length);
    }

    public String e() {
        return this.f34100a;
    }
}
