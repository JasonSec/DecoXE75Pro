package org.bouncycastle.crypto.util;

import org.bouncycastle.asn1.misc.c;

public class q extends j {

    /* renamed from: b  reason: collision with root package name */
    private final int f67736b;

    /* renamed from: c  reason: collision with root package name */
    private final int f67737c;

    /* renamed from: d  reason: collision with root package name */
    private final int f67738d;

    /* renamed from: e  reason: collision with root package name */
    private final int f67739e;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f67740a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final int f67741b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final int f67742c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f67743d = 16;

        public b(int i10, int i11, int i12) {
            if (i10 <= 1 || !f(i10)) {
                throw new IllegalArgumentException("Cost parameter N must be > 1 and a power of 2");
            }
            this.f67740a = i10;
            this.f67741b = i11;
            this.f67742c = i12;
        }

        private static boolean f(int i10) {
            return (i10 & (i10 + -1)) == 0;
        }

        public q e() {
            return new q(this);
        }

        public b g(int i10) {
            this.f67743d = i10;
            return this;
        }
    }

    private q(b bVar) {
        super(c.M);
        this.f67736b = bVar.f67740a;
        this.f67737c = bVar.f67741b;
        this.f67738d = bVar.f67742c;
        this.f67739e = bVar.f67743d;
    }

    public int b() {
        return this.f67737c;
    }

    public int c() {
        return this.f67736b;
    }

    public int d() {
        return this.f67738d;
    }

    public int e() {
        return this.f67739e;
    }
}
