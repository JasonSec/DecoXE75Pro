package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zblo;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbny;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class n0 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final n0 zbb;
    private int zbd;
    private zblo zbe;
    private zbny zbf;
    private boolean zbg;
    private String zbh = "";
    private byte zbi = 2;

    static {
        n0 n0Var = new n0();
        zbb = n0Var;
        zbuk.zbD(n0.class, n0Var);
    }

    private n0() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new n0();
        } else {
            if (i11 == 4) {
                return new m0((l0) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbi = b10;
            return null;
        }
    }
}
