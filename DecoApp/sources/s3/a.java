package s3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.maxicode.decoder.c;
import java.util.Map;

public final class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f34775b = new l[0];

    /* renamed from: c  reason: collision with root package name */
    private static final int f34776c = 30;

    /* renamed from: d  reason: collision with root package name */
    private static final int f34777d = 33;

    /* renamed from: a  reason: collision with root package name */
    private final c f34778a = new c();

    private static b b(b bVar) throws NotFoundException {
        int[] h10 = bVar.h();
        if (h10 != null) {
            int i10 = h10[0];
            int i11 = h10[1];
            int i12 = h10[2];
            int i13 = h10[3];
            b bVar2 = new b(30, 33);
            for (int i14 = 0; i14 < 33; i14++) {
                int i15 = (((i14 * i13) + (i13 / 2)) / 33) + i11;
                for (int i16 = 0; i16 < 30; i16++) {
                    if (bVar.f(((((i16 * i12) + (i12 / 2)) + (((i14 & 1) * i12) / 2)) / 30) + i10, i15)) {
                        bVar2.r(i16, i14);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public k a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        d c10 = this.f34778a.c(b(bVar.b()), map);
        k kVar = new k(c10.j(), c10.g(), f34775b, BarcodeFormat.MAXICODE);
        String b10 = c10.b();
        if (b10 != null) {
            kVar.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, b10);
        }
        return kVar;
    }

    public k c(com.google.zxing.b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    public void reset() {
    }
}
