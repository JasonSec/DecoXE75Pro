package jcifs.internal.smb2.nego;

import java.util.LinkedList;
import java.util.Set;
import jcifs.DialectVersion;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import tl.d;
import tl.g;
import ul.k;
import wl.a;

public class e extends c<f> implements k {

    /* renamed from: j1  reason: collision with root package name */
    private int[] f91535j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f91536k1;

    /* renamed from: l1  reason: collision with root package name */
    private byte[] f91537l1 = new byte[16];

    /* renamed from: m1  reason: collision with root package name */
    private int f91538m1;

    /* renamed from: n1  reason: collision with root package name */
    private b[] f91539n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte[] f91540o1;

    public e(g gVar, int i10) {
        super(gVar, 0);
        this.f91538m1 = i10;
        if (!gVar.r0()) {
            this.f91536k1 |= 1;
        }
        if (gVar.v() && gVar.p0() != null && gVar.p0().atLeast(DialectVersion.SMB300)) {
            this.f91536k1 |= 64;
        }
        Set<DialectVersion> range = DialectVersion.range(DialectVersion.max(DialectVersion.SMB202, gVar.p()), gVar.p0());
        this.f91535j1 = new int[range.size()];
        int i11 = 0;
        for (DialectVersion dialect : range) {
            this.f91535j1[i11] = dialect.getDialect();
            i11++;
        }
        if (gVar.p0().atLeast(DialectVersion.SMB210)) {
            byte[] A = gVar.A();
            byte[] bArr = this.f91537l1;
            System.arraycopy(A, 0, bArr, 0, bArr.length);
        }
        LinkedList linkedList = new LinkedList();
        if (gVar.p0() != null && gVar.p0().atLeast(DialectVersion.SMB311)) {
            byte[] bArr2 = new byte[32];
            gVar.t0().nextBytes(bArr2);
            linkedList.add(new d(gVar, new int[]{1}, bArr2));
            this.f91540o1 = bArr2;
            if (gVar.v()) {
                linkedList.add(new a(gVar, new int[]{2, 1}));
            }
        }
        this.f91539n1 = (b[]) linkedList.toArray(new b[linkedList.size()]);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        int i11;
        a.f(36, bArr, i10);
        a.f((long) this.f91535j1.length, bArr, i10 + 2);
        int i12 = i10 + 4;
        a.f((long) this.f91538m1, bArr, i12);
        a.f(0, bArr, i12 + 2);
        int i13 = i12 + 4;
        a.g((long) this.f91536k1, bArr, i13);
        int i14 = i13 + 4;
        System.arraycopy(this.f91537l1, 0, bArr, i14, 16);
        int i15 = i14 + 16;
        b[] bVarArr = this.f91539n1;
        if (bVarArr == null || bVarArr.length == 0) {
            a.h(0, bArr, i15);
            i11 = 0;
        } else {
            a.f((long) bVarArr.length, bArr, i15 + 4);
            a.f(0, bArr, i15 + 6);
            i11 = i15;
        }
        int i16 = i15 + 8;
        for (int i17 : this.f91535j1) {
            a.f((long) i17, bArr, i16);
            i16 += 2;
        }
        int S0 = i16 + S0(i16);
        b[] bVarArr2 = this.f91539n1;
        if (!(bVarArr2 == null || bVarArr2.length == 0)) {
            a.g((long) (S0 - H0()), bArr, i11);
            for (b bVar : this.f91539n1) {
                a.f((long) bVar.b(), bArr, S0);
                int i18 = S0 + 2;
                int i19 = S0 + 4;
                a.g(0, bArr, i19);
                int i20 = i19 + 4;
                int b12 = b.b1(bVar.p(bArr, i20));
                a.f((long) b12, bArr, i18);
                S0 = i20 + b12;
            }
        }
        return S0 - i10;
    }

    public boolean i() {
        return (r1() & 2) != 0;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public f f1(d dVar, c<f> cVar) {
        return new f(dVar.b());
    }

    public int m1() {
        return this.f91536k1;
    }

    public byte[] n1() {
        return this.f91537l1;
    }

    public int[] o1() {
        return this.f91535j1;
    }

    public b[] p1() {
        return this.f91539n1;
    }

    public byte[] q1() {
        return this.f91540o1;
    }

    public int r1() {
        return this.f91538m1;
    }

    public int size() {
        int c12 = b.c1(this.f91535j1.length * 2, 4) + 100;
        b[] bVarArr = this.f91539n1;
        if (bVarArr != null) {
            for (b size : bVarArr) {
                c12 += b.b1(size.size()) + 8;
            }
        }
        return b.b1(c12);
    }
}
