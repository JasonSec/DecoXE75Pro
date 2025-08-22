package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.m;
import com.google.zxing.qrcode.detector.c;
import com.google.zxing.qrcode.detector.e;
import java.util.ArrayList;
import java.util.Map;

public final class a extends c {

    /* renamed from: c  reason: collision with root package name */
    private static final f[] f27193c = new f[0];

    public a(b bVar) {
        super(bVar);
    }

    public f[] n(Map<DecodeHintType, ?> map) throws NotFoundException {
        e[] r10 = new MultiFinderPatternFinder(h(), map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)).r(map);
        if (r10.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (e j10 : r10) {
                try {
                    arrayList.add(j(j10));
                } catch (ReaderException unused) {
                }
            }
            return arrayList.isEmpty() ? f27193c : (f[]) arrayList.toArray(new f[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
