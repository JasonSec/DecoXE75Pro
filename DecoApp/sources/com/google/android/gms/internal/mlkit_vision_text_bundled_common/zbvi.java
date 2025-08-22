package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbvi extends zbvk {
    private zbvi() {
        super((zbvj) null);
    }

    /* synthetic */ zbvi(zbvh zbvh) {
        super((zbvj) null);
    }

    /* access modifiers changed from: package-private */
    public final void zba(Object obj, long j10) {
        ((zbut) zbxk.zbf(obj, j10)).zbb();
    }

    /* access modifiers changed from: package-private */
    public final void zbb(Object obj, Object obj2, long j10) {
        zbut zbut = (zbut) zbxk.zbf(obj, j10);
        zbut zbut2 = (zbut) zbxk.zbf(obj2, j10);
        int size = zbut.size();
        int size2 = zbut2.size();
        if (size > 0 && size2 > 0) {
            if (!zbut.zbc()) {
                zbut = zbut.zbd(size2 + size);
            }
            zbut.addAll(zbut2);
        }
        if (size > 0) {
            zbut2 = zbut;
        }
        zbxk.zbs(obj, j10, zbut2);
    }
}
