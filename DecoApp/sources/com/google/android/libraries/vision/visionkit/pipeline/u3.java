package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbut;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvy;
import java.util.List;

public final class u3 extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final u3 zbb;
    private int zbd;
    private int zbe;
    private String zbf = "";
    private zbut zbg = zbuk.zby();

    static {
        u3 u3Var = new u3();
        zbb = u3Var;
        zbuk.zbD(u3.class, u3Var);
    }

    private u3() {
    }

    public static u3 c(byte[] bArr, zbtu zbtu) throws zbuw {
        return (u3) zbuk.zbu(zbb, bArr, zbtu);
    }

    public final int a() {
        return this.zbe;
    }

    public final String d() {
        return this.zbf;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", e.class});
        } else if (i11 == 3) {
            return new u3();
        } else {
            if (i11 == 4) {
                return new t3((s3) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }

    public final List zbf() {
        return this.zbg;
    }
}
