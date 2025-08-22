package org.bouncycastle.cms;

import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;

public interface q1 extends u1 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f22163a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f22164b = 1;

    public static final class a {

        /* renamed from: c  reason: collision with root package name */
        public static final a f22165c;

        /* renamed from: d  reason: collision with root package name */
        public static final a f22166d;

        /* renamed from: e  reason: collision with root package name */
        public static final a f22167e;

        /* renamed from: f  reason: collision with root package name */
        public static final a f22168f;

        /* renamed from: g  reason: collision with root package name */
        public static final a f22169g;

        /* renamed from: a  reason: collision with root package name */
        private final String f22170a;

        /* renamed from: b  reason: collision with root package name */
        final b f22171b;

        static {
            y yVar = s.J5;
            d2 d2Var = d2.f96091b;
            f22165c = new a("HMacSHA1", new b(yVar, d2Var));
            f22166d = new a("HMacSHA224", new b(s.K5, d2Var));
            f22167e = new a("HMacSHA256", new b(s.L5, d2Var));
            f22168f = new a("HMacSHA384", new b(s.N5, d2Var));
            f22169g = new a("HMacSHA512", new b(s.O5, d2Var));
        }

        private a(String str, b bVar) {
            this.f22170a = str;
            this.f22171b = bVar;
        }

        public b a() {
            return this.f22171b;
        }

        public String b() {
            return this.f22170a;
        }
    }

    z1 b(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException;

    byte[] c(int i10, b bVar, int i11) throws CMSException;

    int e();

    char[] getPassword();
}
