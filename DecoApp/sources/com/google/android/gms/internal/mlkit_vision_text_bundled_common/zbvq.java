package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;

public final class zbvq {
    private final zbvp zba;
    private final Object zbb;
    private final Object zbc;

    private zbvq(zbxq zbxq, Object obj, zbxq zbxq2, Object obj2) {
        this.zba = new zbvp(zbxq, obj, zbxq2, obj2);
        this.zbb = obj;
        this.zbc = obj2;
    }

    static int zbb(zbvp zbvp, Object obj, Object obj2) {
        return zbtz.zba(zbvp.zba, 1, obj) + zbtz.zba(zbvp.zbc, 2, obj2);
    }

    public static zbvq zbd(zbxq zbxq, Object obj, zbxq zbxq2, Object obj2) {
        return new zbvq(zbxq, obj, zbxq2, obj2);
    }

    static void zbe(zbtp zbtp, zbvp zbvp, Object obj, Object obj2) throws IOException {
        zbtz.zbk(zbtp, zbvp.zba, 1, obj);
        zbtz.zbk(zbtp, zbvp.zbc, 2, obj2);
    }

    public final int zba(int i10, Object obj, Object obj2) {
        int i11 = zbtp.zbb;
        int zbb2 = zbb(this.zba, obj, obj2);
        return zbtp.zbA(i10 << 3) + zbtp.zbA(zbb2) + zbb2;
    }

    /* access modifiers changed from: package-private */
    public final zbvp zbc() {
        return this.zba;
    }
}
