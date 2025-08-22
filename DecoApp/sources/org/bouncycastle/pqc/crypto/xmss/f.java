package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.o;

final class f extends o {

    /* renamed from: h  reason: collision with root package name */
    private static final int f101976h = 1;

    /* renamed from: e  reason: collision with root package name */
    private final int f101977e;

    /* renamed from: f  reason: collision with root package name */
    private final int f101978f;

    /* renamed from: g  reason: collision with root package name */
    private final int f101979g;

    protected static class b extends o.a<b> {
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f101980e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f101981f = 0;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f101982g = 0;

        protected b() {
            super(1);
        }

        /* access modifiers changed from: protected */
        public o e() {
            return new f(this);
        }

        /* access modifiers changed from: protected */
        /* renamed from: m */
        public b f() {
            return this;
        }

        /* access modifiers changed from: protected */
        public b n(int i10) {
            this.f101980e = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public b o(int i10) {
            this.f101981f = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public b p(int i10) {
            this.f101982g = i10;
            return this;
        }
    }

    private f(b bVar) {
        super(bVar);
        this.f101977e = bVar.f101980e;
        this.f101978f = bVar.f101981f;
        this.f101979g = bVar.f101982g;
    }

    /* access modifiers changed from: protected */
    public byte[] e() {
        byte[] e10 = super.e();
        org.bouncycastle.util.o.h(this.f101977e, e10, 16);
        org.bouncycastle.util.o.h(this.f101978f, e10, 20);
        org.bouncycastle.util.o.h(this.f101979g, e10, 24);
        return e10;
    }

    /* access modifiers changed from: protected */
    public int f() {
        return this.f101977e;
    }

    /* access modifiers changed from: protected */
    public int g() {
        return this.f101978f;
    }

    /* access modifiers changed from: protected */
    public int h() {
        return this.f101979g;
    }
}
