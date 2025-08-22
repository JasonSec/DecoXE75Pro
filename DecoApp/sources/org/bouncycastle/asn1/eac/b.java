package org.bouncycastle.asn1.eac;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: e  reason: collision with root package name */
    private static final int f96110e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f96111f = 2;

    /* renamed from: a  reason: collision with root package name */
    private final a f96112a;

    /* renamed from: b  reason: collision with root package name */
    private c f96113b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f96114c = null;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f96115d = null;

    private b(a aVar) throws IOException {
        this.f96112a = aVar;
        if (!aVar.h0() || aVar.Z() != 7) {
            V(aVar);
            return;
        }
        f0 a02 = f0.a0(aVar.e0(16));
        V(a.c0(a02.c0(0)));
        this.f96115d = a.c0(a02.c0(a02.size() - 1)).a0();
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return new b(a.c0(obj));
        } catch (IOException e10) {
            throw new ASN1ParsingException("unable to parse data: " + e10.getMessage(), e10);
        }
    }

    private void V(a aVar) throws IOException {
        if (aVar.Z() == 33) {
            Enumeration d02 = f0.a0(aVar.e0(16)).d0();
            boolean z10 = false;
            while (d02.hasMoreElements()) {
                a c02 = a.c0(d02.nextElement());
                int Z = c02.Z();
                if (Z == 55) {
                    this.f96114c = c02.a0();
                    z10 |= true;
                } else if (Z == 78) {
                    this.f96113b = c.W(c02);
                    z10 |= true;
                } else {
                    throw new IOException("Invalid tag, not an CV Certificate Request element:" + c02.Z());
                }
            }
            if (!z10 || !true) {
                throw new IOException("Invalid CARDHOLDER_CERTIFICATE in request:" + aVar.Z());
            }
            return;
        }
        throw new IOException("not a CARDHOLDER_CERTIFICATE in request:" + aVar.Z());
    }

    public c J() {
        return this.f96113b;
    }

    public byte[] K() {
        return org.bouncycastle.util.a.p(this.f96114c);
    }

    public byte[] Q() {
        return org.bouncycastle.util.a.p(this.f96115d);
    }

    public l S() {
        return this.f96113b.X();
    }

    public boolean T() {
        return this.f96115d != null;
    }

    public c0 o() {
        a aVar = this.f96112a;
        if (aVar != null) {
            return aVar;
        }
        i iVar = new i(2);
        iVar.a(this.f96113b);
        try {
            iVar.a(new s1(false, 55, new f2(this.f96114c)));
            return new s1(33, iVar);
        } catch (IOException unused) {
            throw new IllegalStateException("unable to convert signature!");
        }
    }
}
