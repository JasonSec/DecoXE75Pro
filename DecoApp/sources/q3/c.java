package q3;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;

public final class c {

    /* renamed from: h  reason: collision with root package name */
    private static final int f34707h = 10;

    /* renamed from: i  reason: collision with root package name */
    private static final int f34708i = 1;

    /* renamed from: a  reason: collision with root package name */
    private final b f34709a;

    /* renamed from: b  reason: collision with root package name */
    private final int f34710b;

    /* renamed from: c  reason: collision with root package name */
    private final int f34711c;

    /* renamed from: d  reason: collision with root package name */
    private final int f34712d;

    /* renamed from: e  reason: collision with root package name */
    private final int f34713e;

    /* renamed from: f  reason: collision with root package name */
    private final int f34714f;

    /* renamed from: g  reason: collision with root package name */
    private final int f34715g;

    public c(b bVar) throws NotFoundException {
        this(bVar, 10, bVar.n() / 2, bVar.i() / 2);
    }

    public c(b bVar, int i10, int i11, int i12) throws NotFoundException {
        this.f34709a = bVar;
        int i13 = bVar.i();
        this.f34710b = i13;
        int n10 = bVar.n();
        this.f34711c = n10;
        int i14 = i10 / 2;
        int i15 = i11 - i14;
        this.f34712d = i15;
        int i16 = i11 + i14;
        this.f34713e = i16;
        int i17 = i12 - i14;
        this.f34715g = i17;
        int i18 = i12 + i14;
        this.f34714f = i18;
        if (i17 < 0 || i15 < 0 || i18 >= i13 || i16 >= n10) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private l[] a(l lVar, l lVar2, l lVar3, l lVar4) {
        float c10 = lVar.c();
        float d10 = lVar.d();
        float c11 = lVar2.c();
        float d11 = lVar2.d();
        float c12 = lVar3.c();
        float d12 = lVar3.d();
        float c13 = lVar4.c();
        float d13 = lVar4.d();
        if (c10 < ((float) this.f34711c) / 2.0f) {
            return new l[]{new l(c13 - 1.0f, d13 + 1.0f), new l(c11 + 1.0f, d11 + 1.0f), new l(c12 - 1.0f, d12 - 1.0f), new l(c10 + 1.0f, d10 - 1.0f)};
        }
        return new l[]{new l(c13 + 1.0f, d13 + 1.0f), new l(c11 + 1.0f, d11 - 1.0f), new l(c12 - 1.0f, d12 + 1.0f), new l(c10 - 1.0f, d10 - 1.0f)};
    }

    private boolean b(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            while (i10 <= i11) {
                if (this.f34709a.f(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (this.f34709a.f(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    private l d(float f10, float f11, float f12, float f13) {
        int c10 = a.c(a.a(f10, f11, f12, f13));
        float f14 = (float) c10;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < c10; i10++) {
            float f17 = (float) i10;
            int c11 = a.c((f17 * f15) + f10);
            int c12 = a.c((f17 * f16) + f11);
            if (this.f34709a.f(c11, c12)) {
                return new l((float) c11, (float) c12);
            }
        }
        return null;
    }

    public l[] c() throws NotFoundException {
        int i10 = this.f34712d;
        int i11 = this.f34713e;
        int i12 = this.f34715g;
        int i13 = this.f34714f;
        boolean z10 = false;
        int i14 = 1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = true;
        while (true) {
            if (!z16) {
                break;
            }
            boolean z17 = false;
            boolean z18 = true;
            while (true) {
                if ((z18 || !z11) && i11 < this.f34711c) {
                    z18 = b(i12, i13, i11, false);
                    if (z18) {
                        i11++;
                        z11 = true;
                        z17 = true;
                    } else if (!z11) {
                        i11++;
                    }
                }
            }
            if (i11 >= this.f34711c) {
                break;
            }
            boolean z19 = true;
            while (true) {
                if ((z19 || !z12) && i13 < this.f34710b) {
                    z19 = b(i10, i11, i13, true);
                    if (z19) {
                        i13++;
                        z12 = true;
                        z17 = true;
                    } else if (!z12) {
                        i13++;
                    }
                }
            }
            if (i13 >= this.f34710b) {
                break;
            }
            boolean z20 = true;
            while (true) {
                if ((z20 || !z13) && i10 >= 0) {
                    z20 = b(i12, i13, i10, false);
                    if (z20) {
                        i10--;
                        z13 = true;
                        z17 = true;
                    } else if (!z13) {
                        i10--;
                    }
                }
            }
            if (i10 < 0) {
                break;
            }
            z16 = z17;
            boolean z21 = true;
            while (true) {
                if ((z21 || !z15) && i12 >= 0) {
                    z21 = b(i10, i11, i12, true);
                    if (z21) {
                        i12--;
                        z16 = true;
                        z15 = true;
                    } else if (!z15) {
                        i12--;
                    }
                }
            }
            if (i12 < 0) {
                break;
            } else if (z16) {
                z14 = true;
            }
        }
        z10 = true;
        if (z10 || !z14) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i15 = i11 - i10;
        l lVar = null;
        int i16 = 1;
        l lVar2 = null;
        while (lVar2 == null && i16 < i15) {
            lVar2 = d((float) i10, (float) (i13 - i16), (float) (i10 + i16), (float) i13);
            i16++;
        }
        if (lVar2 != null) {
            int i17 = 1;
            l lVar3 = null;
            while (lVar3 == null && i17 < i15) {
                lVar3 = d((float) i10, (float) (i12 + i17), (float) (i10 + i17), (float) i12);
                i17++;
            }
            if (lVar3 != null) {
                int i18 = 1;
                l lVar4 = null;
                while (lVar4 == null && i18 < i15) {
                    lVar4 = d((float) i11, (float) (i12 + i18), (float) (i11 - i18), (float) i12);
                    i18++;
                }
                if (lVar4 != null) {
                    while (lVar == null && i14 < i15) {
                        lVar = d((float) i11, (float) (i13 - i14), (float) (i11 - i14), (float) i13);
                        i14++;
                    }
                    if (lVar != null) {
                        return a(lVar, lVar2, lVar4, lVar3);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
