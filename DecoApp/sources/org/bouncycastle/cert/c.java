package org.bouncycastle.cert;

import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.f;
import org.bouncycastle.asn1.x509.g;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;

class c {

    /* renamed from: a  reason: collision with root package name */
    private static Set f97809a = Collections.unmodifiableSet(new HashSet());

    /* renamed from: b  reason: collision with root package name */
    private static List f97810b = Collections.unmodifiableList(new ArrayList());

    c() {
    }

    static void a(a0 a0Var, y yVar, boolean z10, h hVar) throws CertIOException {
        try {
            a0Var.a(yVar, z10, hVar);
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    static boolean[] b(d dVar) {
        if (dVar == null) {
            return null;
        }
        byte[] Z = dVar.Z();
        int length = (Z.length * 8) - dVar.i();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (Z[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    static u1 c(boolean[] zArr) {
        byte[] bArr = new byte[((zArr.length + 7) / 8)];
        for (int i10 = 0; i10 != zArr.length; i10++) {
            int i11 = i10 / 8;
            bArr[i11] = (byte) (bArr[i11] | (zArr[i10] ? 1 << (7 - (i10 % 8)) : 0));
        }
        int length = zArr.length % 8;
        return length == 0 ? new u1(bArr) : new u1(bArr, 8 - length);
    }

    static a0 d(a0 a0Var, y yVar) {
        z e10 = a0Var.e();
        a0 a0Var2 = new a0();
        Enumeration a02 = e10.a0();
        boolean z10 = false;
        while (a02.hasMoreElements()) {
            y yVar2 = (y) a02.nextElement();
            if (yVar2.T(yVar)) {
                z10 = true;
            } else {
                a0Var2.c(e10.L(yVar2));
            }
        }
        if (z10) {
            return a0Var2;
        }
        throw new IllegalArgumentException("remove - extension (OID = " + yVar + ") not found");
    }

    static a0 e(a0 a0Var, org.bouncycastle.asn1.x509.y yVar) {
        z e10 = a0Var.e();
        a0 a0Var2 = new a0();
        Enumeration a02 = e10.a0();
        boolean z10 = false;
        while (a02.hasMoreElements()) {
            y yVar2 = (y) a02.nextElement();
            if (yVar2.T(yVar.L())) {
                a0Var2.c(yVar);
                z10 = true;
            } else {
                a0Var2.c(e10.L(yVar2));
            }
        }
        if (z10) {
            return a0Var2;
        }
        throw new IllegalArgumentException("replace - original extension (OID = " + yVar.L() + ") not found");
    }

    private static f f(g gVar, b bVar, byte[] bArr) {
        i iVar = new i();
        iVar.a(gVar);
        iVar.a(bVar);
        iVar.a(new u1(bArr));
        return f.K(new j2(iVar));
    }

    private static p g(d1 d1Var, b bVar, byte[] bArr) {
        i iVar = new i();
        iVar.a(d1Var);
        iVar.a(bVar);
        iVar.a(new u1(bArr));
        return p.J(new j2(iVar));
    }

    static X509AttributeCertificateHolder h(org.bouncycastle.operator.f fVar, g gVar) {
        try {
            return new X509AttributeCertificateHolder(f(gVar, fVar.a(), k(fVar, gVar)));
        } catch (IOException unused) {
            throw new IllegalStateException("cannot produce attribute certificate signature");
        }
    }

    static X509CRLHolder i(org.bouncycastle.operator.f fVar, d1 d1Var) {
        try {
            return new X509CRLHolder(g(d1Var, fVar.a(), k(fVar, d1Var)));
        } catch (IOException unused) {
            throw new IllegalStateException("cannot produce certificate signature");
        }
    }

    static X509CertificateHolder j(org.bouncycastle.operator.f fVar, e1 e1Var) {
        try {
            return new X509CertificateHolder(l(e1Var, fVar.a(), k(fVar, e1Var)));
        } catch (IOException unused) {
            throw new IllegalStateException("cannot produce certificate signature");
        }
    }

    private static byte[] k(org.bouncycastle.operator.f fVar, w wVar) throws IOException {
        OutputStream outputStream = fVar.getOutputStream();
        wVar.E(outputStream, j.f96487a);
        outputStream.close();
        return fVar.getSignature();
    }

    private static o l(e1 e1Var, b bVar, byte[] bArr) {
        i iVar = new i();
        iVar.a(e1Var);
        iVar.a(bVar);
        iVar.a(new u1(bArr));
        return o.K(new j2(iVar));
    }

    static Set m(z zVar) {
        return zVar == null ? f97809a : Collections.unmodifiableSet(new HashSet(Arrays.asList(zVar.K())));
    }

    static List n(z zVar) {
        return zVar == null ? f97810b : Collections.unmodifiableList(Arrays.asList(zVar.S()));
    }

    static Set o(z zVar) {
        return zVar == null ? f97809a : Collections.unmodifiableSet(new HashSet(Arrays.asList(zVar.Z())));
    }

    static boolean p(b bVar, b bVar2) {
        if (!bVar.J().T(bVar2.J())) {
            return false;
        }
        if (org.bouncycastle.util.p.d("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            if (bVar.Q() == null) {
                return bVar2.Q() == null || bVar2.Q().equals(d2.f96091b);
            }
            if (bVar2.Q() == null) {
                return bVar.Q() == null || bVar.Q().equals(d2.f96091b);
            }
        }
        if (bVar.Q() != null) {
            return bVar.Q().equals(bVar2.Q());
        }
        if (bVar2.Q() != null) {
            return bVar2.Q().equals(bVar.Q());
        }
        return true;
    }

    static c0 q(byte[] bArr) throws IOException {
        c0 V = c0.V(bArr);
        if (V != null) {
            return V;
        }
        throw new IOException("no content found");
    }

    static Date r(org.bouncycastle.asn1.o oVar) {
        try {
            return oVar.c0();
        } catch (ParseException e10) {
            throw new IllegalStateException("unable to recover date: " + e10.getMessage());
        }
    }
}
