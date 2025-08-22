package com.tplink.tpble;

import io.reactivex.schedulers.b;
import io.reactivex.z;

public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private k f58124a;

    /* renamed from: b  reason: collision with root package name */
    private b f58125b;

    /* renamed from: c  reason: collision with root package name */
    private h f58126c;

    public d(k kVar, b bVar) {
        this.f58124a = kVar;
        this.f58125b = bVar;
    }

    public void a(i iVar, EnumBLEStatus enumBLEStatus) {
        b bVar = this.f58125b;
        if (bVar != null) {
            bVar.a(iVar, enumBLEStatus);
        }
    }

    public void b() {
        this.f58124a = null;
        h hVar = this.f58126c;
        if (hVar != null) {
            hVar.A();
            this.f58126c = null;
        }
    }

    public void c() {
        if (this.f58125b != null) {
            this.f58125b = null;
        }
    }

    public z<i> d() {
        h hVar = new h(this.f58124a, this);
        this.f58126c = hVar;
        return z.just(hVar).flatMap(new c()).observeOn(b.d());
    }

    public void e() {
        h hVar = this.f58126c;
        if (hVar != null) {
            hVar.I();
        }
    }

    public void f(byte[] bArr) {
        b bVar = this.f58125b;
        if (bVar != null) {
            bVar.f(bArr);
        }
    }

    public z<i> g(byte[] bArr) {
        i iVar;
        h hVar = this.f58126c;
        if (hVar != null) {
            hVar.M(bArr);
            iVar = new i(0);
        } else {
            iVar = new i(14);
        }
        return z.just(iVar);
    }
}
