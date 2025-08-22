package org.bouncycastle.pkcs;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.a;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.h;

public class b {

    /* renamed from: b  reason: collision with root package name */
    private static a[] f101158b = new a[0];

    /* renamed from: a  reason: collision with root package name */
    private e f101159a;

    public b(e eVar) {
        if (eVar != null) {
            this.f101159a = eVar;
            return;
        }
        throw new NullPointerException("certificationRequest cannot be null");
    }

    public b(byte[] bArr) throws IOException {
        this(j(bArr));
    }

    private static e j(byte[] bArr) throws IOException {
        try {
            e K = e.K(c0.V(bArr));
            if (K != null) {
                return K;
            }
            throw new PKCSIOException("empty data passed to constructor");
        } catch (ClassCastException e10) {
            throw new PKCSIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new PKCSIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public a[] a() {
        h0 J = this.f101159a.J().J();
        if (J == null) {
            return f101158b;
        }
        a[] aVarArr = new a[J.size()];
        for (int i10 = 0; i10 != J.size(); i10++) {
            aVarArr[i10] = a.Q(J.b0(i10));
        }
        return aVarArr;
    }

    public a[] b(y yVar) {
        h0 J = this.f101159a.J().J();
        if (J == null) {
            return f101158b;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != J.size(); i10++) {
            a Q = a.Q(J.b0(i10));
            if (Q.J().T(yVar)) {
                arrayList.add(Q);
            }
        }
        return arrayList.size() == 0 ? f101158b : (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public byte[] c() throws IOException {
        return this.f101159a.getEncoded();
    }

    public z d() {
        a[] a10 = a();
        for (int i10 = 0; i10 != a10.length; i10++) {
            a aVar = a10[i10];
            if (aVar.J() == s.f96820j6) {
                a0 a0Var = new a0();
                Enumeration d02 = f0.a0(aVar.K().b0(0)).d0();
                while (d02.hasMoreElements()) {
                    f0 a02 = f0.a0(d02.nextElement());
                    boolean z10 = a02.size() == 3 && f.a0(a02.c0(1)).d0();
                    if (a02.size() == 2) {
                        a0Var.b(y.e0(a02.c0(0)), false, org.bouncycastle.asn1.z.Z(a02.c0(1)).b0());
                    } else if (a02.size() == 3) {
                        a0Var.b(y.e0(a02.c0(0)), z10, org.bouncycastle.asn1.z.Z(a02.c0(2)).b0());
                    } else {
                        throw new IllegalArgumentException("incorrect sequence size of Extension get " + a02.size() + " expected 2 or three");
                    }
                }
                return a0Var.e();
            }
        }
        return null;
    }

    public byte[] e() {
        return this.f101159a.L().d0();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return k().equals(((b) obj).k());
    }

    public org.bouncycastle.asn1.x509.b f() {
        return this.f101159a.Q();
    }

    public d g() {
        return d.L(this.f101159a.J().L());
    }

    public c1 h() {
        return this.f101159a.J().Q();
    }

    public int hashCode() {
        return k().hashCode();
    }

    public boolean i(h hVar) throws PKCSException {
        org.bouncycastle.asn1.pkcs.f J = this.f101159a.J();
        try {
            g a10 = hVar.a(this.f101159a.Q());
            OutputStream outputStream = a10.getOutputStream();
            outputStream.write(J.G(j.f96487a));
            outputStream.close();
            return a10.verify(e());
        } catch (Exception e10) {
            throw new PKCSException("unable to process signature: " + e10.getMessage(), e10);
        }
    }

    public e k() {
        return this.f101159a;
    }
}
