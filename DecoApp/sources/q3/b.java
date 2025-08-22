package q3;

import com.google.zxing.NotFoundException;
import com.google.zxing.l;

@Deprecated
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static final int f34705b = 32;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f34706a;

    public b(com.google.zxing.common.b bVar) {
        this.f34706a = bVar;
    }

    private int[] a(int i10, int i11, int i12, int i13, boolean z10) {
        int i14 = (i12 + i13) / 2;
        int i15 = i14;
        while (i15 >= i12) {
            com.google.zxing.common.b bVar = this.f34706a;
            if (!z10 ? !bVar.f(i10, i15) : !bVar.f(i15, i10)) {
                int i16 = i15;
                while (true) {
                    i16--;
                    if (i16 < i12) {
                        break;
                    }
                    com.google.zxing.common.b bVar2 = this.f34706a;
                    if (z10) {
                        if (bVar2.f(i16, i10)) {
                            break;
                        }
                    } else if (bVar2.f(i10, i16)) {
                        break;
                    }
                }
                int i17 = i15 - i16;
                if (i16 < i12 || i17 > i11) {
                    break;
                }
                i15 = i16;
            } else {
                i15--;
            }
        }
        int i18 = i15 + 1;
        while (i14 < i13) {
            com.google.zxing.common.b bVar3 = this.f34706a;
            if (!z10 ? !bVar3.f(i10, i14) : !bVar3.f(i14, i10)) {
                int i19 = i14;
                while (true) {
                    i19++;
                    if (i19 >= i13) {
                        break;
                    }
                    com.google.zxing.common.b bVar4 = this.f34706a;
                    if (z10) {
                        if (bVar4.f(i19, i10)) {
                            break;
                        }
                    } else if (bVar4.f(i10, i19)) {
                        break;
                    }
                }
                int i20 = i19 - i14;
                if (i19 >= i13 || i20 > i11) {
                    break;
                }
                i14 = i19;
            } else {
                i14++;
            }
        }
        int i21 = i14 - 1;
        if (i21 <= i18) {
            return null;
        }
        return new int[]{i18, i21};
    }

    private l c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) throws NotFoundException {
        boolean z10;
        int i19;
        int i20;
        int i21;
        int i22;
        b bVar;
        int i23 = i10;
        int i24 = i14;
        int[] iArr = null;
        int i25 = i17;
        int i26 = i23;
        int i27 = i24;
        while (i27 < i25 && i27 >= i16 && i26 < i13 && i26 >= i12) {
            if (i11 == 0) {
                z10 = true;
                bVar = this;
                i22 = i27;
                i21 = i18;
                i20 = i12;
                i19 = i13;
            } else {
                z10 = false;
                bVar = this;
                i22 = i26;
                i21 = i18;
                i20 = i16;
                i19 = i17;
            }
            int[] a10 = bVar.a(i22, i21, i20, i19, z10);
            if (a10 != null) {
                i27 += i15;
                i26 += i11;
                iArr = a10;
            } else if (iArr != null) {
                char c10 = 0;
                if (i11 == 0) {
                    int i28 = i27 - i15;
                    int i29 = iArr[0];
                    if (i29 >= i23) {
                        return new l((float) iArr[1], (float) i28);
                    }
                    if (iArr[1] <= i23) {
                        return new l((float) i29, (float) i28);
                    }
                    if (i15 <= 0) {
                        c10 = 1;
                    }
                    return new l((float) iArr[c10], (float) i28);
                }
                int i30 = i26 - i11;
                int i31 = iArr[0];
                if (i31 >= i24) {
                    return new l((float) i30, (float) iArr[1]);
                }
                if (iArr[1] <= i24) {
                    return new l((float) i30, (float) i31);
                }
                float f10 = (float) i30;
                if (i11 >= 0) {
                    c10 = 1;
                }
                return new l(f10, (float) iArr[c10]);
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public l[] b() throws NotFoundException {
        int i10 = this.f34706a.i();
        int n10 = this.f34706a.n();
        int i11 = i10 / 2;
        int i12 = n10 / 2;
        int max = Math.max(1, i10 / 256);
        int i13 = -max;
        int i14 = i12 / 2;
        int i15 = i12;
        int i16 = n10;
        int i17 = i11;
        int i18 = i13;
        int i19 = i10;
        int i20 = max;
        int max2 = Math.max(1, n10 / 256);
        int i21 = -max2;
        int d10 = ((int) c(i15, 0, 0, i16, i17, i13, 0, i19, i14).d()) - 1;
        int i22 = max2;
        int i23 = i11 / 2;
        l c10 = c(i15, i21, 0, i16, i17, 0, d10, i19, i23);
        int c11 = ((int) c10.c()) - 1;
        l c12 = c(i15, i22, c11, i16, i17, 0, d10, i19, i23);
        int c13 = ((int) c12.c()) + 1;
        l c14 = c(i15, 0, c11, c13, i17, i20, d10, i19, i14);
        return new l[]{c(i15, 0, c11, c13, i17, i18, d10, ((int) c14.d()) + 1, i12 / 4), c10, c12, c14};
    }
}
