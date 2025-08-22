package org.bouncycastle.dvcs;

import java.io.IOException;
import org.bouncycastle.asn1.j;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.e0;
import org.bouncycastle.cms.l0;
import org.bouncycastle.cms.m0;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f67757a;

    public m(m0 m0Var) {
        this.f67757a = m0Var;
    }

    public l0 a(e eVar) throws DVCSException {
        try {
            return this.f67757a.n(new e0(eVar.b(), eVar.a().o().G(j.f96487a)), true);
        } catch (CMSException e10) {
            throw new DVCSException("Could not sign DVCS request", e10);
        } catch (IOException e11) {
            throw new DVCSException("Could not encode DVCS request", e11);
        }
    }
}
