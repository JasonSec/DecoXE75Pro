package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.a0;
import org.bouncycastle.asn1.cms.o0;
import org.bouncycastle.asn1.cms.z;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.i0;
import org.bouncycastle.operator.q;

public abstract class a1 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    private final z f21732a;

    /* renamed from: b  reason: collision with root package name */
    protected final i0 f21733b;

    protected a1(z zVar, i0 i0Var) {
        this.f21732a = zVar;
        this.f21733b = i0Var;
    }

    public final o0 a(q qVar) throws CMSException {
        try {
            return new o0(new a0(this.f21732a, this.f21733b.a(), new f2(this.f21733b.b(qVar))));
        } catch (OperatorException e10) {
            throw new CMSException("exception wrapping content key: " + e10.getMessage(), e10);
        }
    }
}
