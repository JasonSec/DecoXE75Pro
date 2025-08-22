package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class zbwb implements zbwj {
    private final zbvx zba;
    private final zbxa zbb;
    private final boolean zbc;
    private final zbtv zbd;

    private zbwb(zbxa zbxa, zbtv zbtv, zbvx zbvx) {
        this.zbb = zbxa;
        this.zbc = zbtv.zbg(zbvx);
        this.zbd = zbtv;
        this.zba = zbvx;
    }

    static zbwb zbc(zbxa zbxa, zbtv zbtv, zbvx zbvx) {
        return new zbwb(zbxa, zbtv, zbvx);
    }

    public final int zba(Object obj) {
        zbxa zbxa = this.zbb;
        int zbb2 = zbxa.zbb(zbxa.zbd(obj));
        return this.zbc ? zbb2 + this.zbd.zbb(obj).zbc() : zbb2;
    }

    public final int zbb(Object obj) {
        int hashCode = this.zbb.zbd(obj).hashCode();
        return this.zbc ? (hashCode * 53) + this.zbd.zbb(obj).zba.hashCode() : hashCode;
    }

    public final Object zbe() {
        zbvx zbvx = this.zba;
        return zbvx instanceof zbuk ? ((zbuk) zbvx).zbt() : zbvx.zbJ().zbl();
    }

    public final void zbf(Object obj) {
        this.zbb.zbh(obj);
        this.zbd.zbe(obj);
    }

    public final void zbg(Object obj, Object obj2) {
        zbwl.zbD(this.zbb, obj, obj2);
        if (this.zbc) {
            zbwl.zbC(this.zbd, obj, obj2);
        }
    }

    public final void zbh(Object obj, byte[] bArr, int i10, int i11, zbst zbst) throws IOException {
        zbuk zbuk = (zbuk) obj;
        zbxb zbxb = zbuk.zbc;
        if (zbxb == zbxb.zbc()) {
            zbxb = zbxb.zbf();
            zbuk.zbc = zbxb;
        }
        zbtz zbf = ((zbug) obj).zbf();
        Object obj2 = null;
        while (i10 < i11) {
            int zbj = zbsu.zbj(bArr, i10, zbst);
            int i12 = zbst.zba;
            if (i12 == 11) {
                int i13 = 0;
                zbth zbth = null;
                while (zbj < i11) {
                    zbj = zbsu.zbj(bArr, zbj, zbst);
                    int i14 = zbst.zba;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3) {
                            if (obj2 != null) {
                                zbui zbui = (zbui) obj2;
                                zbj = zbsu.zbd(zbwg.zba().zbb(zbui.zbc.getClass()), bArr, zbj, i11, zbst);
                                zbf.zbj(zbui.zbd, zbst.zbc);
                            } else if (i16 == 2) {
                                zbj = zbsu.zba(bArr, zbj, zbst);
                                zbth = (zbth) zbst.zbc;
                            }
                        }
                    } else if (i16 == 0) {
                        zbj = zbsu.zbj(bArr, zbj, zbst);
                        i13 = zbst.zba;
                        obj2 = this.zbd.zbd(zbst.zbd, this.zba, i13);
                    }
                    if (i14 == 12) {
                        break;
                    }
                    zbj = zbsu.zbp(i14, bArr, zbj, i11, zbst);
                }
                if (zbth != null) {
                    zbxb.zbj((i13 << 3) | 2, zbth);
                }
                i10 = zbj;
            } else if ((i12 & 7) == 2) {
                Object zbd2 = this.zbd.zbd(zbst.zbd, this.zba, i12 >>> 3);
                if (zbd2 != null) {
                    zbui zbui2 = (zbui) zbd2;
                    i10 = zbsu.zbd(zbwg.zba().zbb(zbui2.zbc.getClass()), bArr, zbj, i11, zbst);
                    zbf.zbj(zbui2.zbd, zbst.zbc);
                } else {
                    i10 = zbsu.zbi(i12, bArr, zbj, i11, zbxb, zbst);
                }
                obj2 = zbd2;
            } else {
                i10 = zbsu.zbp(i12, bArr, zbj, i11, zbst);
            }
        }
        if (i10 != i11) {
            throw zbuw.zbe();
        }
    }

    public final void zbi(Object obj, zbxs zbxs) throws IOException {
        Iterator zbg = this.zbd.zbb(obj).zbg();
        while (zbg.hasNext()) {
            Map.Entry entry = (Map.Entry) zbg.next();
            zbty zbty = (zbty) entry.getKey();
            if (zbty.zbe() == zbxr.MESSAGE) {
                zbty.zbg();
                zbty.zbf();
                boolean z10 = entry instanceof zbuz;
                zbty.zba();
                zbxs.zbx(32149011, z10 ? ((zbuz) entry).zba().zbb() : entry.getValue());
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zbxa zbxa = this.zbb;
        zbxa.zbk(zbxa.zbd(obj), zbxs);
    }

    public final boolean zbj(Object obj, Object obj2) {
        if (!this.zbb.zbd(obj).equals(this.zbb.zbd(obj2))) {
            return false;
        }
        if (this.zbc) {
            return this.zbd.zbb(obj).equals(this.zbd.zbb(obj2));
        }
        return true;
    }

    public final boolean zbk(Object obj) {
        return this.zbd.zbb(obj).zbm();
    }
}
