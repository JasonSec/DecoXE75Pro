package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class d1 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final d1 zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private q2 zbg;
    private boolean zbh;
    private h4 zbi;
    private g4 zbj;
    private d2 zbk;
    private int zbl;
    private byte zbm = 2;

    static {
        d1 d1Var = new d1();
        zbb = d1Var;
        zbuk.zbD(d1.class, d1Var);
    }

    private d1() {
    }

    public static b1 b() {
        return (b1) zbb.zbq();
    }

    static /* synthetic */ void d(d1 d1Var, g4 g4Var) {
        g4Var.getClass();
        d1Var.zbj = g4Var;
        d1Var.zbd |= 8;
    }

    static /* synthetic */ void e(d1 d1Var, q2 q2Var) {
        q2Var.getClass();
        d1Var.zbg = q2Var;
        d1Var.zbd |= 1;
    }

    public final int a() {
        return this.zbl;
    }

    public final boolean f() {
        if (this.zbe == 6) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    public final boolean g() {
        if (this.zbe == 5) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbm);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဉ\u0002\u0005:\u0000\u0006:\u0000\u0007ဉ\u0004\bင\u0005", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", "zbj", "zbi", "zbk", "zbl"});
        } else if (i11 == 3) {
            return new d1();
        } else {
            if (i11 == 4) {
                return new b1((a1) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbm = b10;
            return null;
        }
    }

    public final boolean zbi() {
        return (this.zbd & 32) != 0;
    }
}
