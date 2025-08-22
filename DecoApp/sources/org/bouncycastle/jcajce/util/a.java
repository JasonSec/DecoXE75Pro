package org.bouncycastle.jcajce.util;

import java.io.IOException;
import java.security.AlgorithmParameters;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;

public class a {
    private a() {
    }

    public static h a(AlgorithmParameters algorithmParameters) throws IOException {
        try {
            return c0.V(algorithmParameters.getEncoded("ASN.1"));
        } catch (Exception unused) {
            return c0.V(algorithmParameters.getEncoded());
        }
    }

    public static void b(AlgorithmParameters algorithmParameters, h hVar) throws IOException {
        try {
            algorithmParameters.init(hVar.o().getEncoded(), "ASN.1");
        } catch (Exception unused) {
            algorithmParameters.init(hVar.o().getEncoded());
        }
    }
}
