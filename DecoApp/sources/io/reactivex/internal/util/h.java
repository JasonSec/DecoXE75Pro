package io.reactivex.internal.util;

import java.util.ArrayList;

public class h {

    /* renamed from: a  reason: collision with root package name */
    final int f90343a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f90344b;

    /* renamed from: c  reason: collision with root package name */
    Object[] f90345c;

    /* renamed from: d  reason: collision with root package name */
    volatile int f90346d;

    /* renamed from: e  reason: collision with root package name */
    int f90347e;

    public h(int i10) {
        this.f90343a = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f90346d
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0016
            int r0 = r4.f90343a
            int r0 = r0 + r2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r4.f90344b = r0
            r4.f90345c = r0
            r0[r1] = r5
            r4.f90347e = r2
            r4.f90346d = r2
            goto L_0x0037
        L_0x0016:
            int r0 = r4.f90347e
            int r3 = r4.f90343a
            if (r0 != r3) goto L_0x002b
            int r0 = r3 + 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r5
            java.lang.Object[] r5 = r4.f90345c
            r5[r3] = r0
            r4.f90345c = r0
            r4.f90347e = r2
            goto L_0x0032
        L_0x002b:
            java.lang.Object[] r1 = r4.f90345c
            r1[r0] = r5
            int r0 = r0 + r2
            r4.f90347e = r0
        L_0x0032:
            int r5 = r4.f90346d
            int r5 = r5 + r2
            r4.f90346d = r5
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.h.a(java.lang.Object):void");
    }

    public Object[] b() {
        return this.f90344b;
    }

    public int c() {
        return this.f90346d;
    }

    public String toString() {
        int i10 = this.f90343a;
        int i11 = this.f90346d;
        ArrayList arrayList = new ArrayList(i11 + 1);
        Object[] b10 = b();
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            arrayList.add(b10[i13]);
            i12++;
            i13++;
            if (i13 == i10) {
                b10 = (Object[]) b10[i10];
                i13 = 0;
            }
        }
        return arrayList.toString();
    }
}
