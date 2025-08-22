package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.o;

final class d extends o {

    /* renamed from: h  reason: collision with root package name */
    private static final int f101943h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f101944i = 0;

    /* renamed from: e  reason: collision with root package name */
    private final int f101945e;

    /* renamed from: f  reason: collision with root package name */
    private final int f101946f;

    /* renamed from: g  reason: collision with root package name */
    private final int f101947g;

    protected static class b extends o.a<b> {
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f101948e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f101949f = 0;

        protected b() {
            super(2);
        }

        /* access modifiers changed from: protected */
        public o e() {
            return new d(this);
        }

        /* access modifiers changed from: protected */
        /* renamed from: l */
        public b f() {
            return this;
        }

        /* access modifiers changed from: protected */
        public b m(int i10) {
            this.f101948e = i10;
            return this;
        }

        /* access modifiers changed from: protected */
        public b n(int i10) {
            this.f101949f = i10;
            return this;
        }
    }

    private d(b bVar) {
        super(bVar);
        this.f101945e = 0;
        this.f101946f = bVar.f101948e;
        this.f101947g = bVar.f101949f;
    }

    /* access modifiers changed from: protected */
    public byte[] e() {
        byte[] e10 = super.e();
        org.bouncycastle.util.o.h(this.f101945e, e10, 16);
        org.bouncycastle.util.o.h(this.f101946f, e10, 20);
        org.bouncycastle.util.o.h(this.f101947g, e10, 24);
        return e10;
    }

    /* access modifiers changed from: protected */
    public int f() {
        return this.f101945e;
    }

    /* access modifiers changed from: protected */
    public int g() {
        return this.f101946f;
    }

    /* access modifiers changed from: protected */
    public int h() {
        return this.f101947g;
    }
}
