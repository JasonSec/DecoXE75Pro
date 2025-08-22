package org.bouncycastle.pqc.crypto.xmss;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class g0 implements j0 {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f101998a;

    /* renamed from: b  reason: collision with root package name */
    private final m f101999b;

    /* renamed from: c  reason: collision with root package name */
    private final List<XMSSNode> f102000c;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final d0 f102001a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public m f102002b = null;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public List<XMSSNode> f102003c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public byte[] f102004d = null;

        public a(d0 d0Var) {
            this.f102001a = d0Var;
        }

        public g0 e() {
            return new g0(this);
        }

        public a f(List<XMSSNode> list) {
            this.f102003c = list;
            return this;
        }

        public a g(byte[] bArr) {
            this.f102004d = k0.d(bArr);
            return this;
        }

        public a h(m mVar) {
            this.f102002b = mVar;
            return this;
        }
    }

    protected g0(a aVar) {
        List<XMSSNode> list;
        d0 a10 = aVar.f102001a;
        this.f101998a = a10;
        if (a10 != null) {
            int h10 = a10.h();
            int a11 = a10.i().e().a();
            int b10 = a10.b();
            byte[] b11 = aVar.f102004d;
            if (b11 != null) {
                if (b11.length == (a11 * h10) + (b10 * h10)) {
                    byte[][] bArr = new byte[a11][];
                    int i10 = 0;
                    for (int i11 = 0; i11 < a11; i11++) {
                        bArr[i11] = k0.i(b11, i10, h10);
                        i10 += h10;
                    }
                    this.f101999b = new m(this.f101998a.i().e(), bArr);
                    list = new ArrayList<>();
                    for (int i12 = 0; i12 < b10; i12++) {
                        list.add(new XMSSNode(i12, k0.i(b11, i10, h10)));
                        i10 += h10;
                    }
                } else {
                    throw new IllegalArgumentException("signature has wrong size");
                }
            } else {
                m c10 = aVar.f102002b;
                if (c10 == null) {
                    j e10 = a10.i().e();
                    int[] iArr = new int[2];
                    iArr[1] = h10;
                    iArr[0] = a11;
                    c10 = new m(e10, (byte[][]) Array.newInstance(Byte.TYPE, iArr));
                }
                this.f101999b = c10;
                list = aVar.f102003c;
                if (list == null) {
                    list = new ArrayList<>();
                } else if (list.size() != b10) {
                    throw new IllegalArgumentException("size of authPath needs to be equal to height of tree");
                }
            }
            this.f102000c = list;
            return;
        }
        throw new NullPointerException("params == null");
    }

    public List<XMSSNode> a() {
        return this.f102000c;
    }

    public d0 b() {
        return this.f101998a;
    }

    public m c() {
        return this.f101999b;
    }

    public byte[] r() {
        int h10 = this.f101998a.h();
        byte[] bArr = new byte[((this.f101998a.i().e().a() * h10) + (this.f101998a.b() * h10))];
        byte[][] a10 = this.f101999b.a();
        int i10 = 0;
        for (byte[] f10 : a10) {
            k0.f(bArr, f10, i10);
            i10 += h10;
        }
        for (int i11 = 0; i11 < this.f102000c.size(); i11++) {
            k0.f(bArr, this.f102000c.get(i11).getValue(), i10);
            i10 += h10;
        }
        return bArr;
    }
}
