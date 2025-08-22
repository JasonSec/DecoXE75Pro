package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.b0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.z;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f67714a = "ssh-rsa";

    /* renamed from: b  reason: collision with root package name */
    private static final String f67715b = "ecdsa";

    /* renamed from: c  reason: collision with root package name */
    private static final String f67716c = "ssh-ed25519";

    /* renamed from: d  reason: collision with root package name */
    private static final String f67717d = "ssh-dss";

    private h() {
    }

    public static byte[] a(c cVar) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("cipherParameters was null.");
        } else if (cVar instanceof e2) {
            if (!cVar.e()) {
                e2 e2Var = (e2) cVar;
                p pVar = new p();
                pVar.h(f67714a);
                pVar.e(e2Var.f());
                pVar.e(e2Var.g());
                return pVar.a();
            }
            throw new IllegalArgumentException("RSAKeyParamaters was for encryption");
        } else if (cVar instanceof m0) {
            p pVar2 = new p();
            m0 m0Var = (m0) cVar;
            String d10 = SSHNamedCurves.d(m0Var.f());
            if (d10 != null) {
                pVar2.h("ecdsa-sha2-" + d10);
                pVar2.h(d10);
                pVar2.f(m0Var.g().l(false));
                return pVar2.a();
            }
            throw new IllegalArgumentException("unable to derive ssh curve name for " + m0Var.f().a().getClass().getName());
        } else if (cVar instanceof b0) {
            b0 b0Var = (b0) cVar;
            z f10 = b0Var.f();
            p pVar3 = new p();
            pVar3.h(f67717d);
            pVar3.e(f10.b());
            pVar3.e(f10.c());
            pVar3.e(f10.a());
            pVar3.e(b0Var.g());
            return pVar3.a();
        } else if (cVar instanceof p0) {
            p pVar4 = new p();
            pVar4.h(f67716c);
            pVar4.f(((p0) cVar).getEncoded());
            return pVar4.a();
        } else {
            throw new IllegalArgumentException("unable to convert " + cVar.getClass().getName() + " to private key");
        }
    }

    public static c b(o oVar) {
        c cVar;
        c m0Var;
        String g10 = oVar.g();
        if (f67714a.equals(g10)) {
            cVar = new e2(false, oVar.c(), oVar.c());
        } else {
            if (f67717d.equals(g10)) {
                m0Var = new b0(oVar.c(), new z(oVar.c(), oVar.c(), oVar.c()));
            } else if (g10.startsWith(f67715b)) {
                String g11 = oVar.g();
                y b10 = SSHNamedCurves.b(g11);
                l g12 = SSHNamedCurves.g(b10);
                if (g12 != null) {
                    m0Var = new m0(g12.K().k(oVar.d()), new k0(b10, g12));
                } else {
                    throw new IllegalStateException("unable to find curve for " + g10 + " using curve name " + g11);
                }
            } else if (f67716c.equals(g10)) {
                byte[] d10 = oVar.d();
                if (d10.length == 32) {
                    cVar = new p0(d10, 0);
                } else {
                    throw new IllegalStateException("public key value of wrong length");
                }
            } else {
                cVar = null;
            }
            cVar = m0Var;
        }
        if (cVar == null) {
            throw new IllegalArgumentException("unable to parse key");
        } else if (!oVar.b()) {
            return cVar;
        } else {
            throw new IllegalArgumentException("decoded key has trailing data");
        }
    }

    public static c c(byte[] bArr) {
        return b(new o(bArr));
    }
}
