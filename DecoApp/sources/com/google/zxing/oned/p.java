package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import java.util.Collection;
import java.util.Map;

public final class p extends q {

    /* renamed from: a  reason: collision with root package name */
    private final x[] f27277a;

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(java.util.Map<com.google.zxing.DecodeHintType, ?> r3) {
        /*
            r2 = this;
            r2.<init>()
            if (r3 != 0) goto L_0x0007
            r3 = 0
            goto L_0x000f
        L_0x0007:
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            java.lang.Object r3 = r3.get(r0)
            java.util.Collection r3 = (java.util.Collection) r3
        L_0x000f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r3 == 0) goto L_0x0055
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_13
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L_0x0027
            com.google.zxing.oned.h r1 = new com.google.zxing.oned.h
            r1.<init>()
        L_0x0023:
            r0.add(r1)
            goto L_0x0035
        L_0x0027:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.UPC_A
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L_0x0035
            com.google.zxing.oned.s r1 = new com.google.zxing.oned.s
            r1.<init>()
            goto L_0x0023
        L_0x0035:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.EAN_8
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L_0x0045
            com.google.zxing.oned.j r1 = new com.google.zxing.oned.j
            r1.<init>()
            r0.add(r1)
        L_0x0045:
            com.google.zxing.BarcodeFormat r1 = com.google.zxing.BarcodeFormat.UPC_E
            boolean r3 = r3.contains(r1)
            if (r3 == 0) goto L_0x0055
            com.google.zxing.oned.z r3 = new com.google.zxing.oned.z
            r3.<init>()
            r0.add(r3)
        L_0x0055:
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x0073
            com.google.zxing.oned.h r3 = new com.google.zxing.oned.h
            r3.<init>()
            r0.add(r3)
            com.google.zxing.oned.j r3 = new com.google.zxing.oned.j
            r3.<init>()
            r0.add(r3)
            com.google.zxing.oned.z r3 = new com.google.zxing.oned.z
            r3.<init>()
            r0.add(r3)
        L_0x0073:
            int r3 = r0.size()
            com.google.zxing.oned.x[] r3 = new com.google.zxing.oned.x[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            com.google.zxing.oned.x[] r3 = (com.google.zxing.oned.x[]) r3
            r2.f27277a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.p.<init>(java.util.Map):void");
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z10;
        int[] p10 = x.p(aVar);
        x[] xVarArr = this.f27277a;
        int i11 = 0;
        while (i11 < xVarArr.length) {
            try {
                k m10 = xVarArr[i11].m(i10, aVar, p10, map);
                boolean z11 = m10.b() == BarcodeFormat.EAN_13 && m10.g().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                if (collection != null) {
                    if (!collection.contains(BarcodeFormat.UPC_A)) {
                        z10 = false;
                        if (z11 || !z10) {
                            return m10;
                        }
                        k kVar = new k(m10.g().substring(1), m10.d(), m10.f(), BarcodeFormat.UPC_A);
                        kVar.i(m10.e());
                        return kVar;
                    }
                }
                z10 = true;
                if (z11) {
                }
                return m10;
            } catch (ReaderException unused) {
                i11++;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public void reset() {
        for (x reset : this.f27277a) {
            reset.reset();
        }
    }
}
