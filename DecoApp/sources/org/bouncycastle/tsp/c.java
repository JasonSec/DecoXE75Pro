package org.bouncycastle.tsp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.j0;
import org.bouncycastle.asn1.x509.x;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.d2;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.j;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static List f102293a = Collections.unmodifiableList(new ArrayList());

    /* renamed from: b  reason: collision with root package name */
    private static final Map f102294b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map f102295c;

    static {
        HashMap hashMap = new HashMap();
        f102294b = hashMap;
        HashMap hashMap2 = new HashMap();
        f102295c = hashMap2;
        y yVar = s.I5;
        hashMap.put(yVar.d0(), j.g(16));
        y yVar2 = b.f96700i;
        hashMap.put(yVar2.d0(), j.g(20));
        y yVar3 = d.f96592f;
        hashMap.put(yVar3.d0(), j.g(28));
        y yVar4 = d.f96586c;
        hashMap.put(yVar4.d0(), j.g(32));
        y yVar5 = d.f96588d;
        hashMap.put(yVar5.d0(), j.g(48));
        y yVar6 = d.f96590e;
        hashMap.put(yVar6.d0(), j.g(64));
        y yVar7 = org.bouncycastle.asn1.teletrust.b.f97009c;
        hashMap.put(yVar7.d0(), j.g(16));
        y yVar8 = org.bouncycastle.asn1.teletrust.b.f97008b;
        hashMap.put(yVar8.d0(), j.g(20));
        y yVar9 = org.bouncycastle.asn1.teletrust.b.f97010d;
        hashMap.put(yVar9.d0(), j.g(32));
        y yVar10 = a.f96024b;
        hashMap.put(yVar10.d0(), j.g(32));
        y yVar11 = vn.a.f98434c;
        hashMap.put(yVar11.d0(), j.g(32));
        y yVar12 = vn.a.f98435d;
        hashMap.put(yVar12.d0(), j.g(64));
        y yVar13 = org.bouncycastle.asn1.gm.b.f96377b0;
        hashMap.put(yVar13.d0(), j.g(32));
        hashMap2.put(yVar.d0(), "MD5");
        hashMap2.put(yVar2.d0(), "SHA1");
        hashMap2.put(yVar3.d0(), "SHA224");
        hashMap2.put(yVar4.d0(), "SHA256");
        hashMap2.put(yVar5.d0(), "SHA384");
        hashMap2.put(yVar6.d0(), "SHA512");
        hashMap2.put(s.f96801d5.d0(), "SHA1");
        hashMap2.put(s.f96828m5.d0(), "SHA224");
        hashMap2.put(s.f96819j5.d0(), "SHA256");
        hashMap2.put(s.f96822k5.d0(), "SHA384");
        hashMap2.put(s.f96825l5.d0(), "SHA512");
        hashMap2.put(yVar7.d0(), "RIPEMD128");
        hashMap2.put(yVar8.d0(), "RIPEMD160");
        hashMap2.put(yVar9.d0(), "RIPEMD256");
        hashMap2.put(yVar10.d0(), "GOST3411");
        hashMap2.put(yVar11.d0(), "GOST3411-2012-256");
        hashMap2.put(yVar12.d0(), "GOST3411-2012-512");
        hashMap2.put(yVar13.d0(), "SM3");
    }

    static void a(a0 a0Var, y yVar, boolean z10, h hVar) throws TSPIOException {
        try {
            a0Var.a(yVar, z10, hVar);
        } catch (IOException e10) {
            throw new TSPIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    static int b(String str) throws TSPException {
        Integer num = (Integer) f102294b.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new TSPException("digest algorithm cannot be found.");
    }

    static List c(z zVar) {
        return zVar == null ? f102293a : Collections.unmodifiableList(Arrays.asList(zVar.S()));
    }

    public static Collection d(d2 d2Var, p pVar) throws TSPValidationException {
        ArrayList arrayList = new ArrayList();
        org.bouncycastle.asn1.cms.b r10 = d2Var.r();
        if (r10 != null) {
            i e10 = r10.e(s.f96806e7);
            for (int i10 = 0; i10 < e10.i(); i10++) {
                h0 K = ((org.bouncycastle.asn1.cms.a) e10.g(i10)).K();
                int i11 = 0;
                while (i11 < K.size()) {
                    try {
                        h hVar = new h(n.L(K.b0(i11)));
                        j i12 = hVar.i();
                        o a10 = pVar.a(i12.f());
                        OutputStream outputStream = a10.getOutputStream();
                        outputStream.write(d2Var.n());
                        outputStream.close();
                        if (org.bouncycastle.util.a.I(a10.c(), i12.h())) {
                            arrayList.add(hVar);
                            i11++;
                        } else {
                            throw new TSPValidationException("Incorrect digest in message imprint");
                        }
                    } catch (OperatorCreationException unused) {
                        throw new TSPValidationException("Unknown hash algorithm specified in timestamp");
                    } catch (Exception unused2) {
                        throw new TSPValidationException("Timestamp could not be parsed");
                    }
                }
            }
        }
        return arrayList;
    }

    public static void e(X509CertificateHolder x509CertificateHolder) throws TSPValidationException {
        if (x509CertificateHolder.toASN1Structure().b0() == 3) {
            org.bouncycastle.asn1.x509.y extension = x509CertificateHolder.getExtension(org.bouncycastle.asn1.x509.y.f97646x);
            if (extension == null) {
                throw new TSPValidationException("Certificate must have an ExtendedKeyUsage extension.");
            } else if (extension.V()) {
                x K = x.K(extension.T());
                if (!K.S(j0.f97335k) || K.size() != 1) {
                    throw new TSPValidationException("ExtendedKeyUsage not solely time stamping.");
                }
            } else {
                throw new TSPValidationException("Certificate must have an ExtendedKeyUsage extension marked as critical.");
            }
        } else {
            throw new IllegalArgumentException("Certificate must have an ExtendedKeyUsage extension.");
        }
    }
}
