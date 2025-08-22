package org.bouncycastle.asn1.x9;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    private l f97760a;

    /* access modifiers changed from: protected */
    public abstract l a();

    public synchronized l b() {
        if (this.f97760a == null) {
            this.f97760a = a();
        }
        return this.f97760a;
    }
}
