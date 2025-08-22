package com.google.zxing.oned.rss;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.m;
import com.google.zxing.oned.q;
import com.tplink.tpm5.component.appwidget.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tj.a;

public final class e extends a {

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f27295m = {1, 10, 34, 70, 126};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f27296n = {4, 20, 48, 81};

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f27297o = {0, a.K, 961, i.E, 2715};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f27298p = {0, 336, 1036, 1516};

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f27299q = {8, 6, 4, 3, 1};

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f27300r = {2, 4, 6, 8};

    /* renamed from: s  reason: collision with root package name */
    private static final int[][] f27301s = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: k  reason: collision with root package name */
    private final List<d> f27302k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final List<d> f27303l = new ArrayList();

    private static void s(Collection<d> collection, d dVar) {
        boolean z10;
        if (dVar != null) {
            Iterator<d> it2 = collection.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                d next = it2.next();
                if (next.b() == dVar.b()) {
                    next.e();
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                collection.add(dVar);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003f, code lost:
        if (r1 < 4) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0041, code lost:
        r2 = true;
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
        r2 = false;
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        if (r1 < 4) goto L_0x0041;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void t(boolean r10, int r11) throws com.google.zxing.NotFoundException {
        /*
            r9 = this;
            int[] r0 = r9.n()
            int r0 = q3.a.d(r0)
            int[] r1 = r9.l()
            int r1 = q3.a.d(r1)
            r2 = 4
            r3 = 1
            r4 = 0
            if (r10 == 0) goto L_0x0029
            r5 = 12
            if (r0 <= r5) goto L_0x001c
            r7 = r3
            r6 = r4
            goto L_0x0023
        L_0x001c:
            if (r0 >= r2) goto L_0x0021
            r6 = r3
            r7 = r4
            goto L_0x0023
        L_0x0021:
            r6 = r4
            r7 = r6
        L_0x0023:
            if (r1 <= r5) goto L_0x0026
            goto L_0x003c
        L_0x0026:
            if (r1 >= r2) goto L_0x0044
            goto L_0x0041
        L_0x0029:
            r5 = 11
            if (r0 <= r5) goto L_0x0030
            r7 = r3
            r6 = r4
            goto L_0x0038
        L_0x0030:
            r5 = 5
            if (r0 >= r5) goto L_0x0036
            r6 = r3
            r7 = r4
            goto L_0x0038
        L_0x0036:
            r6 = r4
            r7 = r6
        L_0x0038:
            r5 = 10
            if (r1 <= r5) goto L_0x003f
        L_0x003c:
            r5 = r3
            r2 = r4
            goto L_0x0046
        L_0x003f:
            if (r1 >= r2) goto L_0x0044
        L_0x0041:
            r2 = r3
            r5 = r4
            goto L_0x0046
        L_0x0044:
            r2 = r4
            r5 = r2
        L_0x0046:
            int r8 = r0 + r1
            int r8 = r8 - r11
            r11 = r0 & 1
            if (r11 != r10) goto L_0x004f
            r10 = r3
            goto L_0x0050
        L_0x004f:
            r10 = r4
        L_0x0050:
            r11 = r1 & 1
            if (r11 != r3) goto L_0x0055
            r4 = r3
        L_0x0055:
            if (r8 != r3) goto L_0x006c
            if (r10 == 0) goto L_0x0062
            if (r4 != 0) goto L_0x005d
            r7 = r3
            goto L_0x0065
        L_0x005d:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x0062:
            if (r4 == 0) goto L_0x0067
            r5 = r3
        L_0x0065:
            r3 = r6
            goto L_0x0097
        L_0x0067:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x006c:
            r11 = -1
            if (r8 != r11) goto L_0x0082
            if (r10 == 0) goto L_0x0079
            if (r4 != 0) goto L_0x0074
            goto L_0x0097
        L_0x0074:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x0079:
            if (r4 == 0) goto L_0x007d
            r2 = r3
            goto L_0x0065
        L_0x007d:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x0082:
            if (r8 != 0) goto L_0x00e1
            if (r10 == 0) goto L_0x0094
            if (r4 == 0) goto L_0x008f
            if (r0 >= r1) goto L_0x008c
            r5 = r3
            goto L_0x0097
        L_0x008c:
            r2 = r3
            r7 = r2
            goto L_0x0065
        L_0x008f:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x0094:
            if (r4 != 0) goto L_0x00dc
            goto L_0x0065
        L_0x0097:
            if (r3 == 0) goto L_0x00ac
            if (r7 != 0) goto L_0x00a7
            int[] r10 = r9.n()
            float[] r11 = r9.o()
            com.google.zxing.oned.rss.a.p(r10, r11)
            goto L_0x00ac
        L_0x00a7:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x00ac:
            if (r7 == 0) goto L_0x00b9
            int[] r10 = r9.n()
            float[] r11 = r9.o()
            com.google.zxing.oned.rss.a.i(r10, r11)
        L_0x00b9:
            if (r2 == 0) goto L_0x00ce
            if (r5 != 0) goto L_0x00c9
            int[] r10 = r9.l()
            float[] r11 = r9.o()
            com.google.zxing.oned.rss.a.p(r10, r11)
            goto L_0x00ce
        L_0x00c9:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x00ce:
            if (r5 == 0) goto L_0x00db
            int[] r10 = r9.l()
            float[] r11 = r9.m()
            com.google.zxing.oned.rss.a.i(r10, r11)
        L_0x00db:
            return
        L_0x00dc:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L_0x00e1:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.e.t(boolean, int):void");
    }

    private static boolean u(d dVar, d dVar2) {
        int a10 = (dVar.a() + (dVar2.a() * 16)) % 79;
        int c10 = (dVar.d().c() * 9) + dVar2.d().c();
        if (c10 > 72) {
            c10--;
        }
        if (c10 > 8) {
            c10--;
        }
        return a10 == c10;
    }

    private static k v(d dVar, d dVar2) {
        String valueOf = String.valueOf((((long) dVar.b()) * 4537077) + ((long) dVar2.b()));
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(valueOf);
        int i10 = 0;
        for (int i11 = 0; i11 < 13; i11++) {
            int charAt = sb2.charAt(i11) - '0';
            if ((i11 & 1) == 0) {
                charAt *= 3;
            }
            i10 += charAt;
        }
        int i12 = 10 - (i10 % 10);
        if (i12 == 10) {
            i12 = 0;
        }
        sb2.append(i12);
        l[] a10 = dVar.d().a();
        l[] a11 = dVar2.d().a();
        return new k(sb2.toString(), (byte[]) null, new l[]{a10[0], a10[1], a11[0], a11[1]}, BarcodeFormat.RSS_14);
    }

    private b w(com.google.zxing.common.a aVar, c cVar, boolean z10) throws NotFoundException {
        int[] j10 = j();
        for (int i10 = 0; i10 < j10.length; i10++) {
            j10[i10] = 0;
        }
        int[] b10 = cVar.b();
        if (z10) {
            q.g(aVar, b10[0], j10);
        } else {
            q.f(aVar, b10[1] + 1, j10);
            int i11 = 0;
            for (int length = j10.length - 1; i11 < length; length--) {
                int i12 = j10[i11];
                j10[i11] = j10[length];
                j10[length] = i12;
                i11++;
            }
        }
        int i13 = z10 ? 16 : 15;
        float d10 = ((float) q3.a.d(j10)) / ((float) i13);
        int[] n10 = n();
        int[] l10 = l();
        float[] o10 = o();
        float[] m10 = m();
        for (int i14 = 0; i14 < j10.length; i14++) {
            float f10 = ((float) j10[i14]) / d10;
            int i15 = (int) (0.5f + f10);
            if (i15 <= 0) {
                i15 = 1;
            } else if (i15 > 8) {
                i15 = 8;
            }
            int i16 = i14 / 2;
            if ((i14 & 1) == 0) {
                n10[i16] = i15;
                o10[i16] = f10 - ((float) i15);
            } else {
                l10[i16] = i15;
                m10[i16] = f10 - ((float) i15);
            }
        }
        t(z10, i13);
        int i17 = 0;
        int i18 = 0;
        for (int length2 = n10.length - 1; length2 >= 0; length2--) {
            int i19 = n10[length2];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = 0;
        int i21 = 0;
        for (int length3 = l10.length - 1; length3 >= 0; length3--) {
            int i22 = l10[length3];
            i20 = (i20 * 9) + i22;
            i21 += i22;
        }
        int i23 = i17 + (i20 * 3);
        if (z10) {
            if ((i18 & 1) != 0 || i18 > 12 || i18 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i24 = (12 - i18) / 2;
            int i25 = f27299q[i24];
            return new b((f.b(n10, i25, false) * f27295m[i24]) + f.b(l10, 9 - i25, true) + f27297o[i24], i23);
        } else if ((i21 & 1) != 0 || i21 > 10 || i21 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i26 = (10 - i21) / 2;
            int i27 = f27300r[i26];
            return new b((f.b(l10, 9 - i27, false) * f27296n[i26]) + f.b(n10, i27, true) + f27298p[i26], i23);
        }
    }

    private d x(com.google.zxing.common.a aVar, boolean z10, int i10, Map<DecodeHintType, ?> map) {
        try {
            int[] y10 = y(aVar, z10);
            c z11 = z(aVar, i10, z10, y10);
            m mVar = map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (mVar != null) {
                float f10 = ((float) (y10[0] + y10[1])) / 2.0f;
                if (z10) {
                    f10 = ((float) (aVar.n() - 1)) - f10;
                }
                mVar.a(new l(f10, (float) i10));
            }
            b w10 = w(aVar, z11, true);
            b w11 = w(aVar, z11, false);
            return new d((w10.b() * 1597) + w11.b(), w10.a() + (w11.a() * 4), z11);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private int[] y(com.google.zxing.common.a aVar, boolean z10) throws NotFoundException {
        int[] k10 = k();
        k10[0] = 0;
        k10[1] = 0;
        k10[2] = 0;
        k10[3] = 0;
        int n10 = aVar.n();
        int i10 = 0;
        boolean z11 = false;
        while (i10 < n10) {
            z11 = !aVar.i(i10);
            if (z10 == z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < n10) {
            if (aVar.i(i10) != z11) {
                k10[i11] = k10[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else if (a.q(k10)) {
                    return new int[]{i12, i10};
                } else {
                    i12 += k10[0] + k10[1];
                    k10[0] = k10[2];
                    k10[1] = k10[3];
                    k10[2] = 0;
                    k10[3] = 0;
                    i11--;
                }
                k10[i11] = 1;
                z11 = !z11;
            }
            i10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private c z(com.google.zxing.common.a aVar, int i10, boolean z10, int[] iArr) throws NotFoundException {
        int i11;
        int i12;
        boolean i13 = aVar.i(iArr[0]);
        int i14 = iArr[0] - 1;
        while (i14 >= 0 && i13 != aVar.i(i14)) {
            i14--;
        }
        int i15 = i14 + 1;
        int[] k10 = k();
        System.arraycopy(k10, 0, k10, 1, k10.length - 1);
        k10[0] = iArr[0] - i15;
        int r10 = a.r(k10, f27301s);
        int i16 = iArr[1];
        if (z10) {
            i11 = (aVar.n() - 1) - i16;
            i12 = (aVar.n() - 1) - i15;
        } else {
            i11 = i16;
            i12 = i15;
        }
        return new c(r10, new int[]{i15, iArr[1]}, i12, i11, i10);
    }

    public k b(int i10, com.google.zxing.common.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        s(this.f27302k, x(aVar, false, i10, map));
        aVar.r();
        s(this.f27303l, x(aVar, true, i10, map));
        aVar.r();
        for (d next : this.f27302k) {
            if (next.c() > 1) {
                for (d next2 : this.f27303l) {
                    if (next2.c() > 1 && u(next, next2)) {
                        return v(next, next2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public void reset() {
        this.f27302k.clear();
        this.f27303l.clear();
    }
}
