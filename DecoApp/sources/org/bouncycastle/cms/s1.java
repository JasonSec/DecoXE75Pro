package org.bouncycastle.cms;

import java.security.SecureRandom;
import org.bouncycastle.asn1.cms.l0;
import org.bouncycastle.asn1.cms.o0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.q1;
import org.bouncycastle.operator.q;
import org.bouncycastle.util.a;

public abstract class s1 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    protected char[] f22179a;

    /* renamed from: b  reason: collision with root package name */
    private b f22180b;

    /* renamed from: c  reason: collision with root package name */
    private y f22181c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f22182d;

    /* renamed from: e  reason: collision with root package name */
    private int f22183e;

    /* renamed from: f  reason: collision with root package name */
    private int f22184f;

    /* renamed from: g  reason: collision with root package name */
    private int f22185g;

    /* renamed from: h  reason: collision with root package name */
    private q1.a f22186h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f22187i;

    /* renamed from: j  reason: collision with root package name */
    private int f22188j;

    protected s1(y yVar, char[] cArr) {
        this(yVar, cArr, d(yVar), ((Integer) t1.f22196j.get(yVar)).intValue());
    }

    protected s1(y yVar, char[] cArr, int i10, int i11) {
        this.f22179a = cArr;
        this.f22183e = 1;
        this.f22181c = yVar;
        this.f22184f = i10;
        this.f22185g = i11;
        this.f22186h = q1.a.f22165c;
        this.f22188j = 1024;
    }

    private static int d(y yVar) {
        Integer num = (Integer) t1.f22195i.get(yVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("cannot find key size for algorithm: " + yVar);
    }

    public o0 a(q qVar) throws CMSException {
        byte[] bArr = new byte[this.f22185g];
        if (this.f22182d == null) {
            this.f22182d = new SecureRandom();
        }
        this.f22182d.nextBytes(bArr);
        if (this.f22187i == null) {
            byte[] bArr2 = new byte[20];
            this.f22187i = bArr2;
            this.f22182d.nextBytes(bArr2);
        }
        b bVar = new b(s.f96867z5, new org.bouncycastle.asn1.pkcs.q(this.f22187i, this.f22188j, this.f22186h.f22171b));
        this.f22180b = bVar;
        f2 f2Var = new f2(c(new b(this.f22181c, new f2(bArr)), b(this.f22183e, bVar, this.f22184f), qVar));
        i iVar = new i();
        iVar.a(this.f22181c);
        iVar.a(new f2(bArr));
        return new o0(new l0(this.f22180b, new b(s.H6, new j2(iVar)), f2Var));
    }

    /* access modifiers changed from: protected */
    public abstract byte[] b(int i10, b bVar, int i11) throws CMSException;

    /* access modifiers changed from: protected */
    public abstract byte[] c(b bVar, byte[] bArr, q qVar) throws CMSException;

    public s1 e(q1.a aVar) {
        this.f22186h = aVar;
        return this;
    }

    public s1 f(int i10) {
        this.f22183e = i10;
        return this;
    }

    public s1 g(byte[] bArr, int i10) {
        this.f22187i = a.p(bArr);
        this.f22188j = i10;
        return this;
    }

    public s1 h(SecureRandom secureRandom) {
        this.f22182d = secureRandom;
        return this;
    }
}
