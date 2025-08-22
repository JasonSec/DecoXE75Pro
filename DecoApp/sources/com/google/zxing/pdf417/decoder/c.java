package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f27421a;

    /* renamed from: b  reason: collision with root package name */
    private final l f27422b;

    /* renamed from: c  reason: collision with root package name */
    private final l f27423c;

    /* renamed from: d  reason: collision with root package name */
    private final l f27424d;

    /* renamed from: e  reason: collision with root package name */
    private final l f27425e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27426f;

    /* renamed from: g  reason: collision with root package name */
    private final int f27427g;

    /* renamed from: h  reason: collision with root package name */
    private final int f27428h;

    /* renamed from: i  reason: collision with root package name */
    private final int f27429i;

    c(b bVar, l lVar, l lVar2, l lVar3, l lVar4) throws NotFoundException {
        boolean z10 = false;
        boolean z11 = lVar == null || lVar2 == null;
        z10 = (lVar3 == null || lVar4 == null) ? true : z10;
        if (!z11 || !z10) {
            if (z11) {
                lVar = new l(0.0f, lVar3.d());
                lVar2 = new l(0.0f, lVar4.d());
            } else if (z10) {
                lVar3 = new l((float) (bVar.n() - 1), lVar.d());
                lVar4 = new l((float) (bVar.n() - 1), lVar2.d());
            }
            this.f27421a = bVar;
            this.f27422b = lVar;
            this.f27423c = lVar2;
            this.f27424d = lVar3;
            this.f27425e = lVar4;
            this.f27426f = (int) Math.min(lVar.c(), lVar2.c());
            this.f27427g = (int) Math.max(lVar3.c(), lVar4.c());
            this.f27428h = (int) Math.min(lVar.d(), lVar3.d());
            this.f27429i = (int) Math.max(lVar2.d(), lVar4.d());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    c(c cVar) {
        this.f27421a = cVar.f27421a;
        this.f27422b = cVar.h();
        this.f27423c = cVar.b();
        this.f27424d = cVar.i();
        this.f27425e = cVar.c();
        this.f27426f = cVar.f();
        this.f27427g = cVar.d();
        this.f27428h = cVar.g();
        this.f27429i = cVar.e();
    }

    static c j(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f27421a, cVar.f27422b, cVar.f27423c, cVar2.f27424d, cVar2.f27425e);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.pdf417.decoder.c a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            com.google.zxing.l r0 = r12.f27422b
            com.google.zxing.l r1 = r12.f27423c
            com.google.zxing.l r2 = r12.f27424d
            com.google.zxing.l r3 = r12.f27425e
            if (r13 <= 0) goto L_0x0029
            if (r15 == 0) goto L_0x000e
            r4 = r0
            goto L_0x000f
        L_0x000e:
            r4 = r2
        L_0x000f:
            float r5 = r4.d()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L_0x0018
            r5 = 0
        L_0x0018:
            com.google.zxing.l r13 = new com.google.zxing.l
            float r4 = r4.c()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L_0x0026
            r8 = r13
            goto L_0x002a
        L_0x0026:
            r10 = r13
            r8 = r0
            goto L_0x002b
        L_0x0029:
            r8 = r0
        L_0x002a:
            r10 = r2
        L_0x002b:
            if (r14 <= 0) goto L_0x005b
            if (r15 == 0) goto L_0x0032
            com.google.zxing.l r13 = r12.f27423c
            goto L_0x0034
        L_0x0032:
            com.google.zxing.l r13 = r12.f27425e
        L_0x0034:
            float r0 = r13.d()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.zxing.common.b r14 = r12.f27421a
            int r14 = r14.i()
            if (r0 < r14) goto L_0x004a
            com.google.zxing.common.b r14 = r12.f27421a
            int r14 = r14.i()
            int r0 = r14 + -1
        L_0x004a:
            com.google.zxing.l r14 = new com.google.zxing.l
            float r13 = r13.c()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L_0x0058
            r9 = r14
            goto L_0x005c
        L_0x0058:
            r11 = r14
            r9 = r1
            goto L_0x005d
        L_0x005b:
            r9 = r1
        L_0x005c:
            r11 = r3
        L_0x005d:
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            com.google.zxing.common.b r7 = r12.f27421a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.c.a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
    }

    /* access modifiers changed from: package-private */
    public l b() {
        return this.f27423c;
    }

    /* access modifiers changed from: package-private */
    public l c() {
        return this.f27425e;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f27427g;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f27429i;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f27426f;
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f27428h;
    }

    /* access modifiers changed from: package-private */
    public l h() {
        return this.f27422b;
    }

    /* access modifiers changed from: package-private */
    public l i() {
        return this.f27424d;
    }
}
