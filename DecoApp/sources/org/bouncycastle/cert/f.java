package org.bouncycastle.cert;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.i;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.o;
import pe.h;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private o f97945a;

    public f(o oVar) {
        this.f97945a = oVar;
    }

    private byte[] a(c1 c1Var) {
        byte[] Z = c1Var.T().Z();
        OutputStream outputStream = this.f97945a.getOutputStream();
        try {
            outputStream.write(Z);
            outputStream.close();
            return this.f97945a.c();
        } catch (IOException e10) {
            throw new CertRuntimeException("unable to calculate identifier: " + e10.getMessage(), e10);
        }
    }

    private byte[] g(X509CertificateHolder x509CertificateHolder) {
        if (x509CertificateHolder.getVersionNumber() != 3) {
            return a(x509CertificateHolder.getSubjectPublicKeyInfo());
        }
        y extension = x509CertificateHolder.getExtension(y.f97627e);
        return extension != null ? z.Z(extension.T()).b0() : a(x509CertificateHolder.getSubjectPublicKeyInfo());
    }

    public i b(c1 c1Var) {
        return new i(a(c1Var));
    }

    public i c(c1 c1Var, c0 c0Var, BigInteger bigInteger) {
        return new i(a(c1Var), c0Var, bigInteger);
    }

    public i d(X509CertificateHolder x509CertificateHolder) {
        return new i(g(x509CertificateHolder), new c0(new b0(x509CertificateHolder.getIssuer())), x509CertificateHolder.getSerialNumber());
    }

    public b1 e(c1 c1Var) {
        return new b1(a(c1Var));
    }

    public b1 f(c1 c1Var) {
        byte[] a10 = a(c1Var);
        byte[] bArr = new byte[8];
        System.arraycopy(a10, a10.length - 8, bArr, 0, 8);
        byte b10 = (byte) (bArr[0] & BinaryMemcacheOpcodes.PREPEND);
        bArr[0] = b10;
        bArr[0] = (byte) (b10 | h.J);
        return new b1(bArr);
    }
}
