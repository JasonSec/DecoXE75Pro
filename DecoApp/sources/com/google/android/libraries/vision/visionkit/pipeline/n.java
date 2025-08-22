package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbagf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbhg;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;

public final class n extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final n zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private boolean zbg;
    private zbiy zbh;
    private boolean zbi;
    private zbhg zbj;
    private float zbk;
    private boolean zbl;
    private boolean zbm;
    private int zbn = -1;
    private boolean zbo;
    private float zbp;
    private int zbq;
    private zbbq zbr;
    private byte zbs = 2;

    static {
        n nVar = new n();
        zbb = nVar;
        zbuk.zbD(n.class, nVar);
    }

    private n() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zbs);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u000e\u0001\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001м\u0000\u0002ဉ\u0001\u0003ဉ\u0003\u0004ဇ\u0006\u0005င\u0007\u0006ဇ\b\u0007ဇ\u0000\bခ\t\tင\n\nဇ\u0002\u000bဉ\u000b\fခ\u0004\rဇ\u0005\u000e<\u0000", new Object[]{"zbf", "zbe", "zbd", zbagf.class, "zbh", "zbj", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbi", "zbr", "zbk", "zbl", zbcz.class});
        } else if (i11 == 3) {
            return new n();
        } else {
            if (i11 == 4) {
                return new m((l) null);
            }
            if (i11 == 5) {
                return zbb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zbs = b10;
            return null;
        }
    }
}
