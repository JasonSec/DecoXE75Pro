package org.bouncycastle.cert.crmf;

import gn.a;
import gn.b;
import gn.e;
import gn.i;
import gn.o;
import gn.s;
import gn.u;
import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.CertIOException;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.g;

public class c implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f97839c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97840d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97841e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97842f = 3;

    /* renamed from: a  reason: collision with root package name */
    private final e f97843a;

    /* renamed from: b  reason: collision with root package name */
    private final i f97844b;

    public c(e eVar) {
        this.f97843a = eVar;
        this.f97844b = eVar.K().L();
    }

    public c(byte[] bArr) throws IOException {
        this(k(bArr));
    }

    private a a(y yVar) {
        i iVar = this.f97844b;
        if (iVar == null) {
            return null;
        }
        a[] K = iVar.K();
        for (int i10 = 0; i10 != K.length; i10++) {
            if (K[i10].K().T(yVar)) {
                return K[i10];
            }
        }
        return null;
    }

    private static e k(byte[] bArr) throws IOException {
        try {
            return e.L(c0.V(bArr));
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    private boolean m(h hVar, s sVar) throws CRMFException {
        try {
            org.bouncycastle.operator.g a10 = hVar.a(sVar.J());
            b.b(sVar.Q() != null ? sVar.Q() : this.f97843a.K(), a10.getOutputStream());
            return a10.verify(sVar.S().d0());
        } catch (OperatorCreationException e10) {
            throw new CRMFException("unable to create verifier: " + e10.getMessage(), e10);
        }
    }

    public gn.g b() {
        return this.f97843a.K().K();
    }

    public e c(y yVar) {
        a a10 = a(yVar);
        if (a10 == null) {
            return null;
        }
        if (a10.K().T(b.f87676g)) {
            return new i(o.J(a10.L()));
        }
        if (a10.K().T(b.f87673d)) {
            return new p(r0.Z(a10.L()));
        }
        if (a10.K().T(b.f87674e)) {
            return new a(r0.Z(a10.L()));
        }
        return null;
    }

    public int d() {
        return this.f97843a.T().L();
    }

    public boolean e(y yVar) {
        return a(yVar) != null;
    }

    public boolean f() {
        return this.f97844b != null;
    }

    public boolean g() {
        return this.f97843a.T() != null;
    }

    public byte[] getEncoded() throws IOException {
        return this.f97843a.getEncoded();
    }

    public boolean h() {
        u T = this.f97843a.T();
        return T.L() == 1 && s.K(T.K()).Q().L() != null;
    }

    public boolean i(h hVar) throws CRMFException, IllegalStateException {
        u T = this.f97843a.T();
        if (T.L() == 1) {
            s K = s.K(T.K());
            if (K.Q() == null || K.Q().L() == null) {
                return m(hVar, K);
            }
            throw new IllegalStateException("verification requires password check");
        }
        throw new IllegalStateException("not Signing Key type of proof of possession");
    }

    public boolean j(h hVar, k kVar, char[] cArr) throws CRMFException, IllegalStateException {
        u T = this.f97843a.T();
        if (T.L() == 1) {
            s K = s.K(T.K());
            if (K.Q() == null || K.Q().Q() != null) {
                throw new IllegalStateException("no PKMAC present in proof of possession");
            }
            if (new m(kVar).a(K.Q().L(), cArr, b().S())) {
                return m(hVar, K);
            }
            return false;
        }
        throw new IllegalStateException("not Signing Key type of proof of possession");
    }

    public e l() {
        return this.f97843a;
    }
}
