package com.google.zxing.oned.rss.expanded;

import com.google.mlkit.common.MlKitException;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.oned.q;
import com.google.zxing.oned.rss.a;
import com.google.zxing.oned.rss.b;
import com.google.zxing.oned.rss.c;
import com.google.zxing.oned.rss.expanded.decoders.j;
import com.google.zxing.oned.rss.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xbill.DNS.WKSRecord;

public final class d extends a {
    private static final int A = 11;

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f27311o = {7, 5, 4, 3, 1};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f27312p = {4, 20, 52, 104, 204};

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f27313q = {0, 348, 1388, 2948, 3988};

    /* renamed from: r  reason: collision with root package name */
    private static final int[][] f27314r = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: s  reason: collision with root package name */
    private static final int[][] f27315s = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, WKSRecord.Service.PROFILE, 197, 169, 85, 44, WKSRecord.Service.CISCO_SYS}, new int[]{185, WKSRecord.Service.STATSRV, 188, WKSRecord.Service.BL_IDM, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, WKSRecord.Service.NETBIOS_DGM, 203, tj.a.B, WKSRecord.Service.NETBIOS_SSN, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, WKSRecord.Service.NETBIOS_NS, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{WKSRecord.Service.INGRES_NET, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, tj.a.L, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{tj.a.K, 61, 183, 127, tj.a.A, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, WKSRecord.Service.LOC_SRV, 194, 160, 58, 174, 100, 89}};

    /* renamed from: t  reason: collision with root package name */
    private static final int f27316t = 0;

    /* renamed from: u  reason: collision with root package name */
    private static final int f27317u = 1;

    /* renamed from: v  reason: collision with root package name */
    private static final int f27318v = 2;

    /* renamed from: w  reason: collision with root package name */
    private static final int f27319w = 3;

    /* renamed from: x  reason: collision with root package name */
    private static final int f27320x = 4;

    /* renamed from: y  reason: collision with root package name */
    private static final int f27321y = 5;

    /* renamed from: z  reason: collision with root package name */
    private static final int[][] f27322z = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: k  reason: collision with root package name */
    private final List<b> f27323k = new ArrayList(11);

    /* renamed from: l  reason: collision with root package name */
    private final List<c> f27324l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final int[] f27325m = new int[2];

    /* renamed from: n  reason: collision with root package name */
    private boolean f27326n;

    private static int A(com.google.zxing.common.a aVar, int i10) {
        return aVar.i(i10) ? aVar.k(aVar.l(i10)) : aVar.l(aVar.k(i10));
    }

    private static boolean C(c cVar, boolean z10, boolean z11) {
        return cVar.c() != 0 || !z10 || !z11;
    }

    private static boolean D(Iterable<b> iterable, Iterable<c> iterable2) {
        boolean z10;
        boolean z11;
        Iterator<c> it2 = iterable2.iterator();
        do {
            z10 = false;
            if (it2.hasNext()) {
                c next = it2.next();
                Iterator<b> it3 = iterable.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z10 = true;
                        continue;
                        break;
                    }
                    b next2 = it3.next();
                    Iterator<b> it4 = next.a().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (next2.equals(it4.next())) {
                                z11 = true;
                                continue;
                                break;
                            }
                        } else {
                            z11 = false;
                            continue;
                            break;
                        }
                    }
                    if (!z11) {
                        continue;
                        break;
                    }
                }
            } else {
                return false;
            }
        } while (!z10);
        return true;
    }

    private static boolean E(List<b> list) {
        boolean z10;
        for (int[] iArr : f27322z) {
            if (list.size() <= iArr.length) {
                int i10 = 0;
                while (true) {
                    if (i10 >= list.size()) {
                        z10 = true;
                        break;
                    } else if (list.get(i10).b().c() != iArr[i10]) {
                        z10 = false;
                        break;
                    } else {
                        i10++;
                    }
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    private c F(com.google.zxing.common.a aVar, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        if (z10) {
            int i14 = this.f27325m[0] - 1;
            while (i14 >= 0 && !aVar.i(i14)) {
                i14--;
            }
            int i15 = i14 + 1;
            int[] iArr = this.f27325m;
            i13 = iArr[0] - i15;
            i11 = iArr[1];
            i12 = i15;
        } else {
            int[] iArr2 = this.f27325m;
            int i16 = iArr2[0];
            int l10 = aVar.l(iArr2[1] + 1);
            i11 = l10;
            i12 = i16;
            i13 = l10 - this.f27325m[1];
        }
        int[] k10 = k();
        System.arraycopy(k10, 0, k10, 1, k10.length - 1);
        k10[0] = i13;
        try {
            return new c(a.r(k10, f27314r), new int[]{i12, i11}, i12, i11, i10);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private static void G(List<b> list, List<c> list2) {
        boolean z10;
        Iterator<c> it2 = list2.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (next.a().size() != list.size()) {
                Iterator<b> it3 = next.a().iterator();
                while (true) {
                    z10 = true;
                    if (!it3.hasNext()) {
                        break;
                    }
                    b next2 = it3.next();
                    Iterator<b> it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (next2.equals(it4.next())) {
                                continue;
                                break;
                            }
                        } else {
                            z10 = false;
                            continue;
                            break;
                        }
                    }
                    if (!z10) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    it2.remove();
                }
            }
        }
    }

    private static void I(int[] iArr) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length / 2; i10++) {
            int i11 = iArr[i10];
            int i12 = (length - i10) - 1;
            iArr[i10] = iArr[i12];
            iArr[i12] = i11;
        }
    }

    private void J(int i10, boolean z10) {
        boolean z11 = false;
        int i11 = 0;
        boolean z12 = false;
        while (true) {
            if (i11 >= this.f27324l.size()) {
                break;
            }
            c cVar = this.f27324l.get(i11);
            if (cVar.b() > i10) {
                z11 = cVar.c(this.f27323k);
                break;
            } else {
                z12 = cVar.c(this.f27323k);
                i11++;
            }
        }
        if (!z11 && !z12 && !D(this.f27323k, this.f27324l)) {
            this.f27324l.add(i11, new c(this.f27323k, i10, z10));
            G(this.f27323k, this.f27324l);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void s(int r11) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            int[] r0 = r10.n()
            int r0 = q3.a.d(r0)
            int[] r1 = r10.l()
            int r1 = q3.a.d(r1)
            r2 = 4
            r3 = 1
            r4 = 0
            r5 = 13
            if (r0 <= r5) goto L_0x001a
            r7 = r3
            r6 = r4
            goto L_0x0021
        L_0x001a:
            if (r0 >= r2) goto L_0x001f
            r6 = r3
            r7 = r4
            goto L_0x0021
        L_0x001f:
            r6 = r4
            r7 = r6
        L_0x0021:
            if (r1 <= r5) goto L_0x0026
            r5 = r3
            r2 = r4
            goto L_0x002d
        L_0x0026:
            if (r1 >= r2) goto L_0x002b
            r2 = r3
            r5 = r4
            goto L_0x002d
        L_0x002b:
            r2 = r4
            r5 = r2
        L_0x002d:
            int r8 = r0 + r1
            int r8 = r8 - r11
            r11 = r0 & 1
            if (r11 != r3) goto L_0x0036
            r11 = r3
            goto L_0x0037
        L_0x0036:
            r11 = r4
        L_0x0037:
            r9 = r1 & 1
            if (r9 != 0) goto L_0x003c
            r4 = r3
        L_0x003c:
            if (r8 != r3) goto L_0x0053
            if (r11 == 0) goto L_0x0049
            if (r4 != 0) goto L_0x0044
            r7 = r3
            goto L_0x004c
        L_0x0044:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0049:
            if (r4 == 0) goto L_0x004e
            r5 = r3
        L_0x004c:
            r3 = r6
            goto L_0x007e
        L_0x004e:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0053:
            r9 = -1
            if (r8 != r9) goto L_0x0069
            if (r11 == 0) goto L_0x0060
            if (r4 != 0) goto L_0x005b
            goto L_0x007e
        L_0x005b:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0060:
            if (r4 == 0) goto L_0x0064
            r2 = r3
            goto L_0x004c
        L_0x0064:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0069:
            if (r8 != 0) goto L_0x00c8
            if (r11 == 0) goto L_0x007b
            if (r4 == 0) goto L_0x0076
            if (r0 >= r1) goto L_0x0073
            r5 = r3
            goto L_0x007e
        L_0x0073:
            r2 = r3
            r7 = r2
            goto L_0x004c
        L_0x0076:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x007b:
            if (r4 != 0) goto L_0x00c3
            goto L_0x004c
        L_0x007e:
            if (r3 == 0) goto L_0x0093
            if (r7 != 0) goto L_0x008e
            int[] r11 = r10.n()
            float[] r0 = r10.o()
            com.google.zxing.oned.rss.a.p(r11, r0)
            goto L_0x0093
        L_0x008e:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0093:
            if (r7 == 0) goto L_0x00a0
            int[] r11 = r10.n()
            float[] r0 = r10.o()
            com.google.zxing.oned.rss.a.i(r11, r0)
        L_0x00a0:
            if (r2 == 0) goto L_0x00b5
            if (r5 != 0) goto L_0x00b0
            int[] r11 = r10.l()
            float[] r0 = r10.o()
            com.google.zxing.oned.rss.a.p(r11, r0)
            goto L_0x00b5
        L_0x00b0:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00b5:
            if (r5 == 0) goto L_0x00c2
            int[] r11 = r10.l()
            float[] r0 = r10.m()
            com.google.zxing.oned.rss.a.i(r11, r0)
        L_0x00c2:
            return
        L_0x00c3:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00c8:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.d.s(int):void");
    }

    private boolean t() {
        b bVar = this.f27323k.get(0);
        b c10 = bVar.c();
        b d10 = bVar.d();
        if (d10 == null) {
            return false;
        }
        int a10 = d10.a();
        int i10 = 2;
        for (int i11 = 1; i11 < this.f27323k.size(); i11++) {
            b bVar2 = this.f27323k.get(i11);
            a10 += bVar2.c().a();
            i10++;
            b d11 = bVar2.d();
            if (d11 != null) {
                a10 += d11.a();
                i10++;
            }
        }
        return ((i10 + -4) * 211) + (a10 % 211) == c10.b();
    }

    private List<b> u(List<c> list, int i10) throws NotFoundException {
        while (i10 < this.f27324l.size()) {
            c cVar = this.f27324l.get(i10);
            this.f27323k.clear();
            for (c a10 : list) {
                this.f27323k.addAll(a10.a());
            }
            this.f27323k.addAll(cVar.a());
            if (!E(this.f27323k)) {
                i10++;
            } else if (t()) {
                return this.f27323k;
            } else {
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return u(arrayList, i10 + 1);
                } catch (NotFoundException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private List<b> v(boolean z10) {
        List<b> list = null;
        if (this.f27324l.size() > 25) {
            this.f27324l.clear();
            return null;
        }
        this.f27323k.clear();
        if (z10) {
            Collections.reverse(this.f27324l);
        }
        try {
            list = u(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z10) {
            Collections.reverse(this.f27324l);
        }
        return list;
    }

    static k w(List<b> list) throws NotFoundException, FormatException {
        String d10 = j.a(a.a(list)).d();
        l[] a10 = list.get(0).b().a();
        l[] a11 = list.get(list.size() - 1).b().a();
        return new k(d10, (byte[]) null, new l[]{a10[0], a10[1], a11[0], a11[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    private void z(com.google.zxing.common.a aVar, List<b> list, int i10) throws NotFoundException {
        int[] k10 = k();
        k10[0] = 0;
        k10[1] = 0;
        k10[2] = 0;
        k10[3] = 0;
        int n10 = aVar.n();
        if (i10 < 0) {
            i10 = list.isEmpty() ? 0 : list.get(list.size() - 1).b().b()[1];
        }
        boolean z10 = list.size() % 2 != 0;
        if (this.f27326n) {
            z10 = !z10;
        }
        boolean z11 = false;
        while (i10 < n10) {
            z11 = !aVar.i(i10);
            if (!z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        boolean z12 = z11;
        int i12 = i10;
        while (i10 < n10) {
            if (aVar.i(i10) != z12) {
                k10[i11] = k10[i11] + 1;
            } else {
                if (i11 == 3) {
                    if (z10) {
                        I(k10);
                    }
                    if (a.q(k10)) {
                        int[] iArr = this.f27325m;
                        iArr[0] = i12;
                        iArr[1] = i10;
                        return;
                    }
                    if (z10) {
                        I(k10);
                    }
                    i12 += k10[0] + k10[1];
                    k10[0] = k10[2];
                    k10[1] = k10[3];
                    k10[2] = 0;
                    k10[3] = 0;
                    i11--;
                } else {
                    i11++;
                }
                k10[i11] = 1;
                z12 = !z12;
            }
            i10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: package-private */
    public List<c> B() {
        return this.f27324l;
    }

    /* access modifiers changed from: package-private */
    public b H(com.google.zxing.common.a aVar, List<b> list, int i10) throws NotFoundException {
        c F;
        b bVar;
        boolean z10 = list.size() % 2 == 0;
        if (this.f27326n) {
            z10 = !z10;
        }
        int i11 = -1;
        boolean z11 = true;
        do {
            z(aVar, list, i11);
            F = F(aVar, i10, z10);
            if (F == null) {
                i11 = A(aVar, this.f27325m[0]);
                continue;
            } else {
                z11 = false;
                continue;
            }
        } while (z11);
        b x10 = x(aVar, F, z10, true);
        if (list.isEmpty() || !list.get(list.size() - 1).g()) {
            try {
                bVar = x(aVar, F, z10, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new b(x10, bVar, F, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public k b(int i10, com.google.zxing.common.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f27323k.clear();
        this.f27326n = false;
        try {
            return w(y(i10, aVar));
        } catch (NotFoundException unused) {
            this.f27323k.clear();
            this.f27326n = true;
            return w(y(i10, aVar));
        }
    }

    public void reset() {
        this.f27323k.clear();
        this.f27324l.clear();
    }

    /* access modifiers changed from: package-private */
    public b x(com.google.zxing.common.a aVar, c cVar, boolean z10, boolean z11) throws NotFoundException {
        com.google.zxing.common.a aVar2 = aVar;
        int[] j10 = j();
        for (int i10 = 0; i10 < j10.length; i10++) {
            j10[i10] = 0;
        }
        int[] b10 = cVar.b();
        if (z11) {
            q.g(aVar, b10[0], j10);
        } else {
            q.f(aVar, b10[1], j10);
            int i11 = 0;
            for (int length = j10.length - 1; i11 < length; length--) {
                int i12 = j10[i11];
                j10[i11] = j10[length];
                j10[length] = i12;
                i11++;
            }
        }
        float d10 = ((float) q3.a.d(j10)) / 17.0f;
        float f10 = ((float) (cVar.b()[1] - cVar.b()[0])) / 15.0f;
        if (Math.abs(d10 - f10) / f10 <= 0.3f) {
            int[] n10 = n();
            int[] l10 = l();
            float[] o10 = o();
            float[] m10 = m();
            for (int i13 = 0; i13 < j10.length; i13++) {
                float f11 = (((float) j10[i13]) * 1.0f) / d10;
                int i14 = (int) (0.5f + f11);
                if (i14 <= 0) {
                    if (f11 >= 0.3f) {
                        i14 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i14 > 8) {
                    if (f11 <= 8.7f) {
                        i14 = 8;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i15 = i13 / 2;
                if ((i13 & 1) == 0) {
                    n10[i15] = i14;
                    o10[i15] = f11 - ((float) i14);
                } else {
                    l10[i15] = i14;
                    m10[i15] = f11 - ((float) i14);
                }
            }
            s(17);
            int c10 = (((cVar.c() * 4) + (z10 ? 0 : 2)) + (z11 ^ true ? 1 : 0)) - 1;
            int i16 = 0;
            int i17 = 0;
            for (int length2 = n10.length - 1; length2 >= 0; length2--) {
                if (C(cVar, z10, z11)) {
                    i16 += n10[length2] * f27315s[c10][length2 * 2];
                }
                i17 += n10[length2];
            }
            int i18 = 0;
            for (int length3 = l10.length - 1; length3 >= 0; length3--) {
                if (C(cVar, z10, z11)) {
                    i18 += l10[length3] * f27315s[c10][(length3 * 2) + 1];
                }
            }
            int i19 = i16 + i18;
            if ((i17 & 1) != 0 || i17 > 13 || i17 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i20 = (13 - i17) / 2;
            int i21 = f27311o[i20];
            return new b((f.b(n10, i21, true) * f27312p[i20]) + f.b(l10, 9 - i21, false) + f27313q[i20], i19);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: package-private */
    public List<b> y(int i10, com.google.zxing.common.a aVar) throws NotFoundException {
        boolean z10 = false;
        while (!z10) {
            try {
                List<b> list = this.f27323k;
                list.add(H(aVar, list, i10));
            } catch (NotFoundException e10) {
                if (!this.f27323k.isEmpty()) {
                    z10 = true;
                } else {
                    throw e10;
                }
            }
        }
        if (t()) {
            return this.f27323k;
        }
        boolean z11 = !this.f27324l.isEmpty();
        J(i10, false);
        if (z11) {
            List<b> v10 = v(false);
            if (v10 != null) {
                return v10;
            }
            List<b> v11 = v(true);
            if (v11 != null) {
                return v11;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
