package org.bouncycastle.pkcs.bc;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.engines.o0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.generators.h0;
import org.bouncycastle.crypto.io.f;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.modes.c;
import org.bouncycastle.crypto.paddings.d;
import org.bouncycastle.crypto.paddings.e;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;
import org.bouncycastle.util.j;

class g {

    /* renamed from: a  reason: collision with root package name */
    private static Map f101182a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Set f101183b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private static Set f101184c = new HashSet();

    static class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.y f101185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f101186b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f101187c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ char[] f101188d;

        a(org.bouncycastle.asn1.y yVar, r rVar, k kVar, char[] cArr) {
            this.f101185a = yVar;
            this.f101186b = rVar;
            this.f101187c = kVar;
            this.f101188d = cArr;
        }

        public b a() {
            return new b(this.f101185a, this.f101186b);
        }

        public q getKey() {
            return new q(a(), c0.a(this.f101188d));
        }

        public byte[] getMac() {
            byte[] bArr = new byte[this.f101187c.c()];
            this.f101187c.doFinal(bArr, 0);
            return bArr;
        }

        public OutputStream getOutputStream() {
            return new f(this.f101187c);
        }
    }

    static {
        Map map = f101182a;
        org.bouncycastle.asn1.y yVar = s.N7;
        map.put(yVar, j.g(128));
        Map map2 = f101182a;
        org.bouncycastle.asn1.y yVar2 = s.O7;
        map2.put(yVar2, j.g(40));
        Map map3 = f101182a;
        org.bouncycastle.asn1.y yVar3 = s.Q7;
        map3.put(yVar3, j.g(192));
        Map map4 = f101182a;
        org.bouncycastle.asn1.y yVar4 = s.R7;
        map4.put(yVar4, j.g(128));
        f101182a.put(s.T7, j.g(128));
        f101182a.put(s.U7, j.g(40));
        f101183b.add(yVar);
        f101183b.add(yVar2);
        f101184c.add(yVar4);
        f101184c.add(yVar3);
    }

    g() {
    }

    static org.bouncycastle.crypto.k a(org.bouncycastle.asn1.y yVar, v vVar, int i10, r rVar, char[] cArr) {
        h0 h0Var = new h0(vVar);
        h0Var.j(c0.a(cArr), rVar.J(), rVar.L().intValue());
        if (e(yVar)) {
            return h0Var.e(d(yVar));
        }
        org.bouncycastle.crypto.k f10 = h0Var.f(d(yVar), i10 * 8);
        if (f(yVar)) {
            org.bouncycastle.crypto.params.k.c(((n1) ((v1) f10).b()).a());
        }
        return f10;
    }

    static y b(org.bouncycastle.asn1.y yVar, v vVar, r rVar, char[] cArr) {
        h0 h0Var = new h0(vVar);
        h0Var.j(c0.a(cArr), rVar.J(), rVar.L().intValue());
        k kVar = new k(vVar);
        kVar.a((n1) h0Var.d(vVar.e() * 8));
        return new a(yVar, rVar, kVar, cArr);
    }

    static e c(org.bouncycastle.asn1.y yVar) {
        org.bouncycastle.crypto.f fVar;
        if (yVar.T(s.Q7) || yVar.T(s.R7)) {
            fVar = new t();
        } else if (yVar.T(s.T7) || yVar.T(s.U7)) {
            fVar = new o0();
        } else {
            throw new IllegalStateException("unknown algorithm");
        }
        return new e(new c(fVar), new d());
    }

    static int d(org.bouncycastle.asn1.y yVar) {
        return ((Integer) f101182a.get(yVar)).intValue();
    }

    static boolean e(org.bouncycastle.asn1.y yVar) {
        return f101183b.contains(yVar);
    }

    static boolean f(org.bouncycastle.asn1.y yVar) {
        return f101184c.contains(yVar);
    }
}
