package com.google.zxing;

import com.google.zxing.common.b;
import java.util.Map;

public interface n {
    b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException;

    b b(String str, BarcodeFormat barcodeFormat, int i10, int i11) throws WriterException;
}
