package org.bouncycastle.pqc.crypto.xmss;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    private final int f102042a;

    /* renamed from: b  reason: collision with root package name */
    private final long f102043b;

    /* renamed from: c  reason: collision with root package name */
    private final int f102044c;

    /* renamed from: d  reason: collision with root package name */
    private final int f102045d;

    protected static abstract class a<T extends a> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f102046a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f102047b = 0;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public long f102048c = 0;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f102049d = 0;

        protected a(int i10) {
            this.f102046a = i10;
        }

        /* access modifiers changed from: protected */
        public abstract o e();

        /* access modifiers changed from: protected */
        public abstract T f();

        /* access modifiers changed from: protected */
        public T g(int i10) {
            this.f102049d = i10;
            return f();
        }

        /* access modifiers changed from: protected */
        public T h(int i10) {
            this.f102047b = i10;
            return f();
        }

        /* access modifiers changed from: protected */
        public T i(long j10) {
            this.f102048c = j10;
            return f();
        }
    }

    protected o(a aVar) {
        this.f102042a = aVar.f102047b;
        this.f102043b = aVar.f102048c;
        this.f102044c = aVar.f102046a;
        this.f102045d = aVar.f102049d;
    }

    public final int a() {
        return this.f102045d;
    }

    /* access modifiers changed from: protected */
    public final int b() {
        return this.f102042a;
    }

    /* access modifiers changed from: protected */
    public final long c() {
        return this.f102043b;
    }

    public final int d() {
        return this.f102044c;
    }

    /* access modifiers changed from: protected */
    public byte[] e() {
        byte[] bArr = new byte[32];
        org.bouncycastle.util.o.h(this.f102042a, bArr, 0);
        org.bouncycastle.util.o.z(this.f102043b, bArr, 4);
        org.bouncycastle.util.o.h(this.f102044c, bArr, 12);
        org.bouncycastle.util.o.h(this.f102045d, bArr, 28);
        return bArr;
    }
}
