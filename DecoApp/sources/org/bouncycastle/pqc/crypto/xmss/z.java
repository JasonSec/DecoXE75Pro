package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.pqc.crypto.xmss.g0;
import org.bouncycastle.util.g;

public final class z implements j0, g {

    /* renamed from: a  reason: collision with root package name */
    private final w f102099a;

    /* renamed from: b  reason: collision with root package name */
    private final long f102100b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f102101c;

    /* renamed from: d  reason: collision with root package name */
    private final List<g0> f102102d;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final w f102103a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public long f102104b = 0;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public byte[] f102105c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public List<g0> f102106d = null;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public byte[] f102107e = null;

        public b(w wVar) {
            this.f102103a = wVar;
        }

        public z f() {
            return new z(this);
        }

        public b g(long j10) {
            this.f102104b = j10;
            return this;
        }

        public b h(byte[] bArr) {
            this.f102105c = k0.d(bArr);
            return this;
        }

        public b i(List<g0> list) {
            this.f102106d = list;
            return this;
        }

        public b j(byte[] bArr) {
            this.f102107e = org.bouncycastle.util.a.p(bArr);
            return this;
        }
    }

    private z(b bVar) {
        w a10 = bVar.f102103a;
        this.f102099a = a10;
        if (a10 != null) {
            int g10 = a10.g();
            byte[] b10 = bVar.f102107e;
            if (b10 != null) {
                int a11 = a10.h().e().a();
                int ceil = (int) Math.ceil(((double) a10.a()) / 8.0d);
                int a12 = ((a10.a() / a10.b()) + a11) * g10;
                if (b10.length == ceil + g10 + (a10.b() * a12)) {
                    long b11 = k0.b(b10, 0, ceil);
                    this.f102100b = b11;
                    if (k0.n(a10.a(), b11)) {
                        int i10 = ceil + 0;
                        this.f102101c = k0.i(b10, i10, g10);
                        this.f102102d = new ArrayList();
                        for (int i11 = i10 + g10; i11 < b10.length; i11 += a12) {
                            this.f102102d.add(new g0.a(this.f102099a.j()).g(k0.i(b10, i11, a12)).e());
                        }
                        return;
                    }
                    throw new IllegalArgumentException("index out of bounds");
                }
                throw new IllegalArgumentException("signature has wrong size");
            }
            this.f102100b = bVar.f102104b;
            byte[] d10 = bVar.f102105c;
            if (d10 == null) {
                this.f102101c = new byte[g10];
            } else if (d10.length == g10) {
                this.f102101c = d10;
            } else {
                throw new IllegalArgumentException("size of random needs to be equal to size of digest");
            }
            List<g0> e10 = bVar.f102106d;
            this.f102102d = e10 == null ? new ArrayList<>() : e10;
            return;
        }
        throw new NullPointerException("params == null");
    }

    public long a() {
        return this.f102100b;
    }

    public byte[] b() {
        return k0.d(this.f102101c);
    }

    public List<g0> c() {
        return this.f102102d;
    }

    public byte[] getEncoded() throws IOException {
        return r();
    }

    public byte[] r() {
        int g10 = this.f102099a.g();
        int a10 = this.f102099a.h().e().a();
        int ceil = (int) Math.ceil(((double) this.f102099a.a()) / 8.0d);
        int a11 = ((this.f102099a.a() / this.f102099a.b()) + a10) * g10;
        byte[] bArr = new byte[(ceil + g10 + (this.f102099a.b() * a11))];
        k0.f(bArr, k0.t(this.f102100b, ceil), 0);
        int i10 = ceil + 0;
        k0.f(bArr, this.f102101c, i10);
        int i11 = i10 + g10;
        for (g0 r10 : this.f102102d) {
            k0.f(bArr, r10.r(), i11);
            i11 += a11;
        }
        return bArr;
    }
}
