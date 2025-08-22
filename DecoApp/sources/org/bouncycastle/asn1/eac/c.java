package org.bouncycastle.asn1.eac;

import java.io.IOException;
import org.bouncycastle.asn1.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.w;

public class c extends w {

    /* renamed from: j  reason: collision with root package name */
    private static final int f96116j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f96117k = 2;

    /* renamed from: l  reason: collision with root package name */
    private static final int f96118l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f96119m = 8;

    /* renamed from: n  reason: collision with root package name */
    private static final int f96120n = 16;

    /* renamed from: o  reason: collision with root package name */
    private static final int f96121o = 32;

    /* renamed from: p  reason: collision with root package name */
    private static final int f96122p = 64;

    /* renamed from: q  reason: collision with root package name */
    public static final int f96123q = 127;

    /* renamed from: r  reason: collision with root package name */
    public static final int f96124r = 13;

    /* renamed from: a  reason: collision with root package name */
    s f96125a;

    /* renamed from: b  reason: collision with root package name */
    private a f96126b;

    /* renamed from: c  reason: collision with root package name */
    private a f96127c;

    /* renamed from: d  reason: collision with root package name */
    private l f96128d;

    /* renamed from: e  reason: collision with root package name */
    private a f96129e;

    /* renamed from: f  reason: collision with root package name */
    private d f96130f;

    /* renamed from: g  reason: collision with root package name */
    private a f96131g;

    /* renamed from: h  reason: collision with root package name */
    private a f96132h;

    /* renamed from: i  reason: collision with root package name */
    private int f96133i = 0;

    private c(a aVar) throws IOException {
        g0(aVar);
    }

    public c(a aVar, f fVar, l lVar, e eVar, d dVar, k kVar, k kVar2) {
        e0(aVar);
        f0(new s1(2, fVar.b()));
        h0(lVar);
        d0(new s1(32, eVar.b()));
        c0(dVar);
        try {
            a0(new s1(false, 37, new f2(kVar.c())));
            b0(new s1(false, 36, new f2(kVar2.c())));
        } catch (IOException e10) {
            throw new IllegalArgumentException("unable to encode dates: " + e10.getMessage());
        }
    }

    public static c W(Object obj) throws IOException {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(a.c0(obj));
        }
        return null;
    }

    private c0 Y() throws IOException {
        i iVar = new i(7);
        iVar.a(this.f96126b);
        iVar.a(this.f96127c);
        iVar.a(new s1(false, 73, this.f96128d));
        iVar.a(this.f96129e);
        iVar.a(this.f96130f);
        iVar.a(this.f96131g);
        iVar.a(this.f96132h);
        return new s1(78, iVar);
    }

    private c0 Z() throws IOException {
        i iVar = new i(3);
        iVar.a(this.f96126b);
        iVar.a(new s1(false, 73, this.f96128d));
        iVar.a(this.f96129e);
        return new s1(78, iVar);
    }

    private void a0(a aVar) throws IllegalArgumentException {
        if (aVar.Z() == 37) {
            this.f96131g = aVar;
            this.f96133i |= 32;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.APPLICATION_EFFECTIVE_DATE tag :" + h.b(aVar));
    }

    private void b0(a aVar) throws IllegalArgumentException {
        if (aVar.Z() == 36) {
            this.f96132h = aVar;
            this.f96133i |= 64;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.APPLICATION_EXPIRATION_DATE tag");
    }

    private void c0(d dVar) {
        this.f96130f = dVar;
        this.f96133i |= 16;
    }

    private void d0(a aVar) throws IllegalArgumentException {
        if (aVar.Z() == 32) {
            this.f96129e = aVar;
            this.f96133i |= 8;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.CARDHOLDER_NAME tag");
    }

    private void e0(a aVar) throws IllegalArgumentException {
        if (aVar.Z() == 41) {
            this.f96126b = aVar;
            this.f96133i |= 1;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.INTERCHANGE_PROFILE tag :" + h.b(aVar));
    }

    private void f0(a aVar) throws IllegalArgumentException {
        if (aVar.Z() == 2) {
            this.f96127c = aVar;
            this.f96133i |= 2;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.ISSUER_IDENTIFICATION_NUMBER tag");
    }

    private void g0(a aVar) throws IOException {
        if (aVar.Z() == 78) {
            s sVar = new s(aVar.a0());
            while (true) {
                c0 r10 = sVar.r();
                if (r10 == null) {
                    sVar.close();
                    return;
                } else if (r10 instanceof a) {
                    a aVar2 = (a) r10;
                    int Z = aVar2.Z();
                    if (Z == 2) {
                        f0(aVar2);
                    } else if (Z == 32) {
                        d0(aVar2);
                    } else if (Z == 41) {
                        e0(aVar2);
                    } else if (Z == 73) {
                        h0(l.J(aVar2.e0(16)));
                    } else if (Z == 76) {
                        c0(new d(aVar2));
                    } else if (Z == 36) {
                        b0(aVar2);
                    } else if (Z == 37) {
                        a0(aVar2);
                    } else {
                        this.f96133i = 0;
                        throw new IOException("Not a valid iso7816 ASN1ApplicationSpecific tag " + aVar2.Z());
                    }
                } else {
                    throw new IOException("Not a valid iso7816 content : not a ASN1ApplicationSpecific Object :" + h.b(aVar) + r10.getClass());
                }
            }
        } else {
            throw new IOException("Bad tag : not an iso7816 CERTIFICATE_CONTENT_TEMPLATE");
        }
    }

    private void h0(l lVar) {
        this.f96128d = l.J(lVar);
        this.f96133i |= 4;
    }

    public k J() {
        if ((this.f96133i & 32) == 32) {
            return new k(this.f96131g.a0());
        }
        return null;
    }

    public k K() throws IOException {
        if ((this.f96133i & 64) == 64) {
            return new k(this.f96132h.a0());
        }
        throw new IOException("certificate Expiration Date not set");
    }

    public d L() throws IOException {
        if ((this.f96133i & 16) == 16) {
            return this.f96130f;
        }
        throw new IOException("Certificate Holder Authorisation not set");
    }

    public e Q() {
        return new e(this.f96129e.a0());
    }

    public a S() {
        return this.f96126b;
    }

    public int T() {
        return this.f96133i;
    }

    public f V() throws IOException {
        if ((this.f96133i & 2) == 2) {
            return new f(this.f96127c.a0());
        }
        throw new IOException("Certification authority reference not set");
    }

    public l X() {
        return this.f96128d;
    }

    public c0 o() {
        try {
            int i10 = this.f96133i;
            if (i10 == 127) {
                return Y();
            }
            if (i10 == 13) {
                return Z();
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }
}
