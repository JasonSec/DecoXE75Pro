package org.bouncycastle.crypto;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f34179a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f34180b;

    public c(k kVar, k kVar2) {
        this.f34179a = (org.bouncycastle.crypto.params.c) kVar;
        this.f34180b = (org.bouncycastle.crypto.params.c) kVar2;
    }

    public c(org.bouncycastle.crypto.params.c cVar, org.bouncycastle.crypto.params.c cVar2) {
        this.f34179a = cVar;
        this.f34180b = cVar2;
    }

    public org.bouncycastle.crypto.params.c a() {
        return this.f34180b;
    }

    public org.bouncycastle.crypto.params.c b() {
        return this.f34179a;
    }
}
