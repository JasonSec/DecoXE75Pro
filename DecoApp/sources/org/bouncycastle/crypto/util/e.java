package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.z;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final j2 f67706a;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final org.bouncycastle.asn1.x509.b f67707a;

        /* renamed from: b  reason: collision with root package name */
        private final z f67708b;

        /* renamed from: c  reason: collision with root package name */
        private final z f67709c;

        /* renamed from: d  reason: collision with root package name */
        private n0 f67710d;

        /* renamed from: e  reason: collision with root package name */
        private n0 f67711e;

        public b(org.bouncycastle.asn1.x509.b bVar, byte[] bArr, byte[] bArr2) {
            this.f67707a = bVar;
            this.f67708b = DerUtil.a(bArr);
            this.f67709c = DerUtil.a(bArr2);
        }

        public e a() {
            i iVar = new i();
            iVar.a(this.f67707a);
            iVar.a(this.f67708b);
            iVar.a(this.f67709c);
            n0 n0Var = this.f67710d;
            if (n0Var != null) {
                iVar.a(n0Var);
            }
            n0 n0Var2 = this.f67711e;
            if (n0Var2 != null) {
                iVar.a(n0Var2);
            }
            return new e(new j2(iVar));
        }

        public b b(byte[] bArr) {
            this.f67711e = new n2(false, 1, (h) DerUtil.a(bArr));
            return this;
        }

        public b c(byte[] bArr) {
            this.f67710d = new n2(false, 0, (h) DerUtil.a(bArr));
            return this;
        }
    }

    private e(j2 j2Var) {
        this.f67706a = j2Var;
    }

    public byte[] a() throws IOException {
        return this.f67706a.getEncoded();
    }
}
