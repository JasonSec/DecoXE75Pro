package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;

public class c implements d {

    /* renamed from: n  reason: collision with root package name */
    public static final String f101531n = "1.3.6.1.4.1.8301.3.1.3.4.2";

    /* renamed from: g  reason: collision with root package name */
    private b f101532g;

    /* renamed from: h  reason: collision with root package name */
    private int f101533h;

    /* renamed from: i  reason: collision with root package name */
    private int f101534i;

    /* renamed from: j  reason: collision with root package name */
    private int f101535j;

    /* renamed from: k  reason: collision with root package name */
    private int f101536k;

    /* renamed from: l  reason: collision with root package name */
    private SecureRandom f101537l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f101538m = false;

    private void c() {
        a(new b((SecureRandom) null, new e()));
    }

    public void a(y yVar) {
        this.f101532g = (b) yVar;
        this.f101537l = yVar.a();
        this.f101533h = this.f101532g.c().b();
        this.f101534i = this.f101532g.c().c();
        this.f101535j = this.f101532g.c().d();
        this.f101536k = this.f101532g.c().a();
        this.f101538m = true;
    }

    public org.bouncycastle.crypto.c b() {
        if (!this.f101538m) {
            c();
        }
        h hVar = new h(this.f101533h, this.f101536k);
        org.bouncycastle.pqc.math.linearalgebra.y yVar = new org.bouncycastle.pqc.math.linearalgebra.y(hVar, this.f101535j, 'I', this.f101537l);
        s.a a10 = s.a(s.b(hVar, yVar), this.f101537l);
        e c10 = a10.c();
        x b10 = a10.b();
        e eVar = (e) c10.p();
        return new org.bouncycastle.crypto.c((org.bouncycastle.crypto.params.c) new h(this.f101534i, this.f101535j, eVar, this.f101532g.c().e()), (org.bouncycastle.crypto.params.c) new g(this.f101534i, eVar.d(), hVar, yVar, b10, this.f101532g.c().e()));
    }
}
