package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;

final class zbxc extends zbxa {
    zbxc() {
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ int zba(Object obj) {
        return ((zbxb) obj).zba();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ int zbb(Object obj) {
        return ((zbxb) obj).zbb();
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ Object zbc(Object obj) {
        zbuk zbuk = (zbuk) obj;
        zbxb zbxb = zbuk.zbc;
        if (zbxb != zbxb.zbc()) {
            return zbxb;
        }
        zbxb zbf = zbxb.zbf();
        zbuk.zbc = zbf;
        return zbf;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zbd(Object obj) {
        return ((zbuk) obj).zbc;
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ Object zbe(Object obj, Object obj2) {
        if (zbxb.zbc().equals(obj2)) {
            return obj;
        }
        zbxb zbxb = (zbxb) obj2;
        if (zbxb.zbc().equals(obj)) {
            return zbxb.zbe((zbxb) obj, zbxb);
        }
        ((zbxb) obj).zbd(zbxb);
        return obj;
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ void zbf(Object obj, int i10, zbth zbth) {
        ((zbxb) obj).zbj((i10 << 3) | 2, zbth);
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ void zbg(Object obj, int i10, long j10) {
        ((zbxb) obj).zbj(i10 << 3, Long.valueOf(j10));
    }

    /* access modifiers changed from: package-private */
    public final void zbh(Object obj) {
        ((zbuk) obj).zbc.zbh();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zbi(Object obj, Object obj2) {
        ((zbuk) obj).zbc = (zbxb) obj2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zbj(Object obj, Object obj2) {
        ((zbuk) obj).zbc = (zbxb) obj2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zbk(Object obj, zbxs zbxs) throws IOException {
        ((zbxb) obj).zbk(zbxs);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zbl(Object obj, zbxs zbxs) throws IOException {
        ((zbxb) obj).zbl(zbxs);
    }
}
