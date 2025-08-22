package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.x;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.a0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class g {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f67713a = Strings.i("openssh-key-v1\u0000");

    private g() {
    }

    private static boolean a(f0 f0Var) {
        for (int i10 = 0; i10 < f0Var.size(); i10++) {
            if (!(f0Var.c0(i10) instanceof t)) {
                return false;
            }
        }
        return true;
    }

    public static byte[] b(c cVar) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("param is null");
        } else if (cVar instanceof f2) {
            return m.a(cVar).Y().o().getEncoded();
        } else {
            if (cVar instanceof l0) {
                return m.a(cVar).Y().o().getEncoded();
            }
            if (cVar instanceof a0) {
                a0 a0Var = (a0) cVar;
                z f10 = a0Var.f();
                i iVar = new i();
                iVar.a(new t(0));
                iVar.a(new t(f10.b()));
                iVar.a(new t(f10.c()));
                iVar.a(new t(f10.a()));
                iVar.a(new t(f10.a().modPow(a0Var.g(), f10.b())));
                iVar.a(new t(a0Var.g()));
                try {
                    return new j2(iVar).getEncoded();
                } catch (Exception e10) {
                    throw new IllegalStateException("unable to encode DSAPrivateKeyParameters " + e10.getMessage());
                }
            } else if (cVar instanceof o0) {
                o0 o0Var = (o0) cVar;
                p0 g10 = o0Var.g();
                p pVar = new p();
                pVar.g(f67713a);
                pVar.h("none");
                pVar.h("none");
                pVar.h("");
                pVar.d(1);
                pVar.f(h.a(g10));
                p pVar2 = new p();
                int nextInt = n.f().nextInt();
                pVar2.d(nextInt);
                pVar2.d(nextInt);
                pVar2.h("ssh-ed25519");
                byte[] encoded = g10.getEncoded();
                pVar2.f(encoded);
                pVar2.f(a.B(o0Var.getEncoded(), encoded));
                pVar2.h("");
                pVar.f(pVar2.b());
                return pVar.a();
            } else {
                throw new IllegalArgumentException("unable to convert " + cVar.getClass().getName() + " to openssh private key");
            }
        }
    }

    public static c c(byte[] bArr) {
        c cVar = null;
        if (bArr[0] == 48) {
            f0 a02 = f0.a0(bArr);
            if (a02.size() == 6) {
                if (a(a02) && ((t) a02.c0(0)).b0().equals(b.f102378a)) {
                    cVar = new a0(((t) a02.c0(5)).b0(), new z(((t) a02.c0(1)).b0(), ((t) a02.c0(2)).b0(), ((t) a02.c0(3)).b0()));
                }
            } else if (a02.size() == 9) {
                if (a(a02) && ((t) a02.c0(0)).b0().equals(b.f102378a)) {
                    x Q = x.Q(a02);
                    cVar = new f2(Q.T(), Q.Y(), Q.X(), Q.V(), Q.W(), Q.K(), Q.L(), Q.J());
                }
            } else if (a02.size() == 4 && (a02.c0(3) instanceof n0) && (a02.c0(2) instanceof n0)) {
                org.bouncycastle.asn1.sec.a J = org.bouncycastle.asn1.sec.a.J(a02);
                y e02 = y.e0(J.S());
                cVar = new l0(J.K(), new k0(e02, e.c(e02)));
            }
        } else {
            o oVar = new o(f67713a, bArr);
            if ("none".equals(oVar.g())) {
                oVar.i();
                oVar.i();
                if (oVar.h() == 1) {
                    h.c(oVar.d());
                    byte[] e10 = oVar.e();
                    if (!oVar.b()) {
                        o oVar2 = new o(e10);
                        if (oVar2.h() == oVar2.h()) {
                            String g10 = oVar2.g();
                            if ("ssh-ed25519".equals(g10)) {
                                oVar2.d();
                                byte[] d10 = oVar2.d();
                                if (d10.length == 64) {
                                    cVar = new o0(d10, 0);
                                } else {
                                    throw new IllegalStateException("private key value of wrong length");
                                }
                            } else if (g10.startsWith("ecdsa")) {
                                y b10 = SSHNamedCurves.b(Strings.c(oVar2.d()));
                                if (b10 != null) {
                                    l c10 = org.bouncycastle.asn1.nist.c.c(b10);
                                    if (c10 != null) {
                                        oVar2.d();
                                        cVar = new l0(new BigInteger(1, oVar2.d()), new k0(b10, c10));
                                    } else {
                                        throw new IllegalStateException("Curve not found for: " + b10);
                                    }
                                } else {
                                    throw new IllegalStateException("OID not found for: " + g10);
                                }
                            }
                            oVar2.i();
                            if (oVar2.b()) {
                                throw new IllegalArgumentException("private key block has trailing data");
                            }
                        } else {
                            throw new IllegalStateException("private key check values are not the same");
                        }
                    } else {
                        throw new IllegalArgumentException("decoded key has trailing data");
                    }
                } else {
                    throw new IllegalStateException("multiple keys not supported");
                }
            } else {
                throw new IllegalStateException("encrypted keys not supported");
            }
        }
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalArgumentException("unable to parse key");
    }
}
