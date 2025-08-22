package org.bouncycastle.est;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f98106a;

    /* renamed from: b  reason: collision with root package name */
    private final s f98107b;

    public c(b bVar, s sVar) {
        this.f98106a = bVar;
        this.f98107b = sVar;
    }

    public b a() {
        b bVar = this.f98106a;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("Response has no CSRAttributesResponse.");
    }

    public Object b() {
        return this.f98107b.J();
    }

    public s c() {
        return this.f98107b;
    }

    public boolean d() {
        return this.f98106a != null;
    }
}
