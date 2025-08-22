package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.oned.rss.e;
import com.google.zxing.oned.rss.expanded.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class o extends q {

    /* renamed from: a  reason: collision with root package name */
    private final q[] f27276a;

    public o(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        boolean z10 = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new p(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new d(z10));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new f());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new c());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new m());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new a());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new e());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new p(map));
            arrayList.add(new d());
            arrayList.add(new a());
            arrayList.add(new f());
            arrayList.add(new c());
            arrayList.add(new m());
            arrayList.add(new e());
            arrayList.add(new d());
        }
        this.f27276a = (q[]) arrayList.toArray(new q[arrayList.size()]);
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        q[] qVarArr = this.f27276a;
        int i11 = 0;
        while (i11 < qVarArr.length) {
            try {
                return qVarArr[i11].b(i10, aVar, map);
            } catch (ReaderException unused) {
                i11++;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public void reset() {
        for (q reset : this.f27276a) {
            reset.reset();
        }
    }
}
