package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.o;

final class g extends o {

    /* renamed from: h  reason: collision with root package name */
    private static final int f101991h = 0;

    /* renamed from: e  reason: collision with root package name */
    private final int f101992e;

    /* renamed from: f  reason: collision with root package name */
    private final int f101993f;

    /* renamed from: g  reason: collision with root package name */
    private final int f101994g;

    protected static class b extends o.a<b> {
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f101995e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f101996f = 0;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f101997g = 0;

        protected b() {
            super(0);
        }

        /* access modifiers changed from: protected */
        public o e() {
            return new g(this);
        }

        /* access modifiers changed from: protected */
        /* renamed from: m */
        public b f() {
            return this;
        }

        /* access modifiers changed from: protected */
        public b n(int i10) {
            this.f101996f = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public b o(int i10) {
            this.f101997g = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public b p(int i10) {
            this.f101995e = i10;
            return this;
        }
    }

    private g(b bVar) {
        super(bVar);
        this.f101992e = bVar.f101995e;
        this.f101993f = bVar.f101996f;
        this.f101994g = bVar.f101997g;
    }

    /* access modifiers changed from: protected */
    public byte[] e() {
        byte[] e10 = super.e();
        org.bouncycastle.util.o.h(this.f101992e, e10, 16);
        org.bouncycastle.util.o.h(this.f101993f, e10, 20);
        org.bouncycastle.util.o.h(this.f101994g, e10, 24);
        return e10;
    }

    /* access modifiers changed from: protected */
    public int f() {
        return this.f101993f;
    }

    /* access modifiers changed from: protected */
    public int g() {
        return this.f101994g;
    }

    /* access modifiers changed from: protected */
    public int h() {
        return this.f101992e;
    }
}
