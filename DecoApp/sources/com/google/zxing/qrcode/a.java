package com.google.zxing.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.qrcode.decoder.d;
import com.google.zxing.qrcode.detector.c;
import java.util.List;
import java.util.Map;

public class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f27505b = new l[0];

    /* renamed from: a  reason: collision with root package name */
    private final d f27506a = new d();

    private static b e(b bVar) throws NotFoundException {
        int[] l10 = bVar.l();
        int[] g10 = bVar.g();
        if (l10 == null || g10 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float g11 = g(l10, bVar);
        int i10 = l10[1];
        int i11 = g10[1];
        int i12 = l10[0];
        int i13 = g10[0];
        if (i12 >= i13 || i10 >= i11) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i14 = i11 - i10;
        if (i14 == i13 - i12 || (i13 = i12 + i14) < bVar.n()) {
            int round = Math.round(((float) ((i13 - i12) + 1)) / g11);
            int round2 = Math.round(((float) (i14 + 1)) / g11);
            if (round <= 0 || round2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            } else if (round2 == round) {
                int i15 = (int) (g11 / 2.0f);
                int i16 = i10 + i15;
                int i17 = i12 + i15;
                int i18 = (((int) (((float) (round - 1)) * g11)) + i17) - i13;
                if (i18 > 0) {
                    if (i18 <= i15) {
                        i17 -= i18;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i19 = (((int) (((float) (round2 - 1)) * g11)) + i16) - i11;
                if (i19 > 0) {
                    if (i19 <= i15) {
                        i16 -= i19;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                b bVar2 = new b(round, round2);
                for (int i20 = 0; i20 < round2; i20++) {
                    int i21 = ((int) (((float) i20) * g11)) + i16;
                    for (int i22 = 0; i22 < round; i22++) {
                        if (bVar.f(((int) (((float) i22) * g11)) + i17, i21)) {
                            bVar2.r(i22, i20);
                        }
                    }
                }
                return bVar2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private static float g(int[] iArr, b bVar) throws NotFoundException {
        int i10 = bVar.i();
        int n10 = bVar.n();
        int i11 = iArr[0];
        boolean z10 = true;
        int i12 = iArr[1];
        int i13 = 0;
        while (i11 < n10 && i12 < i10) {
            if (z10 != bVar.f(i11, i12)) {
                i13++;
                if (i13 == 5) {
                    break;
                }
                z10 = !z10;
            }
            i11++;
            i12++;
        }
        if (i11 != n10 && i12 != i10) {
            return ((float) (i11 - iArr[0])) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final k a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        l[] lVarArr;
        com.google.zxing.common.d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f f10 = new c(bVar.b()).f(map);
            com.google.zxing.common.d c10 = this.f27506a.c(f10.a(), map);
            lVarArr = f10.b();
            dVar = c10;
        } else {
            dVar = this.f27506a.c(e(bVar.b()), map);
            lVarArr = f27505b;
        }
        if (dVar.f() instanceof com.google.zxing.qrcode.decoder.f) {
            ((com.google.zxing.qrcode.decoder.f) dVar.f()).a(lVarArr);
        }
        k kVar = new k(dVar.j(), dVar.g(), lVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> a10 = dVar.a();
        if (a10 != null) {
            kVar.j(ResultMetadataType.BYTE_SEGMENTS, a10);
        }
        String b10 = dVar.b();
        if (b10 != null) {
            kVar.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, b10);
        }
        if (dVar.k()) {
            kVar.j(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.i()));
            kVar.j(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.h()));
        }
        return kVar;
    }

    public k c(com.google.zxing.b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    /* access modifiers changed from: protected */
    public final d f() {
        return this.f27506a;
    }

    public void reset() {
    }
}
