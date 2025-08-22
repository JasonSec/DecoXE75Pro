package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.d0;
import org.bouncycastle.asn1.cms.n0;
import org.bouncycastle.asn1.cms.o0;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.q;

public abstract class i1 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    protected final d f21905a;

    /* renamed from: b  reason: collision with root package name */
    private y f21906b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f21907c;

    protected i1(y yVar, d dVar) {
        this.f21906b = yVar;
        this.f21905a = dVar;
    }

    protected i1(byte[] bArr, d dVar) {
        this.f21907c = bArr;
        this.f21905a = dVar;
    }

    public final o0 a(q qVar) throws CMSException {
        n0 n0Var;
        try {
            byte[] b10 = this.f21905a.b(qVar);
            y yVar = this.f21906b;
            if (yVar == null) {
                n0Var = new n0((z) new f2(this.f21907c));
            }
            return new o0(new d0(n0Var, this.f21905a.a(), new f2(b10)));
        } catch (OperatorException e10) {
            throw new CMSException("exception wrapping content key: " + e10.getMessage(), e10);
        }
    }
}
