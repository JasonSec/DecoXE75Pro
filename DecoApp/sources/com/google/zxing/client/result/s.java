package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.k;
import com.google.zxing.oned.z;

public final class s extends t {
    /* renamed from: q */
    public r k(k kVar) {
        BarcodeFormat b10 = kVar.b();
        if (b10 != BarcodeFormat.UPC_A && b10 != BarcodeFormat.UPC_E && b10 != BarcodeFormat.EAN_8 && b10 != BarcodeFormat.EAN_13) {
            return null;
        }
        String c10 = t.c(kVar);
        if (!t.d(c10, c10.length())) {
            return null;
        }
        return new r(c10, (b10 == BarcodeFormat.UPC_E && c10.length() == 8) ? z.s(c10) : c10);
    }
}
