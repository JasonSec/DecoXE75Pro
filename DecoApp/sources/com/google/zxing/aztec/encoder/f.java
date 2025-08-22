package com.google.zxing.aztec.encoder;

import com.google.zxing.common.a;
import java.util.LinkedList;

final class f {

    /* renamed from: e  reason: collision with root package name */
    static final f f26868e = new f(g.f26873b, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    private final int f26869a;

    /* renamed from: b  reason: collision with root package name */
    private final g f26870b;

    /* renamed from: c  reason: collision with root package name */
    private final int f26871c;

    /* renamed from: d  reason: collision with root package name */
    private final int f26872d;

    private f(g gVar, int i10, int i11, int i12) {
        this.f26870b = gVar;
        this.f26869a = i10;
        this.f26871c = i11;
        this.f26872d = i12;
    }

    /* access modifiers changed from: package-private */
    public f a(int i10) {
        g gVar = this.f26870b;
        int i11 = this.f26869a;
        int i12 = this.f26872d;
        if (i11 == 4 || i11 == 2) {
            int i13 = d.f26861h[i11][0];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            gVar = gVar.a(i14, i15);
            i12 += i15;
            i11 = 0;
        }
        int i16 = this.f26871c;
        f fVar = new f(gVar, i11, i16 + 1, i12 + ((i16 == 0 || i16 == 31) ? 18 : i16 == 62 ? 9 : 8));
        return fVar.f26871c == 2078 ? fVar.b(i10 + 1) : fVar;
    }

    /* access modifiers changed from: package-private */
    public f b(int i10) {
        int i11 = this.f26871c;
        return i11 == 0 ? this : new f(this.f26870b.b(i10 - i11, i11), this.f26869a, 0, this.f26872d);
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f26871c;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f26872d;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f26869a;
    }

    /* access modifiers changed from: package-private */
    public g f() {
        return this.f26870b;
    }

    /* access modifiers changed from: package-private */
    public boolean g(f fVar) {
        int i10;
        int i11 = this.f26872d + (d.f26861h[this.f26869a][fVar.f26869a] >> 16);
        int i12 = fVar.f26871c;
        if (i12 > 0 && ((i10 = this.f26871c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= fVar.f26872d;
    }

    /* access modifiers changed from: package-private */
    public f h(int i10, int i11) {
        int i12 = this.f26872d;
        g gVar = this.f26870b;
        int i13 = this.f26869a;
        if (i10 != i13) {
            int i14 = d.f26861h[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            gVar = gVar.a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new f(gVar.a(i11, i17), i10, 0, i12 + i17);
    }

    /* access modifiers changed from: package-private */
    public f i(int i10, int i11) {
        g gVar = this.f26870b;
        int i12 = this.f26869a;
        int i13 = i12 == 2 ? 4 : 5;
        return new f(gVar.a(d.f26863j[i12][i10], i13).a(i11, 5), this.f26869a, 0, this.f26872d + i13 + 5);
    }

    /* access modifiers changed from: package-private */
    public a j(byte[] bArr) {
        LinkedList<g> linkedList = new LinkedList<>();
        for (g gVar = b(bArr.length).f26870b; gVar != null; gVar = gVar.d()) {
            linkedList.addFirst(gVar);
        }
        a aVar = new a();
        for (g c10 : linkedList) {
            c10.c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", new Object[]{d.f26855b[this.f26869a], Integer.valueOf(this.f26872d), Integer.valueOf(this.f26871c)});
    }
}
