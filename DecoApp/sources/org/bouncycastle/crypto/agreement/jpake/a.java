package org.bouncycastle.crypto.agreement.jpake;

import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.cms.d;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.s;

public class a {

    /* renamed from: q  reason: collision with root package name */
    public static final int f34070q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f34071r = 10;

    /* renamed from: s  reason: collision with root package name */
    public static final int f34072s = 20;

    /* renamed from: t  reason: collision with root package name */
    public static final int f34073t = 30;

    /* renamed from: u  reason: collision with root package name */
    public static final int f34074u = 40;

    /* renamed from: v  reason: collision with root package name */
    public static final int f34075v = 50;

    /* renamed from: w  reason: collision with root package name */
    public static final int f34076w = 60;

    /* renamed from: x  reason: collision with root package name */
    public static final int f34077x = 70;

    /* renamed from: a  reason: collision with root package name */
    private final String f34078a;

    /* renamed from: b  reason: collision with root package name */
    private char[] f34079b;

    /* renamed from: c  reason: collision with root package name */
    private final s f34080c;

    /* renamed from: d  reason: collision with root package name */
    private final SecureRandom f34081d;

    /* renamed from: e  reason: collision with root package name */
    private final BigInteger f34082e;

    /* renamed from: f  reason: collision with root package name */
    private final BigInteger f34083f;

    /* renamed from: g  reason: collision with root package name */
    private final BigInteger f34084g;

    /* renamed from: h  reason: collision with root package name */
    private String f34085h;

    /* renamed from: i  reason: collision with root package name */
    private BigInteger f34086i;

    /* renamed from: j  reason: collision with root package name */
    private BigInteger f34087j;

    /* renamed from: k  reason: collision with root package name */
    private BigInteger f34088k;

    /* renamed from: l  reason: collision with root package name */
    private BigInteger f34089l;

    /* renamed from: m  reason: collision with root package name */
    private BigInteger f34090m;

    /* renamed from: n  reason: collision with root package name */
    private BigInteger f34091n;

    /* renamed from: o  reason: collision with root package name */
    private BigInteger f34092o;

    /* renamed from: p  reason: collision with root package name */
    private int f34093p;

    public a(String str, char[] cArr) {
        this(str, cArr, c.f34099c);
    }

    public a(String str, char[] cArr, b bVar) {
        this(str, cArr, bVar, new e0(), n.f());
    }

    public a(String str, char[] cArr, b bVar, s sVar, SecureRandom secureRandom) {
        g.w(str, "participantId");
        g.w(cArr, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        g.w(bVar, "p");
        g.w(sVar, d.f21843b);
        g.w(secureRandom, "random");
        if (cArr.length != 0) {
            this.f34078a = str;
            this.f34079b = org.bouncycastle.util.a.Q(cArr, cArr.length);
            this.f34082e = bVar.b();
            this.f34083f = bVar.c();
            this.f34084g = bVar.a();
            this.f34080c = sVar;
            this.f34081d = secureRandom;
            this.f34093p = 0;
            return;
        }
        throw new IllegalArgumentException("Password must not be empty.");
    }

    public BigInteger a() {
        int i10 = this.f34093p;
        if (i10 >= 50) {
            throw new IllegalStateException("Key already calculated for " + this.f34078a);
        } else if (i10 >= 40) {
            BigInteger h10 = g.h(this.f34079b);
            org.bouncycastle.util.a.f0(this.f34079b, 0);
            this.f34079b = null;
            BigInteger e10 = g.e(this.f34082e, this.f34083f, this.f34091n, this.f34087j, h10, this.f34092o);
            this.f34086i = null;
            this.f34087j = null;
            this.f34092o = null;
            this.f34093p = 50;
            return e10;
        } else {
            throw new IllegalStateException("Round2 payload must be validated prior to creating key for " + this.f34078a);
        }
    }

    public d b() {
        if (this.f34093p < 10) {
            this.f34086i = g.k(this.f34083f, this.f34081d);
            this.f34087j = g.l(this.f34083f, this.f34081d);
            this.f34088k = g.c(this.f34082e, this.f34084g, this.f34086i);
            this.f34089l = g.c(this.f34082e, this.f34084g, this.f34087j);
            BigInteger[] j10 = g.j(this.f34082e, this.f34083f, this.f34084g, this.f34088k, this.f34086i, this.f34078a, this.f34080c, this.f34081d);
            BigInteger[] j11 = g.j(this.f34082e, this.f34083f, this.f34084g, this.f34089l, this.f34087j, this.f34078a, this.f34080c, this.f34081d);
            this.f34093p = 10;
            return new d(this.f34078a, this.f34088k, this.f34089l, j10, j11);
        }
        throw new IllegalStateException("Round1 payload already created for " + this.f34078a);
    }

    public e c() {
        int i10 = this.f34093p;
        if (i10 >= 30) {
            throw new IllegalStateException("Round2 payload already created for " + this.f34078a);
        } else if (i10 >= 20) {
            BigInteger b10 = g.b(this.f34082e, this.f34088k, this.f34090m, this.f34091n);
            BigInteger i11 = g.i(this.f34083f, this.f34087j, g.h(this.f34079b));
            BigInteger a10 = g.a(this.f34082e, this.f34083f, b10, i11);
            BigInteger[] j10 = g.j(this.f34082e, this.f34083f, b10, a10, i11, this.f34078a, this.f34080c, this.f34081d);
            this.f34093p = 30;
            return new e(this.f34078a, a10, j10);
        } else {
            throw new IllegalStateException("Round1 payload must be validated prior to creating Round2 payload for " + this.f34078a);
        }
    }

    public f d(BigInteger bigInteger) {
        int i10 = this.f34093p;
        if (i10 >= 60) {
            throw new IllegalStateException("Round3 payload already created for " + this.f34078a);
        } else if (i10 >= 50) {
            BigInteger g10 = g.g(this.f34078a, this.f34085h, this.f34088k, this.f34089l, this.f34090m, this.f34091n, bigInteger, this.f34080c);
            this.f34093p = 60;
            return new f(this.f34078a, g10);
        } else {
            throw new IllegalStateException("Keying material must be calculated prior to creating Round3 payload for " + this.f34078a);
        }
    }

    public int e() {
        return this.f34093p;
    }

    public void f(d dVar) throws CryptoException {
        if (this.f34093p < 20) {
            this.f34085h = dVar.e();
            this.f34090m = dVar.a();
            this.f34091n = dVar.b();
            BigInteger[] c10 = dVar.c();
            BigInteger[] d10 = dVar.d();
            g.x(this.f34078a, dVar.e());
            g.u(this.f34091n);
            g.z(this.f34082e, this.f34083f, this.f34084g, this.f34090m, c10, dVar.e(), this.f34080c);
            g.z(this.f34082e, this.f34083f, this.f34084g, this.f34091n, d10, dVar.e(), this.f34080c);
            this.f34093p = 20;
            return;
        }
        throw new IllegalStateException("Validation already attempted for round1 payload for" + this.f34078a);
    }

    public void g(e eVar) throws CryptoException {
        int i10 = this.f34093p;
        if (i10 >= 40) {
            throw new IllegalStateException("Validation already attempted for round2 payload for" + this.f34078a);
        } else if (i10 >= 20) {
            BigInteger b10 = g.b(this.f34082e, this.f34090m, this.f34088k, this.f34089l);
            this.f34092o = eVar.a();
            BigInteger[] b11 = eVar.b();
            g.x(this.f34078a, eVar.c());
            g.y(this.f34085h, eVar.c());
            g.t(b10);
            g.z(this.f34082e, this.f34083f, b10, this.f34092o, b11, eVar.c(), this.f34080c);
            this.f34093p = 40;
        } else {
            throw new IllegalStateException("Round1 payload must be validated prior to validating Round2 payload for " + this.f34078a);
        }
    }

    public void h(f fVar, BigInteger bigInteger) throws CryptoException {
        int i10 = this.f34093p;
        if (i10 >= 70) {
            throw new IllegalStateException("Validation already attempted for round3 payload for" + this.f34078a);
        } else if (i10 >= 50) {
            g.x(this.f34078a, fVar.b());
            g.y(this.f34085h, fVar.b());
            g.v(this.f34078a, this.f34085h, this.f34088k, this.f34089l, this.f34090m, this.f34091n, bigInteger, this.f34080c, fVar.a());
            this.f34088k = null;
            this.f34089l = null;
            this.f34090m = null;
            this.f34091n = null;
            this.f34093p = 70;
        } else {
            throw new IllegalStateException("Keying material must be calculated validated prior to validating Round3 payload for " + this.f34078a);
        }
    }
}
