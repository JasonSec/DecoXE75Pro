package org.bouncycastle.cert.crmf;

import gn.m;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.x;
import org.bouncycastle.pkcs.l;
import org.bouncycastle.util.Strings;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private x f97857a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f97858b;

    /* renamed from: c  reason: collision with root package name */
    private g f97859c;

    public f(x xVar, d0 d0Var) {
        this(xVar, d0Var, (g) null);
    }

    public f(x xVar, d0 d0Var, g gVar) {
        this.f97857a = xVar;
        this.f97858b = d0Var;
        this.f97859c = gVar;
    }

    private m d(byte[] bArr) throws CRMFException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream b10 = this.f97858b.b(byteArrayOutputStream);
        try {
            b10.write(bArr);
            b10.close();
            b a10 = this.f97858b.a();
            try {
                this.f97857a.b(this.f97858b.getKey());
                return new m((b) null, a10, new u1(this.f97857a.b(this.f97858b.getKey())), this.f97857a.a(), (z) null, new u1(byteArrayOutputStream.toByteArray()));
            } catch (OperatorException e10) {
                throw new CRMFException("cannot wrap key: " + e10.getMessage(), e10);
            }
        } catch (IOException e11) {
            throw new CRMFException("cannot process data: " + e11.getMessage(), e11);
        }
    }

    private byte[] e(byte[] bArr) {
        g gVar = this.f97859c;
        return gVar != null ? gVar.a(bArr) : bArr;
    }

    public m a(u uVar) throws CRMFException {
        l lVar = new l(uVar);
        try {
            return new m(uVar.S(), this.f97858b.a(), new u1(this.f97857a.b(this.f97858b.getKey())), this.f97857a.a(), (z) null, new u1(lVar.a(this.f97858b).c()));
        } catch (IllegalStateException e10) {
            throw new CRMFException("cannot encode key: " + e10.getMessage(), e10);
        } catch (OperatorException e11) {
            throw new CRMFException("cannot wrap key: " + e11.getMessage(), e11);
        }
    }

    public m b(X509CertificateHolder x509CertificateHolder) throws CRMFException {
        try {
            return d(e(x509CertificateHolder.getEncoded()));
        } catch (IOException e10) {
            throw new CRMFException("cannot encode certificate: " + e10.getMessage(), e10);
        }
    }

    public m c(char[] cArr) throws CRMFException {
        return d(e(Strings.n(cArr)));
    }
}
