package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import i.c;
import java.util.Map;

public final class e extends r {
    private static void g(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    private static String h(String str) {
        String str2;
        int i10;
        int i11;
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < length; i12++) {
            char charAt = str.charAt(i12);
            if (charAt != 0) {
                if (charAt != ' ') {
                    if (charAt == '@') {
                        str2 = "%V";
                    } else if (charAt == '`') {
                        str2 = "%W";
                    } else if (!(charAt == '-' || charAt == '.')) {
                        if (charAt <= 26) {
                            sb2.append('$');
                            i10 = charAt - 1;
                        } else if (charAt < ' ') {
                            sb2.append('%');
                            i10 = charAt - 27;
                        } else if (charAt <= ',' || charAt == '/' || charAt == ':') {
                            sb2.append(c.f16177b);
                            i10 = charAt - '!';
                        } else {
                            if (charAt <= '9') {
                                i11 = (charAt - '0') + 48;
                            } else if (charAt <= '?') {
                                sb2.append('%');
                                i11 = (charAt - ';') + 70;
                            } else if (charAt <= 'Z') {
                                i10 = charAt - 'A';
                            } else if (charAt <= '_') {
                                sb2.append('%');
                                i11 = (charAt - '[') + 75;
                            } else if (charAt <= 'z') {
                                sb2.append('+');
                                i10 = charAt - 'a';
                            } else if (charAt <= 127) {
                                sb2.append('%');
                                i11 = (charAt - '{') + 80;
                            } else {
                                throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i12) + "'");
                            }
                            charAt = (char) i11;
                        }
                        i11 = i10 + 65;
                        charAt = (char) i11;
                    }
                }
                sb2.append(charAt);
            } else {
                str2 = "%U";
            }
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_39) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public boolean[] d(String str) {
        int length = str.length();
        if (length <= 80) {
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10)) < 0) {
                    str = h(str);
                    length = str.length();
                    if (length > 80) {
                        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
                    }
                } else {
                    i10++;
                }
            }
            int[] iArr = new int[9];
            int i11 = length + 25;
            for (int i12 = 0; i12 < length; i12++) {
                g(d.f27242f["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i12))], iArr);
                for (int i13 = 0; i13 < 9; i13++) {
                    i11 += iArr[i13];
                }
            }
            boolean[] zArr = new boolean[i11];
            g(148, iArr);
            int c10 = r.c(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int c11 = c10 + r.c(zArr, c10, iArr2, false);
            for (int i14 = 0; i14 < length; i14++) {
                g(d.f27242f["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i14))], iArr);
                int c12 = c11 + r.c(zArr, c11, iArr, true);
                c11 = c12 + r.c(zArr, c12, iArr2, false);
            }
            g(148, iArr);
            r.c(zArr, c11, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }
}
