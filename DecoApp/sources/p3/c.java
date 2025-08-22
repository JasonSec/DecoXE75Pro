package p3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.aztec.encoder.a;
import com.google.zxing.common.b;
import com.google.zxing.n;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class c implements n {
    private static b c(String str, BarcodeFormat barcodeFormat, int i10, int i11, Charset charset, int i12, int i13) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return d(com.google.zxing.aztec.encoder.c.e(str.getBytes(charset), i12, i13), i10, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    private static b d(a aVar, int i10, int i11) {
        b c10 = aVar.c();
        if (c10 != null) {
            int n10 = c10.n();
            int i12 = c10.i();
            int max = Math.max(i10, n10);
            int max2 = Math.max(i11, i12);
            int min = Math.min(max / n10, max2 / i12);
            int i13 = (max - (n10 * min)) / 2;
            int i14 = (max2 - (i12 * min)) / 2;
            b bVar = new b(max, max2);
            int i15 = 0;
            while (i15 < i12) {
                int i16 = 0;
                int i17 = i13;
                while (i16 < n10) {
                    if (c10.f(i16, i15)) {
                        bVar.s(i17, i14, min, min);
                    }
                    i16++;
                    i17 += min;
                }
                i15++;
                i14 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) {
        Charset charset = StandardCharsets.ISO_8859_1;
        int i12 = 33;
        int i13 = 0;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType)) {
                charset = Charset.forName(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
            if (map.containsKey(encodeHintType2)) {
                i12 = Integer.parseInt(map.get(encodeHintType2).toString());
            }
            EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
            if (map.containsKey(encodeHintType3)) {
                i13 = Integer.parseInt(map.get(encodeHintType3).toString());
            }
        }
        return c(str, barcodeFormat, i10, i11, charset, i12, i13);
    }

    public b b(String str, BarcodeFormat barcodeFormat, int i10, int i11) {
        return a(str, barcodeFormat, i10, i11, (Map<EncodeHintType, ?>) null);
    }
}
