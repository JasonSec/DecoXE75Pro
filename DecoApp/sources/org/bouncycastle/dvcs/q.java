package org.bouncycastle.dvcs;

import in.h;
import in.j;
import in.k;
import in.m;
import java.io.IOException;
import java.util.Date;
import org.bouncycastle.cms.l0;

public class q extends g {
    public q() {
        super(new h(m.f87864c));
    }

    public f i(l0 l0Var) throws DVCSException {
        try {
            return b(new k(l0Var.getEncoded()));
        } catch (IOException e10) {
            throw new DVCSException("Failed to encode CMS signed data", e10);
        }
    }

    public void j(Date date) {
        this.f67751c.i(new j(date));
    }
}
