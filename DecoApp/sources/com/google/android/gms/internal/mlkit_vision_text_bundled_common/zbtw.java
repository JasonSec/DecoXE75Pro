package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Map;

final class zbtw extends zbtv {
    zbtw() {
    }

    /* access modifiers changed from: package-private */
    public final int zba(Map.Entry entry) {
        zbuh zbuh = (zbuh) entry.getKey();
        return 32149011;
    }

    /* access modifiers changed from: package-private */
    public final zbtz zbb(Object obj) {
        return ((zbug) obj).zbb;
    }

    /* access modifiers changed from: package-private */
    public final zbtz zbc(Object obj) {
        return ((zbug) obj).zbf();
    }

    /* access modifiers changed from: package-private */
    public final Object zbd(zbtu zbtu, zbvx zbvx, int i10) {
        return zbtu.zbc(zbvx, i10);
    }

    /* access modifiers changed from: package-private */
    public final void zbe(Object obj) {
        ((zbug) obj).zbb.zbh();
    }

    /* access modifiers changed from: package-private */
    public final void zbf(zbxs zbxs, Map.Entry entry) throws IOException {
        zbxq zbxq = zbxq.DOUBLE;
        switch (((zbuh) entry.getKey()).zbb.ordinal()) {
            case 0:
                zbxs.zbf(32149011, ((Double) entry.getValue()).doubleValue());
                return;
            case 1:
                zbxs.zbo(32149011, ((Float) entry.getValue()).floatValue());
                return;
            case 2:
                zbxs.zbt(32149011, ((Long) entry.getValue()).longValue());
                return;
            case 3:
                zbxs.zbL(32149011, ((Long) entry.getValue()).longValue());
                return;
            case 4:
                zbxs.zbr(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 5:
                zbxs.zbm(32149011, ((Long) entry.getValue()).longValue());
                return;
            case 6:
                zbxs.zbk(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 7:
                zbxs.zbb(32149011, ((Boolean) entry.getValue()).booleanValue());
                return;
            case 8:
                zbxs.zbH(32149011, (String) entry.getValue());
                return;
            case 9:
                zbxs.zbq(32149011, entry.getValue(), zbwg.zba().zbb(entry.getValue().getClass()));
                return;
            case 10:
                zbxs.zbw(32149011, entry.getValue(), zbwg.zba().zbb(entry.getValue().getClass()));
                return;
            case 11:
                zbxs.zbd(32149011, (zbth) entry.getValue());
                return;
            case 12:
                zbxs.zbJ(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 13:
                zbxs.zbr(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 14:
                zbxs.zby(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 15:
                zbxs.zbA(32149011, ((Long) entry.getValue()).longValue());
                return;
            case 16:
                zbxs.zbC(32149011, ((Integer) entry.getValue()).intValue());
                return;
            case 17:
                zbxs.zbE(32149011, ((Long) entry.getValue()).longValue());
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zbg(zbvx zbvx) {
        return zbvx instanceof zbug;
    }
}
