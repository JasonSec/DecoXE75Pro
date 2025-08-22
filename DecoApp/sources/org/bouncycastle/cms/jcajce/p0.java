package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.c0;

public class p0 implements c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f22037a = "1.2.840.113549.1.9.16.3.8";

    public b a() {
        return new b(new y("1.2.840.113549.1.9.16.3.8"));
    }

    public OutputStream b(OutputStream outputStream) {
        return new DeflaterOutputStream(outputStream);
    }
}
