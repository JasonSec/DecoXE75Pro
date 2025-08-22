package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.l;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.operator.c0;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f22106a = "1.2.840.113549.1.9.16.3.8";

    public m a(r0 r0Var, c0 c0Var) throws CMSException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            OutputStream b10 = c0Var.b(byteArrayOutputStream);
            r0Var.b(b10);
            b10.close();
            return new m(new org.bouncycastle.asn1.cms.n(k.A4, new l(c0Var.a(), new org.bouncycastle.asn1.cms.n(r0Var.getContentType(), new e1(byteArrayOutputStream.toByteArray())))));
        } catch (IOException e10) {
            throw new CMSException("exception encoding data.", e10);
        }
    }
}
