package org.bouncycastle.asn1.eac;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: d  reason: collision with root package name */
    private static int f96105d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static int f96106e = 2;

    /* renamed from: a  reason: collision with root package name */
    private c f96107a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f96108b;

    /* renamed from: c  reason: collision with root package name */
    private int f96109c;

    private a(org.bouncycastle.asn1.a aVar) throws IOException {
        c0(aVar);
    }

    public a(c cVar, byte[] bArr) throws IOException {
        this.f96107a = cVar;
        this.f96108b = org.bouncycastle.util.a.p(bArr);
        this.f96109c = this.f96109c | f96105d | f96106e;
    }

    public a(s sVar) throws IOException {
        b0(sVar);
    }

    public static a Y(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return new a(org.bouncycastle.asn1.a.c0(obj));
        } catch (IOException e10) {
            throw new ASN1ParsingException("unable to parse data: " + e10.getMessage(), e10);
        }
    }

    private void b0(s sVar) throws IOException {
        while (true) {
            c0 r10 = sVar.r();
            if (r10 == null) {
                return;
            }
            if (r10 instanceof org.bouncycastle.asn1.a) {
                c0((org.bouncycastle.asn1.a) r10);
            } else {
                throw new IOException("Invalid Input Stream for creating an Iso7816CertificateStructure");
            }
        }
    }

    private void c0(org.bouncycastle.asn1.a aVar) throws IOException {
        int i10;
        int i11;
        this.f96109c = 0;
        if (aVar.Z() == 33) {
            s sVar = new s(aVar.a0());
            while (true) {
                c0 r10 = sVar.r();
                if (r10 == null) {
                    sVar.close();
                    if (this.f96109c != (f96106e | f96105d)) {
                        throw new IOException("invalid CARDHOLDER_CERTIFICATE :" + aVar.Z());
                    }
                    return;
                } else if (r10 instanceof org.bouncycastle.asn1.a) {
                    org.bouncycastle.asn1.a aVar2 = (org.bouncycastle.asn1.a) r10;
                    int Z = aVar2.Z();
                    if (Z == 55) {
                        this.f96108b = aVar2.a0();
                        i11 = this.f96109c;
                        i10 = f96106e;
                    } else if (Z == 78) {
                        this.f96107a = c.W(aVar2);
                        i11 = this.f96109c;
                        i10 = f96105d;
                    } else {
                        throw new IOException("Invalid tag, not an Iso7816CertificateStructure :" + aVar2.Z());
                    }
                    this.f96109c = i11 | i10;
                } else {
                    throw new IOException("Invalid Object, not an Iso7816CertificateStructure");
                }
            }
        } else {
            throw new IOException("not a CARDHOLDER_CERTIFICATE :" + aVar.Z());
        }
    }

    public f J() throws IOException {
        return this.f96107a.V();
    }

    public c K() {
        return this.f96107a;
    }

    public int L() {
        return this.f96107a.T();
    }

    public k Q() throws IOException {
        return this.f96107a.J();
    }

    public k S() throws IOException {
        return this.f96107a.K();
    }

    public y T() throws IOException {
        return this.f96107a.L().L();
    }

    public j V() throws IOException {
        return new j(this.f96107a.L().J() & 31);
    }

    public int W() throws IOException {
        return this.f96107a.L().J() & 192;
    }

    public e X() throws IOException {
        return this.f96107a.Q();
    }

    public int Z() throws IOException {
        return this.f96107a.L().J();
    }

    public byte[] a0() {
        return org.bouncycastle.util.a.p(this.f96108b);
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96107a);
        try {
            iVar.a(new s1(false, 55, new f2(this.f96108b)));
            return new s1(33, iVar);
        } catch (IOException unused) {
            throw new IllegalStateException("unable to convert signature!");
        }
    }
}
