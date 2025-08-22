package com.google.zxing;

import com.google.zxing.oned.o;
import com.google.zxing.qrcode.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p3.b;

public final class f implements j {

    /* renamed from: a  reason: collision with root package name */
    private Map<DecodeHintType, ?> f27140a;

    /* renamed from: b  reason: collision with root package name */
    private j[] f27141b;

    private k b(b bVar) throws NotFoundException {
        j[] jVarArr = this.f27141b;
        if (jVarArr != null) {
            int length = jVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                try {
                    return jVarArr[i10].a(bVar, this.f27140a);
                } catch (ReaderException unused) {
                    i10++;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        e(map);
        return b(bVar);
    }

    public k c(b bVar) throws NotFoundException {
        e((Map<DecodeHintType, ?>) null);
        return b(bVar);
    }

    public k d(b bVar) throws NotFoundException {
        if (this.f27141b == null) {
            e((Map<DecodeHintType, ?>) null);
        }
        return b(bVar);
    }

    public void e(Map<DecodeHintType, ?> map) {
        this.f27140a = map;
        boolean z10 = true;
        boolean z11 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z10 = false;
            }
            if (z10 && !z11) {
                arrayList.add(new o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new r3.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new u3.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new s3.a());
            }
            if (z10 && z11) {
                arrayList.add(new o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z11) {
                arrayList.add(new o(map));
            }
            arrayList.add(new a());
            arrayList.add(new r3.a());
            arrayList.add(new b());
            arrayList.add(new u3.b());
            arrayList.add(new s3.a());
            if (z11) {
                arrayList.add(new o(map));
            }
        }
        this.f27141b = (j[]) arrayList.toArray(new j[arrayList.size()]);
    }

    public void reset() {
        j[] jVarArr = this.f27141b;
        if (jVarArr != null) {
            for (j reset : jVarArr) {
                reset.reset();
            }
        }
    }
}
