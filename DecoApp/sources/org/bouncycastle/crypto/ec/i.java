package org.bouncycastle.crypto.ec;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.math.ec.i f34641a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.math.ec.i f34642b;

    public i(org.bouncycastle.math.ec.i iVar, org.bouncycastle.math.ec.i iVar2) {
        this.f34641a = iVar;
        this.f34642b = iVar2;
    }

    public boolean a(i iVar) {
        return iVar.b().e(b()) && iVar.c().e(c());
    }

    public org.bouncycastle.math.ec.i b() {
        return this.f34641a;
    }

    public org.bouncycastle.math.ec.i c() {
        return this.f34642b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return a((i) obj);
        }
        return false;
    }

    public int hashCode() {
        return this.f34641a.hashCode() + (this.f34642b.hashCode() * 37);
    }
}
