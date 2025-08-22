package com.google.zxing.multi.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.b;
import com.google.zxing.common.d;
import com.google.zxing.common.f;
import com.google.zxing.k;
import com.google.zxing.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t3.c;

public final class QRCodeMultiReader extends com.google.zxing.qrcode.a implements c {

    /* renamed from: c  reason: collision with root package name */
    private static final k[] f27186c = new k[0];

    /* renamed from: d  reason: collision with root package name */
    private static final l[] f27187d = new l[0];

    private static final class SAComparator implements Serializable, Comparator<k> {
        private SAComparator() {
        }

        /* renamed from: a */
        public int compare(k kVar, k kVar2) {
            Map<ResultMetadataType, Object> e10 = kVar.e();
            ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
            return Integer.compare(((Integer) e10.get(resultMetadataType)).intValue(), ((Integer) kVar2.e().get(resultMetadataType)).intValue());
        }
    }

    private static List<k> h(List<k> list) {
        boolean z10;
        Iterator<k> it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().e().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<k> arrayList2 = new ArrayList<>();
        for (k next : list) {
            arrayList.add(next);
            if (next.e().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(next);
            }
        }
        Collections.sort(arrayList2, new SAComparator());
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        for (k kVar : arrayList2) {
            sb2.append(kVar.g());
            i10 += kVar.d().length;
            Map<ResultMetadataType, Object> e10 = kVar.e();
            ResultMetadataType resultMetadataType = ResultMetadataType.BYTE_SEGMENTS;
            if (e10.containsKey(resultMetadataType)) {
                for (byte[] length : (Iterable) kVar.e().get(resultMetadataType)) {
                    i11 += length.length;
                }
            }
        }
        byte[] bArr = new byte[i10];
        byte[] bArr2 = new byte[i11];
        int i12 = 0;
        int i13 = 0;
        for (k kVar2 : arrayList2) {
            System.arraycopy(kVar2.d(), 0, bArr, i12, kVar2.d().length);
            i12 += kVar2.d().length;
            Map<ResultMetadataType, Object> e11 = kVar2.e();
            ResultMetadataType resultMetadataType2 = ResultMetadataType.BYTE_SEGMENTS;
            if (e11.containsKey(resultMetadataType2)) {
                for (byte[] bArr3 : (Iterable) kVar2.e().get(resultMetadataType2)) {
                    System.arraycopy(bArr3, 0, bArr2, i13, bArr3.length);
                    i13 += bArr3.length;
                }
            }
        }
        k kVar3 = new k(sb2.toString(), bArr, f27187d, BarcodeFormat.QR_CODE);
        if (i11 > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bArr2);
            kVar3.j(ResultMetadataType.BYTE_SEGMENTS, arrayList3);
        }
        arrayList.add(kVar3);
        return arrayList;
    }

    public k[] b(b bVar) throws NotFoundException {
        return d(bVar, (Map<DecodeHintType, ?>) null);
    }

    public k[] d(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        for (f fVar : new com.google.zxing.multi.qrcode.detector.a(bVar.b()).n(map)) {
            try {
                d c10 = f().c(fVar.a(), map);
                l[] b10 = fVar.b();
                if (c10.f() instanceof com.google.zxing.qrcode.decoder.f) {
                    ((com.google.zxing.qrcode.decoder.f) c10.f()).a(b10);
                }
                k kVar = new k(c10.j(), c10.g(), b10, BarcodeFormat.QR_CODE);
                List<byte[]> a10 = c10.a();
                if (a10 != null) {
                    kVar.j(ResultMetadataType.BYTE_SEGMENTS, a10);
                }
                String b11 = c10.b();
                if (b11 != null) {
                    kVar.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, b11);
                }
                if (c10.k()) {
                    kVar.j(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c10.i()));
                    kVar.j(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(c10.h()));
                }
                arrayList.add(kVar);
            } catch (ReaderException unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return f27186c;
        }
        List<k> h10 = h(arrayList);
        return (k[]) h10.toArray(new k[h10.size()]);
    }
}
