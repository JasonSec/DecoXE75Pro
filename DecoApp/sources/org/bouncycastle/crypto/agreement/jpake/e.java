package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import org.bouncycastle.util.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f34105a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f34106b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger[] f34107c;

    public e(String str, BigInteger bigInteger, BigInteger[] bigIntegerArr) {
        g.w(str, "participantId");
        g.w(bigInteger, "a");
        g.w(bigIntegerArr, "knowledgeProofForX2s");
        this.f34105a = str;
        this.f34106b = bigInteger;
        this.f34107c = a.T(bigIntegerArr, bigIntegerArr.length);
    }

    public BigInteger a() {
        return this.f34106b;
    }

    public BigInteger[] b() {
        BigInteger[] bigIntegerArr = this.f34107c;
        return a.T(bigIntegerArr, bigIntegerArr.length);
    }

    public String c() {
        return this.f34105a;
    }
}
