package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.g0;
import org.bouncycastle.util.g;
import org.bouncycastle.util.o;

public final class h0 extends g0 implements j0, g {

    /* renamed from: d  reason: collision with root package name */
    private final int f102009d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f102010e;

    public static class b extends g0.a {

        /* renamed from: e  reason: collision with root package name */
        private final d0 f102011e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f102012f = 0;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public byte[] f102013g = null;

        public b(d0 d0Var) {
            super(d0Var);
            this.f102011e = d0Var;
        }

        /* renamed from: k */
        public h0 e() {
            return new h0(this);
        }

        public b l(int i10) {
            this.f102012f = i10;
            return this;
        }

        public b m(byte[] bArr) {
            this.f102013g = k0.d(bArr);
            return this;
        }

        public b n(byte[] bArr) {
            if (bArr != null) {
                int h10 = this.f102011e.h();
                int a10 = this.f102011e.i().e().a();
                this.f102012f = o.a(bArr, 0);
                this.f102013g = k0.i(bArr, 4, h10);
                g(k0.i(bArr, 4 + h10, (a10 * h10) + (this.f102011e.b() * h10)));
                return this;
            }
            throw new NullPointerException("signature == null");
        }
    }

    private h0(b bVar) {
        super(bVar);
        this.f102009d = bVar.f102012f;
        int h10 = b().h();
        byte[] j10 = bVar.f102013g;
        if (j10 == null) {
            this.f102010e = new byte[h10];
        } else if (j10.length == h10) {
            this.f102010e = j10;
        } else {
            throw new IllegalArgumentException("size of random needs to be equal to size of digest");
        }
    }

    public int d() {
        return this.f102009d;
    }

    public byte[] e() {
        return k0.d(this.f102010e);
    }

    public byte[] getEncoded() throws IOException {
        return r();
    }

    public byte[] r() {
        int h10 = b().h();
        byte[] bArr = new byte[(h10 + 4 + (b().i().e().a() * h10) + (b().b() * h10))];
        o.h(this.f102009d, bArr, 0);
        k0.f(bArr, this.f102010e, 4);
        int i10 = 4 + h10;
        byte[][] a10 = c().a();
        for (byte[] f10 : a10) {
            k0.f(bArr, f10, i10);
            i10 += h10;
        }
        for (int i11 = 0; i11 < a().size(); i11++) {
            k0.f(bArr, a().get(i11).getValue(), i10);
            i10 += h10;
        }
        return bArr;
    }
}
