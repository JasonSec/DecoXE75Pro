package r3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.common.f;
import com.google.zxing.datamatrix.decoder.c;
import com.google.zxing.datamatrix.detector.Detector;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.List;
import java.util.Map;

public final class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f34741b = new l[0];

    /* renamed from: a  reason: collision with root package name */
    private final c f34742a = new c();

    private static b b(b bVar) throws NotFoundException {
        int[] l10 = bVar.l();
        int[] g10 = bVar.g();
        if (l10 == null || g10 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int d10 = d(l10, bVar);
        int i10 = l10[1];
        int i11 = g10[1];
        int i12 = l10[0];
        int i13 = ((g10[0] - i12) + 1) / d10;
        int i14 = ((i11 - i10) + 1) / d10;
        if (i13 <= 0 || i14 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i15 = d10 / 2;
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        b bVar2 = new b(i13, i14);
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = (i18 * d10) + i16;
            for (int i20 = 0; i20 < i13; i20++) {
                if (bVar.f((i20 * d10) + i17, i19)) {
                    bVar2.r(i20, i18);
                }
            }
        }
        return bVar2;
    }

    private static int d(int[] iArr, b bVar) throws NotFoundException {
        int n10 = bVar.n();
        int i10 = iArr[0];
        int i11 = iArr[1];
        while (i10 < n10 && bVar.f(i10, i11)) {
            i10++;
        }
        if (i10 != n10) {
            int i12 = i10 - iArr[0];
            if (i12 != 0) {
                return i12;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public k a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        l[] lVarArr;
        d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f c10 = new Detector(bVar.b()).c();
            d b10 = this.f34742a.b(c10.a());
            lVarArr = c10.b();
            dVar = b10;
        } else {
            dVar = this.f34742a.b(b(bVar.b()));
            lVarArr = f34741b;
        }
        k kVar = new k(dVar.j(), dVar.g(), lVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a10 = dVar.a();
        if (a10 != null) {
            kVar.j(ResultMetadataType.BYTE_SEGMENTS, a10);
        }
        String b11 = dVar.b();
        if (b11 != null) {
            kVar.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, b11);
        }
        return kVar;
    }

    public k c(com.google.zxing.b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    public void reset() {
    }
}
