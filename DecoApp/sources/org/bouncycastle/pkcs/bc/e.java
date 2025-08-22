package org.bouncycastle.pkcs.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.s;
import org.bouncycastle.operator.t;

public class e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public v f101168a;

    class a implements t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ char[] f101169a;

        /* renamed from: org.bouncycastle.pkcs.bc.e$a$a  reason: collision with other inner class name */
        class C0684a implements s {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f101171a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ org.bouncycastle.crypto.paddings.e f101172b;

            C0684a(b bVar, org.bouncycastle.crypto.paddings.e eVar) {
                this.f101171a = bVar;
                this.f101172b = eVar;
            }

            public b a() {
                return this.f101171a;
            }

            public InputStream b(InputStream inputStream) {
                return new org.bouncycastle.crypto.io.a(inputStream, (h) this.f101172b);
            }

            public q c() {
                return new q(c0.a(a.this.f101169a));
            }
        }

        a(char[] cArr) {
            this.f101169a = cArr;
        }

        public s a(b bVar) {
            org.bouncycastle.crypto.paddings.e c10 = g.c(bVar.J());
            c10.f(false, g.a(bVar.J(), e.this.f101168a, c10.b(), r.K(bVar.Q()), this.f101169a));
            return new C0684a(bVar, c10);
        }
    }

    public e() {
        this(new org.bouncycastle.crypto.digests.c0());
    }

    public e(v vVar) {
        this.f101168a = vVar;
    }

    public t b(char[] cArr) {
        return new a(cArr);
    }
}
