package org.bouncycastle.est;

public class n {

    /* renamed from: a  reason: collision with root package name */
    protected final String f98210a;

    /* renamed from: b  reason: collision with root package name */
    protected g f98211b;

    /* renamed from: c  reason: collision with root package name */
    protected String f98212c;

    public n(String str) {
        this.f98210a = str;
    }

    public m a() {
        return new m(this.f98210a, this.f98212c, this.f98211b);
    }

    public n b(g gVar) {
        this.f98211b = gVar;
        return this;
    }

    public n c(String str) {
        this.f98212c = str;
        return this;
    }
}
