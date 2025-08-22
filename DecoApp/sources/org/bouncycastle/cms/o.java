package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.cms.m;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.operator.v;

public class o extends r {
    public o(InputStream inputStream) throws CMSException {
        super(inputStream);
    }

    public o(byte[] bArr) throws CMSException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    public s0 b(v vVar) throws CMSException {
        try {
            m mVar = new m((g0) this.f22172a.a(16));
            org.bouncycastle.asn1.cms.o b10 = mVar.b();
            return new s0(b10.b(), vVar.a(mVar.a()).b(((a0) b10.a(4)).b()));
        } catch (IOException e10) {
            throw new CMSException("IOException reading compressed content.", e10);
        }
    }
}
