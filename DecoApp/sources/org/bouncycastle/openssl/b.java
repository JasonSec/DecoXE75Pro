package org.bouncycastle.openssl;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import ep.a;
import ep.c;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.pkcs.k;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class b implements c {

    /* renamed from: c  reason: collision with root package name */
    private static final y[] f100882c = {r.E9, org.bouncycastle.asn1.oiw.b.f96701j};

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f100883d = {48, 49, jcifs.internal.smb1.c.f91090i1, 51, jcifs.internal.smb1.c.f91091j1, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: a  reason: collision with root package name */
    private final Object f100884a;

    /* renamed from: b  reason: collision with root package name */
    private final f f100885b;

    public b(Object obj) {
        this.f100884a = obj;
        this.f100885b = null;
    }

    public b(Object obj, f fVar) {
        this.f100884a = obj;
        this.f100885b = fVar;
    }

    private ep.b b(Object obj) throws IOException {
        byte[] bArr;
        String str;
        if (obj instanceof ep.b) {
            return (ep.b) obj;
        }
        if (obj instanceof c) {
            return ((c) obj).a();
        }
        if (obj instanceof X509CertificateHolder) {
            bArr = ((X509CertificateHolder) obj).getEncoded();
            str = i.f100900f;
        } else if (obj instanceof X509CRLHolder) {
            bArr = ((X509CRLHolder) obj).getEncoded();
            str = i.f100903i;
        } else if (obj instanceof m) {
            bArr = ((m) obj).b();
            str = i.f100901g;
        } else if (obj instanceof u) {
            u uVar = (u) obj;
            y J = uVar.S().J();
            if (J.T(s.Z4)) {
                bArr = uVar.Y().o().getEncoded();
                str = i.f100910p;
            } else {
                y[] yVarArr = f100882c;
                if (J.T(yVarArr[0]) || J.T(yVarArr[1])) {
                    org.bouncycastle.asn1.x509.s K = org.bouncycastle.asn1.x509.s.K(uVar.S().Q());
                    i iVar = new i();
                    iVar.a(new t(0));
                    iVar.a(new t(K.Q()));
                    iVar.a(new t(K.S()));
                    iVar.a(new t(K.J()));
                    BigInteger c02 = t.Z(uVar.Y()).c0();
                    iVar.a(new t(K.J().modPow(c02, K.Q())));
                    iVar.a(new t(c02));
                    bArr = new j2(iVar).getEncoded();
                    str = i.f100911q;
                } else if (J.T(r.U8)) {
                    bArr = uVar.Y().o().getEncoded();
                    str = i.f100912r;
                } else {
                    bArr = uVar.getEncoded();
                    str = i.f100914t;
                }
            }
        } else if (obj instanceof c1) {
            bArr = ((c1) obj).getEncoded();
            str = i.f100908n;
        } else if (obj instanceof X509AttributeCertificateHolder) {
            bArr = ((X509AttributeCertificateHolder) obj).getEncoded();
            str = i.f100906l;
        } else if (obj instanceof org.bouncycastle.pkcs.b) {
            bArr = ((org.bouncycastle.pkcs.b) obj).c();
            str = i.f100898d;
        } else if (obj instanceof k) {
            bArr = ((k) obj).b();
            str = i.f100913s;
        } else if (obj instanceof n) {
            bArr = ((n) obj).getEncoded();
            str = i.f100904j;
        } else {
            throw new PemGenerationException("unknown object passed - can't encode.");
        }
        f fVar = this.f100885b;
        if (fVar == null) {
            return new ep.b(str, bArr);
        }
        String o10 = Strings.o(fVar.getAlgorithm());
        if (o10.equals("DESEDE")) {
            o10 = "DES-EDE3-CBC";
        }
        byte[] b10 = this.f100885b.b();
        byte[] a10 = this.f100885b.a(bArr);
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new a("Proc-Type", "4,ENCRYPTED"));
        arrayList.add(new a("DEK-Info", o10 + AppInfo.f17638o + c(b10)));
        return new ep.b(str, arrayList, a10);
    }

    private String c(byte[] bArr) throws IOException {
        char[] cArr = new char[(bArr.length * 2)];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10] & 255;
            int i11 = i10 * 2;
            byte[] bArr2 = f100883d;
            cArr[i11] = (char) bArr2[b10 >>> 4];
            cArr[i11 + 1] = (char) bArr2[b10 & BinaryMemcacheOpcodes.PREPEND];
        }
        return new String(cArr);
    }

    public ep.b a() throws PemGenerationException {
        try {
            return b(this.f100884a);
        } catch (IOException e10) {
            throw new PemGenerationException("encoding exception: " + e10.getMessage(), e10);
        }
    }
}
