package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbagf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbdy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbjb;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class o3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final o3 zbb;
    private int zbd;
    private int zbe;
    private zbagf zbf;
    private zbjb zbg;
    private zbdy zbh;
    private y4 zbi;
    private byte zbj = 2;

    static {
        o3 o3Var = new o3();
        zbb = o3Var;
        zbuk.zbD(o3.class, o3Var);
    }

    private o3() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ဉ\u0002\u0002ဉ\u0003\u0003ဌ\u0000\u0004ဉ\u0004\u0005ᐉ\u0001", new Object[]{"zbd", "zbg", "zbh", "zbe", n3.f16144a, "zbi", "zbf"});
        } else if (i11 == 3) {
            return new o3();
        } else {
            if (i11 == 4) {
                return new m3((l3) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbj = b10;
            return null;
        }
    }
}
