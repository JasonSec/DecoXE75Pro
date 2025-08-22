package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.l;
import com.google.zxing.pdf417.decoder.ec.a;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final int f27455a = 2;

    /* renamed from: b  reason: collision with root package name */
    private static final int f27456b = 3;

    /* renamed from: c  reason: collision with root package name */
    private static final int f27457c = 512;

    /* renamed from: d  reason: collision with root package name */
    private static final a f27458d = new a();

    private i() {
    }

    private static c a(g gVar) throws NotFoundException {
        int[] j10;
        if (gVar == null || (j10 = gVar.j()) == null) {
            return null;
        }
        int p10 = p(j10);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : j10) {
            i11 += p10 - i12;
            if (i12 > 0) {
                break;
            }
        }
        d[] d10 = gVar.d();
        int i13 = 0;
        while (i11 > 0 && d10[i13] == null) {
            i11--;
            i13++;
        }
        for (int length = j10.length - 1; length >= 0; length--) {
            int i14 = j10[length];
            i10 += p10 - i14;
            if (i14 > 0) {
                break;
            }
        }
        int length2 = d10.length - 1;
        while (i10 > 0 && d10[length2] == null) {
            i10--;
            length2--;
        }
        return gVar.a().a(i11, i10, gVar.k());
    }

    private static void b(e eVar, b[][] bVarArr) throws NotFoundException {
        b bVar = bVarArr[0][1];
        int[] b10 = bVar.b();
        int j10 = (eVar.j() * eVar.l()) - r(eVar.k());
        if (b10.length == 0) {
            if (j10 <= 0 || j10 > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.c(j10);
        } else if (b10[0] != j10) {
            bVar.c(j10);
        }
    }

    private static int c(b bVar, int i10, int i11, boolean z10, int i12, int i13) {
        int i14 = z10 ? -1 : 1;
        int i15 = i12;
        for (int i16 = 0; i16 < 2; i16++) {
            while (true) {
                if (!z10) {
                    if (i15 >= i11) {
                        continue;
                        break;
                    }
                } else if (i15 < i10) {
                    continue;
                    break;
                }
                if (z10 != bVar.f(i15, i13)) {
                    continue;
                    break;
                } else if (Math.abs(i12 - i15) > 2) {
                    return i12;
                } else {
                    i15 += i14;
                }
            }
            i14 = -i14;
            z10 = !z10;
        }
        return i15;
    }

    private static boolean d(int i10, int i11, int i12) {
        return i11 + -2 <= i10 && i10 <= i12 + 2;
    }

    private static int e(int[] iArr, int[] iArr2, int i10) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return f27458d.a(iArr, i10, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    private static b[][] f(e eVar) {
        int c10;
        int l10 = eVar.l();
        int[] iArr = new int[2];
        iArr[1] = eVar.j() + 2;
        iArr[0] = l10;
        b[][] bVarArr = (b[][]) Array.newInstance(b.class, iArr);
        for (b[] bVarArr2 : bVarArr) {
            int i10 = 0;
            while (true) {
                if (i10 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i10] = new b();
                i10++;
            }
        }
        int i11 = 0;
        for (f fVar : eVar.o()) {
            if (fVar != null) {
                for (d dVar : fVar.d()) {
                    if (dVar != null && (c10 = dVar.c()) >= 0 && c10 < bVarArr.length) {
                        bVarArr[c10][i11].c(dVar.e());
                    }
                }
            }
            i11++;
        }
        return bVarArr;
    }

    private static d g(e eVar) throws FormatException, ChecksumException, NotFoundException {
        b[][] f10 = f(eVar);
        b(eVar, f10);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[(eVar.l() * eVar.j())];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < eVar.l(); i10++) {
            int i11 = 0;
            while (i11 < eVar.j()) {
                int i12 = i11 + 1;
                int[] b10 = f10[i10][i12].b();
                int j10 = (eVar.j() * i10) + i11;
                if (b10.length == 0) {
                    arrayList.add(Integer.valueOf(j10));
                } else if (b10.length == 1) {
                    iArr[j10] = b10[0];
                } else {
                    arrayList3.add(Integer.valueOf(j10));
                    arrayList2.add(b10);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return h(eVar.k(), iArr, u3.a.c(arrayList), u3.a.c(arrayList3), iArr2);
    }

    private static d h(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 > 0) {
                for (int i13 = 0; i13 < length; i13++) {
                    iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
                }
                try {
                    return j(iArr, i10, iArr2);
                } catch (ChecksumException unused) {
                    if (length != 0) {
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                break;
                            }
                            int i15 = iArr5[i14];
                            if (i15 < iArr4[i14].length - 1) {
                                iArr5[i14] = i15 + 1;
                                break;
                            }
                            iArr5[i14] = 0;
                            if (i14 != length - 1) {
                                i14++;
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        i11 = i12;
                    } else {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
    }

    public static d i(b bVar, l lVar, l lVar2, l lVar3, l lVar4, int i10, int i11) throws NotFoundException, FormatException, ChecksumException {
        f fVar;
        int i12;
        int i13;
        int i14;
        int i15;
        g gVar = null;
        g gVar2 = null;
        e eVar = null;
        int i16 = 0;
        c cVar = new c(bVar, lVar, lVar2, lVar3, lVar4);
        while (true) {
            if (i16 >= 2) {
                break;
            }
            if (lVar != null) {
                gVar = s(bVar, cVar, lVar, true, i10, i11);
            }
            if (lVar3 != null) {
                gVar2 = s(bVar, cVar, lVar3, false, i10, i11);
            }
            eVar = v(gVar, gVar2);
            if (eVar == null) {
                throw NotFoundException.getNotFoundInstance();
            } else if (i16 != 0 || eVar.m() == null || (eVar.m().g() >= cVar.g() && eVar.m().e() <= cVar.e())) {
                eVar.p(cVar);
            } else {
                cVar = eVar.m();
                i16++;
            }
        }
        eVar.p(cVar);
        int j10 = eVar.j() + 1;
        eVar.q(0, gVar);
        eVar.q(j10, gVar2);
        boolean z10 = gVar != null;
        int i17 = i10;
        int i18 = i11;
        for (int i19 = 1; i19 <= j10; i19++) {
            int i20 = z10 ? i19 : j10 - i19;
            if (eVar.n(i20) == null) {
                if (i20 == 0 || i20 == j10) {
                    fVar = new g(cVar, i20 == 0);
                } else {
                    fVar = new f(cVar);
                }
                eVar.q(i20, fVar);
                int i21 = -1;
                int g10 = cVar.g();
                int i22 = -1;
                while (g10 <= cVar.e()) {
                    int t10 = t(eVar, i20, g10, z10);
                    if (t10 >= 0 && t10 <= cVar.d()) {
                        i15 = t10;
                    } else if (i22 != i21) {
                        i15 = i22;
                    } else {
                        i14 = i22;
                        i13 = g10;
                        i12 = i21;
                        i22 = i14;
                        g10 = i13 + 1;
                        i21 = i12;
                    }
                    i14 = i22;
                    int i23 = g10;
                    i12 = i21;
                    d k10 = k(bVar, cVar.f(), cVar.d(), z10, i15, i23, i17, i18);
                    i13 = i23;
                    if (k10 != null) {
                        fVar.f(i13, k10);
                        i17 = Math.min(i17, k10.f());
                        i18 = Math.max(i18, k10.f());
                        i22 = i15;
                        g10 = i13 + 1;
                        i21 = i12;
                    }
                    i22 = i14;
                    g10 = i13 + 1;
                    i21 = i12;
                }
            }
        }
        return g(eVar);
    }

    private static d j(int[] iArr, int i10, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i11 = 1 << (i10 + 1);
            int e10 = e(iArr, iArr2, i11);
            x(iArr, i11);
            d b10 = DecodedBitStreamParser.b(iArr, String.valueOf(i10));
            b10.m(Integer.valueOf(e10));
            b10.l(Integer.valueOf(iArr2.length));
            return b10;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        r7 = com.google.zxing.pdf417.decoder.h.d(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.zxing.pdf417.decoder.d k(com.google.zxing.common.b r7, int r8, int r9, boolean r10, int r11, int r12, int r13, int r14) {
        /*
            int r11 = c(r7, r8, r9, r10, r11, r12)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            int[] r7 = q(r0, r1, r2, r3, r4, r5)
            r8 = 0
            if (r7 != 0) goto L_0x0012
            return r8
        L_0x0012:
            int r9 = q3.a.d(r7)
            if (r10 == 0) goto L_0x001b
            int r10 = r11 + r9
            goto L_0x0039
        L_0x001b:
            r10 = 0
        L_0x001c:
            int r12 = r7.length
            int r12 = r12 / 2
            if (r10 >= r12) goto L_0x0034
            r12 = r7[r10]
            int r0 = r7.length
            int r0 = r0 + -1
            int r0 = r0 - r10
            r0 = r7[r0]
            r7[r10] = r0
            int r0 = r7.length
            int r0 = r0 + -1
            int r0 = r0 - r10
            r7[r0] = r12
            int r10 = r10 + 1
            goto L_0x001c
        L_0x0034:
            int r10 = r11 - r9
            r6 = r11
            r11 = r10
            r10 = r6
        L_0x0039:
            boolean r9 = d(r9, r13, r14)
            if (r9 != 0) goto L_0x0040
            return r8
        L_0x0040:
            int r7 = com.google.zxing.pdf417.decoder.h.d(r7)
            int r9 = u3.a.b(r7)
            r12 = -1
            if (r9 != r12) goto L_0x004c
            return r8
        L_0x004c:
            com.google.zxing.pdf417.decoder.d r8 = new com.google.zxing.pdf417.decoder.d
            int r7 = n(r7)
            r8.<init>(r11, r10, r7, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.i.k(com.google.zxing.common.b, int, int, boolean, int, int, int, int):com.google.zxing.pdf417.decoder.d");
    }

    private static a l(g gVar, g gVar2) {
        a i10;
        a i11;
        if (gVar == null || (i10 = gVar.i()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.i();
        } else if (gVar2 == null || (i11 = gVar2.i()) == null || i10.a() == i11.a() || i10.b() == i11.b() || i10.c() == i11.c()) {
            return i10;
        } else {
            return null;
        }
    }

    private static int[] m(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 < 0) {
                    return iArr;
                }
                i11 = i13;
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    private static int n(int i10) {
        return o(m(i10));
    }

    private static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int p(int[] iArr) {
        int i10 = -1;
        for (int max : iArr) {
            i10 = Math.max(i10, max);
        }
        return i10;
    }

    private static int[] q(b bVar, int i10, int i11, boolean z10, int i12, int i13) {
        int[] iArr = new int[8];
        int i14 = z10 ? 1 : -1;
        int i15 = 0;
        boolean z11 = z10;
        while (true) {
            if (!z10) {
                if (i12 < i10) {
                    break;
                }
            } else if (i12 >= i11) {
                break;
            }
            if (i15 >= 8) {
                break;
            } else if (bVar.f(i12, i13) == z11) {
                iArr[i15] = iArr[i15] + 1;
                i12 += i14;
            } else {
                i15++;
                z11 = !z11;
            }
        }
        if (i15 != 8) {
            if (z10) {
                i10 = i11;
            }
            if (!(i12 == i10 && i15 == 7)) {
                return null;
            }
        }
        return iArr;
    }

    private static int r(int i10) {
        return 2 << i10;
    }

    private static g s(b bVar, c cVar, l lVar, boolean z10, int i10, int i11) {
        boolean z11 = z10;
        g gVar = new g(cVar, z11);
        int i12 = 0;
        while (i12 < 2) {
            int i13 = i12 == 0 ? 1 : -1;
            int c10 = (int) lVar.c();
            int d10 = (int) lVar.d();
            while (d10 <= cVar.e() && d10 >= cVar.g()) {
                d k10 = k(bVar, 0, bVar.n(), z10, c10, d10, i10, i11);
                if (k10 != null) {
                    gVar.f(d10, k10);
                    c10 = z11 ? k10.d() : k10.b();
                }
                d10 += i13;
            }
            i12++;
        }
        return gVar;
    }

    private static int t(e eVar, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : -1;
        int i13 = i10 - i12;
        d b10 = u(eVar, i13) ? eVar.n(i13).b(i11) : null;
        if (b10 != null) {
            return z10 ? b10.b() : b10.d();
        }
        d c10 = eVar.n(i10).c(i11);
        if (c10 != null) {
            return z10 ? c10.d() : c10.b();
        }
        if (u(eVar, i13)) {
            c10 = eVar.n(i13).c(i11);
        }
        if (c10 != null) {
            return z10 ? c10.b() : c10.d();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (u(eVar, i10)) {
                for (d dVar : eVar.n(i10).d()) {
                    if (dVar != null) {
                        return (z10 ? dVar.b() : dVar.d()) + (i12 * i14 * (dVar.b() - dVar.d()));
                    }
                }
                i14++;
            } else {
                c m10 = eVar.m();
                return z10 ? m10.f() : m10.d();
            }
        }
    }

    private static boolean u(e eVar, int i10) {
        return i10 >= 0 && i10 <= eVar.j() + 1;
    }

    private static e v(g gVar, g gVar2) throws NotFoundException {
        a l10;
        if ((gVar == null && gVar2 == null) || (l10 = l(gVar, gVar2)) == null) {
            return null;
        }
        return new e(l10, c.j(a(gVar), a(gVar2)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0065, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006b, code lost:
        r9.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006e, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String w(com.google.zxing.pdf417.decoder.b[][] r9) {
        /*
            java.util.Formatter r0 = new java.util.Formatter
            r0.<init>()
            r1 = 0
            r2 = r1
        L_0x0007:
            int r3 = r9.length     // Catch:{ all -> 0x0063 }
            if (r2 >= r3) goto L_0x005b
            java.lang.String r3 = "Row %2d: "
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x0063 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0063 }
            r5[r1] = r6     // Catch:{ all -> 0x0063 }
            r0.format(r3, r5)     // Catch:{ all -> 0x0063 }
            r3 = r1
        L_0x0019:
            r5 = r9[r2]     // Catch:{ all -> 0x0063 }
            int r6 = r5.length     // Catch:{ all -> 0x0063 }
            if (r3 >= r6) goto L_0x0051
            r5 = r5[r3]     // Catch:{ all -> 0x0063 }
            int[] r6 = r5.b()     // Catch:{ all -> 0x0063 }
            int r6 = r6.length     // Catch:{ all -> 0x0063 }
            if (r6 != 0) goto L_0x002e
            java.lang.String r5 = "        "
            r6 = 0
            r0.format(r5, r6)     // Catch:{ all -> 0x0063 }
            goto L_0x004e
        L_0x002e:
            java.lang.String r6 = "%4d(%2d)"
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch:{ all -> 0x0063 }
            int[] r8 = r5.b()     // Catch:{ all -> 0x0063 }
            r8 = r8[r1]     // Catch:{ all -> 0x0063 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0063 }
            r7[r1] = r8     // Catch:{ all -> 0x0063 }
            int[] r8 = r5.b()     // Catch:{ all -> 0x0063 }
            r8 = r8[r1]     // Catch:{ all -> 0x0063 }
            java.lang.Integer r5 = r5.a(r8)     // Catch:{ all -> 0x0063 }
            r7[r4] = r5     // Catch:{ all -> 0x0063 }
            r0.format(r6, r7)     // Catch:{ all -> 0x0063 }
        L_0x004e:
            int r3 = r3 + 1
            goto L_0x0019
        L_0x0051:
            java.lang.String r3 = "%n"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x0063 }
            r0.format(r3, r4)     // Catch:{ all -> 0x0063 }
            int r2 = r2 + 1
            goto L_0x0007
        L_0x005b:
            java.lang.String r9 = r0.toString()     // Catch:{ all -> 0x0063 }
            r0.close()
            return r9
        L_0x0063:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0065 }
        L_0x0065:
            r1 = move-exception
            r0.close()     // Catch:{ all -> 0x006a }
            goto L_0x006e
        L_0x006a:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x006e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.i.w(com.google.zxing.pdf417.decoder.b[][]):java.lang.String");
    }

    private static void x(int[] iArr, int i10) throws FormatException {
        if (iArr.length >= 4) {
            int i11 = iArr[0];
            if (i11 > iArr.length) {
                throw FormatException.getFormatInstance();
            } else if (i11 != 0) {
            } else {
                if (i10 < iArr.length) {
                    iArr[0] = iArr.length - i10;
                    return;
                }
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }
}
