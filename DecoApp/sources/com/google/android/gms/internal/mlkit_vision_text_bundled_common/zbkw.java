package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;

public final class zbkw extends zbkt {
    public zbkw() {
        super(4);
    }

    public final zbkw zba(Object obj) {
        int i10 = this.zbb + 1;
        Object[] objArr = this.zba;
        int length = objArr.length;
        if (length < i10) {
            int i11 = length + (length >> 1) + 1;
            if (i11 < i10) {
                int highestOneBit = Integer.highestOneBit(i10 - 1);
                i11 = highestOneBit + highestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
            this.zba = Arrays.copyOf(objArr, i11);
        } else {
            if (this.zbc) {
                this.zba = (Object[]) objArr.clone();
            }
            Object[] objArr2 = this.zba;
            int i12 = this.zbb;
            this.zbb = i12 + 1;
            objArr2[i12] = obj;
            return this;
        }
        this.zbc = false;
        Object[] objArr22 = this.zba;
        int i122 = this.zbb;
        this.zbb = i122 + 1;
        objArr22[i122] = obj;
        return this;
    }

    public final zbkz zbb() {
        this.zbc = true;
        return zbkz.zbg(this.zba, this.zbb);
    }
}
