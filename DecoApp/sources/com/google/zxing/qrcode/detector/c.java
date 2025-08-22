package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.common.h;
import com.google.zxing.common.j;
import com.google.zxing.l;
import com.google.zxing.m;
import java.util.Map;
import q3.a;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f27551a;

    /* renamed from: b  reason: collision with root package name */
    private m f27552b;

    public c(b bVar) {
        this.f27551a = bVar;
    }

    private float b(l lVar, l lVar2) {
        float m10 = m((int) lVar.c(), (int) lVar.d(), (int) lVar2.c(), (int) lVar2.d());
        float m11 = m((int) lVar2.c(), (int) lVar2.d(), (int) lVar.c(), (int) lVar.d());
        return Float.isNaN(m10) ? m11 / 7.0f : Float.isNaN(m11) ? m10 / 7.0f : (m10 + m11) / 14.0f;
    }

    private static int c(l lVar, l lVar2, l lVar3, float f10) throws NotFoundException {
        int c10 = ((a.c(l.b(lVar, lVar2) / f10) + a.c(l.b(lVar, lVar3) / f10)) / 2) + 7;
        int i10 = c10 & 3;
        if (i10 == 0) {
            return c10 + 1;
        }
        if (i10 == 2) {
            return c10 - 1;
        }
        if (i10 != 3) {
            return c10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static j d(l lVar, l lVar2, l lVar3, l lVar4, int i10) {
        float f10;
        float f11;
        float f12;
        float f13 = ((float) i10) - 3.5f;
        if (lVar4 != null) {
            f11 = lVar4.c();
            f10 = lVar4.d();
            f12 = f13 - 3.0f;
        } else {
            f11 = (lVar2.c() - lVar.c()) + lVar3.c();
            f10 = (lVar2.d() - lVar.d()) + lVar3.d();
            f12 = f13;
        }
        return j.b(3.5f, 3.5f, f13, 3.5f, f12, f12, 3.5f, f13, lVar.c(), lVar.d(), lVar2.c(), lVar2.d(), f11, f10, lVar3.c(), lVar3.d());
    }

    private static b k(b bVar, j jVar, int i10) throws NotFoundException {
        return h.b().d(bVar, i10, i10, jVar);
    }

    private float l(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z10;
        c cVar;
        boolean z11;
        boolean z12 = true;
        boolean z13 = Math.abs(i13 - i11) > Math.abs(i12 - i10);
        if (z13) {
            i16 = i10;
            i17 = i11;
            i14 = i12;
            i15 = i13;
        } else {
            i17 = i10;
            i16 = i11;
            i15 = i12;
            i14 = i13;
        }
        int abs = Math.abs(i15 - i17);
        int abs2 = Math.abs(i14 - i16);
        int i20 = 2;
        int i21 = (-abs) / 2;
        int i22 = -1;
        int i23 = i17 < i15 ? 1 : -1;
        if (i16 < i14) {
            i22 = 1;
        }
        int i24 = i15 + i23;
        int i25 = i17;
        int i26 = i16;
        int i27 = 0;
        while (true) {
            if (i25 == i24) {
                i18 = i24;
                i19 = i20;
                break;
            }
            int i28 = z13 ? i26 : i25;
            int i29 = z13 ? i25 : i26;
            if (i27 == z12) {
                z10 = z13;
                z11 = z12;
                i18 = i24;
                cVar = this;
            } else {
                cVar = this;
                z10 = z13;
                i18 = i24;
                z11 = false;
            }
            if (z11 == cVar.f27551a.f(i28, i29)) {
                if (i27 == 2) {
                    return a.b(i25, i26, i17, i16);
                }
                i27++;
            }
            i21 += abs2;
            if (i21 > 0) {
                if (i26 == i14) {
                    i19 = 2;
                    break;
                }
                i26 += i22;
                i21 -= abs;
            }
            i25 += i23;
            i24 = i18;
            z13 = z10;
            z12 = true;
            i20 = 2;
        }
        if (i27 == i19) {
            return a.b(i18, i14, i17, i16);
        }
        return Float.NaN;
    }

    private float m(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float l10 = l(i10, i11, i12, i13);
        int i14 = i10 - (i12 - i10);
        int i15 = 0;
        if (i14 < 0) {
            f10 = ((float) i10) / ((float) (i10 - i14));
            i14 = 0;
        } else if (i14 >= this.f27551a.n()) {
            f10 = ((float) ((this.f27551a.n() - 1) - i10)) / ((float) (i14 - i10));
            i14 = this.f27551a.n() - 1;
        } else {
            f10 = 1.0f;
        }
        float f12 = (float) i11;
        int i16 = (int) (f12 - (((float) (i13 - i11)) * f10));
        if (i16 < 0) {
            f11 = f12 / ((float) (i11 - i16));
        } else if (i16 >= this.f27551a.i()) {
            f11 = ((float) ((this.f27551a.i() - 1) - i11)) / ((float) (i16 - i11));
            i15 = this.f27551a.i() - 1;
        } else {
            i15 = i16;
            f11 = 1.0f;
        }
        return (l10 + l(i10, i11, (int) (((float) i10) + (((float) (i14 - i10)) * f11)), i15)) - 1.0f;
    }

    /* access modifiers changed from: protected */
    public final float a(l lVar, l lVar2, l lVar3) {
        return (b(lVar, lVar2) + b(lVar, lVar3)) / 2.0f;
    }

    public f e() throws NotFoundException, FormatException {
        return f((Map<DecodeHintType, ?>) null);
    }

    public final f f(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        m mVar = map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        this.f27552b = mVar;
        return j(new FinderPatternFinder(this.f27551a, mVar).f(map));
    }

    /* access modifiers changed from: protected */
    public final a g(float f10, int i10, int i11, float f11) throws NotFoundException {
        int i12 = (int) (f11 * f10);
        int max = Math.max(0, i10 - i12);
        int min = Math.min(this.f27551a.n() - 1, i10 + i12) - max;
        float f12 = 3.0f * f10;
        if (((float) min) >= f12) {
            int max2 = Math.max(0, i11 - i12);
            int min2 = Math.min(this.f27551a.i() - 1, i11 + i12) - max2;
            if (((float) min2) >= f12) {
                return new b(this.f27551a, max, max2, min, min2, f10, this.f27552b).c();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: protected */
    public final b h() {
        return this.f27551a;
    }

    /* access modifiers changed from: protected */
    public final m i() {
        return this.f27552b;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.zxing.common.f j(com.google.zxing.qrcode.detector.e r11) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r10 = this;
            com.google.zxing.qrcode.detector.d r0 = r11.b()
            com.google.zxing.qrcode.detector.d r1 = r11.c()
            com.google.zxing.qrcode.detector.d r11 = r11.a()
            float r2 = r10.a(r0, r1, r11)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 < 0) goto L_0x009e
            int r4 = c(r0, r1, r11, r2)
            com.google.zxing.qrcode.decoder.g r5 = com.google.zxing.qrcode.decoder.g.g(r4)
            int r6 = r5.e()
            int r6 = r6 + -7
            int[] r5 = r5.d()
            int r5 = r5.length
            r7 = 4
            if (r5 <= 0) goto L_0x0073
            float r5 = r1.c()
            float r8 = r0.c()
            float r5 = r5 - r8
            float r8 = r11.c()
            float r5 = r5 + r8
            float r8 = r1.d()
            float r9 = r0.d()
            float r8 = r8 - r9
            float r9 = r11.d()
            float r8 = r8 + r9
            r9 = 1077936128(0x40400000, float:3.0)
            float r6 = (float) r6
            float r9 = r9 / r6
            float r3 = r3 - r9
            float r6 = r0.c()
            float r9 = r0.c()
            float r5 = r5 - r9
            float r5 = r5 * r3
            float r6 = r6 + r5
            int r5 = (int) r6
            float r6 = r0.d()
            float r9 = r0.d()
            float r8 = r8 - r9
            float r3 = r3 * r8
            float r6 = r6 + r3
            int r3 = (int) r6
            r6 = r7
        L_0x0066:
            r8 = 16
            if (r6 > r8) goto L_0x0073
            float r8 = (float) r6
            com.google.zxing.qrcode.detector.a r2 = r10.g(r2, r5, r3, r8)     // Catch:{ NotFoundException -> 0x0070 }
            goto L_0x0074
        L_0x0070:
            int r6 = r6 << 1
            goto L_0x0066
        L_0x0073:
            r2 = 0
        L_0x0074:
            com.google.zxing.common.j r3 = d(r0, r1, r11, r2, r4)
            com.google.zxing.common.b r5 = r10.f27551a
            com.google.zxing.common.b r3 = k(r5, r3, r4)
            r4 = 3
            r5 = 2
            r6 = 0
            r8 = 1
            if (r2 != 0) goto L_0x008d
            com.google.zxing.l[] r2 = new com.google.zxing.l[r4]
            r2[r6] = r11
            r2[r8] = r0
            r2[r5] = r1
            goto L_0x0098
        L_0x008d:
            com.google.zxing.l[] r7 = new com.google.zxing.l[r7]
            r7[r6] = r11
            r7[r8] = r0
            r7[r5] = r1
            r7[r4] = r2
            r2 = r7
        L_0x0098:
            com.google.zxing.common.f r11 = new com.google.zxing.common.f
            r11.<init>(r3, r2)
            return r11
        L_0x009e:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.c.j(com.google.zxing.qrcode.detector.e):com.google.zxing.common.f");
    }
}
