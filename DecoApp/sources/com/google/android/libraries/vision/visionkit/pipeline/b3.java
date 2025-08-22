package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbagf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class b3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final b3 zbb;
    private int zbd;
    private zbbk zbe;
    private zbiy zbf;
    private zbagf zbg;
    private zbiy zbh;
    private byte zbi = 2;

    static {
        b3 b3Var = new b3();
        zbb = b3Var;
        zbuk.zbD(b3.class, b3Var);
    }

    private b3() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbi);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        } else if (i11 == 3) {
            return new b3();
        } else {
            if (i11 == 4) {
                return new a3((z2) null);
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
