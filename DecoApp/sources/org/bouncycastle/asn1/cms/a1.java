package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;

public class a1 {

    /* renamed from: a  reason: collision with root package name */
    private t f95850a;

    /* renamed from: b  reason: collision with root package name */
    private r f95851b;

    /* renamed from: c  reason: collision with root package name */
    private e0 f95852c;

    /* renamed from: d  reason: collision with root package name */
    private a0 f95853d;

    /* renamed from: e  reason: collision with root package name */
    private v f95854e;

    /* renamed from: f  reason: collision with root package name */
    private g0 f95855f;

    private a1(g0 g0Var) throws IOException {
        this.f95855f = g0Var;
        this.f95850a = t.Z(g0Var.readObject());
        h readObject = g0Var.readObject();
        if (readObject instanceof r) {
            this.f95851b = r.Z(readObject);
            readObject = g0Var.readObject();
        }
        if ((readObject instanceof e0) || (readObject instanceof g0)) {
            this.f95852c = e0.L(readObject.o());
            readObject = g0Var.readObject();
        }
        if (readObject instanceof a0) {
            this.f95853d = (a0) readObject;
        }
    }

    public static a1 d(Object obj) throws IOException {
        if (obj instanceof f0) {
            return new a1(((f0) obj).e0());
        }
        if (obj instanceof g0) {
            return new a1((g0) obj);
        }
        return null;
    }

    public a0 a() {
        return this.f95853d;
    }

    public c2 b() {
        r rVar = this.f95851b;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f95851b.getString(), false);
    }

    public r c() {
        return this.f95851b;
    }

    public e0 e() {
        return this.f95852c;
    }

    public v f() throws IOException {
        if (this.f95854e == null) {
            this.f95854e = v.K(this.f95855f.readObject().o());
        }
        return this.f95854e;
    }

    public int g() {
        return this.f95850a.c0().intValue();
    }
}
