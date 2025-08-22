package u3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import com.google.zxing.n;
import com.google.zxing.pdf417.encoder.Compaction;
import com.google.zxing.pdf417.encoder.c;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

public final class d implements n {

    /* renamed from: a  reason: collision with root package name */
    private static final int f35076a = 30;

    /* renamed from: b  reason: collision with root package name */
    private static final int f35077b = 2;

    private static b c(byte[][] bArr, int i10) {
        int i11 = i10 * 2;
        b bVar = new b(bArr[0].length + i11, bArr.length + i11);
        bVar.b();
        int i12 = (bVar.i() - i10) - 1;
        int i13 = 0;
        while (i13 < bArr.length) {
            byte[] bArr2 = bArr[i13];
            for (int i14 = 0; i14 < bArr[0].length; i14++) {
                if (bArr2[i14] == 1) {
                    bVar.r(i14 + i10, i12);
                }
            }
            i13++;
            i12--;
        }
        return bVar;
    }

    private static b d(com.google.zxing.pdf417.encoder.d dVar, String str, int i10, int i11, int i12, int i13) throws WriterException {
        boolean z10;
        dVar.e(str, i10);
        byte[][] c10 = dVar.f().c(1, 4);
        if ((i12 > i11) != (c10[0].length < c10.length)) {
            c10 = e(c10);
            z10 = true;
        } else {
            z10 = false;
        }
        int length = i11 / c10[0].length;
        int length2 = i12 / c10.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return c(c10, i13);
        }
        byte[][] c11 = dVar.f().c(length, length << 2);
        if (z10) {
            c11 = e(c11);
        }
        return c(c11, i13);
    }

    private static byte[][] e(byte[][] bArr) {
        int length = bArr[0].length;
        int[] iArr = new int[2];
        iArr[1] = bArr.length;
        iArr[0] = length;
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length2 = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length2] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            com.google.zxing.pdf417.encoder.d dVar = new com.google.zxing.pdf417.encoder.d();
            int i12 = 30;
            int i13 = 2;
            if (map != null) {
                EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
                if (map.containsKey(encodeHintType)) {
                    dVar.h(Boolean.valueOf(map.get(encodeHintType).toString()).booleanValue());
                }
                EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
                if (map.containsKey(encodeHintType2)) {
                    dVar.i(Compaction.valueOf(map.get(encodeHintType2).toString()));
                }
                EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
                if (map.containsKey(encodeHintType3)) {
                    c cVar = (c) map.get(encodeHintType3);
                    dVar.j(cVar.a(), cVar.c(), cVar.b(), cVar.d());
                }
                EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
                if (map.containsKey(encodeHintType4)) {
                    i12 = Integer.parseInt(map.get(encodeHintType4).toString());
                }
                EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
                if (map.containsKey(encodeHintType5)) {
                    i13 = Integer.parseInt(map.get(encodeHintType5).toString());
                }
                EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
                if (map.containsKey(encodeHintType6)) {
                    dVar.k(Charset.forName(map.get(encodeHintType6).toString()));
                }
            }
            return d(dVar, str, i13, i10, i11, i12);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public b b(String str, BarcodeFormat barcodeFormat, int i10, int i11) throws WriterException {
        return a(str, barcodeFormat, i10, i11, (Map<EncodeHintType, ?>) null);
    }
}
