package org.bouncycastle.jce;

import java.io.IOException;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.w1;

public class j extends w1 implements Principal {
    public j(String str) {
        super(str);
    }

    public j(Hashtable hashtable) {
        super(hashtable);
    }

    public j(Vector vector, Hashtable hashtable) {
        super(vector, hashtable);
    }

    public j(Vector vector, Vector vector2) {
        super(vector, vector2);
    }

    public j(d dVar) {
        super((f0) dVar.o());
    }

    public j(w1 w1Var) {
        super((f0) w1Var.o());
    }

    public j(boolean z10, String str) {
        super(z10, str);
    }

    public j(boolean z10, Hashtable hashtable, String str) {
        super(z10, hashtable, str);
    }

    public j(byte[] bArr) throws IOException {
        super(f0(new s(bArr)));
    }

    private static f0 f0(s sVar) throws IOException {
        try {
            return f0.a0(sVar.r());
        } catch (IllegalArgumentException e10) {
            throw new IOException("not an ASN.1 Sequence: " + e10);
        }
    }

    public byte[] getEncoded() {
        try {
            return G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException e10) {
            throw new RuntimeException(e10.toString());
        }
    }

    public String getName() {
        return toString();
    }
}
