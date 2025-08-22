package org.bouncycastle.jcajce.provider.asymmetric.util;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;

public class l {
    public static byte[] a(u uVar) {
        try {
            return uVar.G(j.f96487a);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(b bVar, h hVar) {
        try {
            return a(new u(bVar, hVar.o()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] c(b bVar, h hVar) {
        try {
            return e(new c1(bVar, hVar));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] d(b bVar, byte[] bArr) {
        try {
            return e(new c1(bVar, bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] e(c1 c1Var) {
        try {
            return c1Var.G(j.f96487a);
        } catch (Exception unused) {
            return null;
        }
    }
}
