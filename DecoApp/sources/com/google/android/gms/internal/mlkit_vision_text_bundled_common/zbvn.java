package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbvn implements zbvv {
    private final zbvv[] zba;

    zbvn(zbvv... zbvvArr) {
        this.zba = zbvvArr;
    }

    public final zbvu zbb(Class cls) {
        zbvv[] zbvvArr = this.zba;
        for (int i10 = 0; i10 < 2; i10++) {
            zbvv zbvv = zbvvArr[i10];
            if (zbvv.zbc(cls)) {
                return zbvv.zbb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean zbc(Class cls) {
        zbvv[] zbvvArr = this.zba;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zbvvArr[i10].zbc(cls)) {
                return true;
            }
        }
        return false;
    }
}
