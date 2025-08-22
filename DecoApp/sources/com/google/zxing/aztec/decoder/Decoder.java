package com.google.zxing.aztec.decoder;

import androidx.exifinterface.media.ExifInterface;
import cb.d;
import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;
import zl.c;

public final class Decoder {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f26827b = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "A", NotificationTestAnalysisBean.PLAN_B, "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f26828c = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "a", "b", "c", "d", "e", "f", "g", "h", "i", j.f75279a, "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f26829d = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", d.f35633e, "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", com.amazon.identity.auth.device.datastore.a.f17691i, "~", "", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f26830e = {"", "\r", "\r\n", ". ", ", ", kl.a.f87086c, "!", "\"", "#", "$", "%", l.f58374u, "'", "(", ")", "*", Marker.ANY_NON_NULL_MARKER, AppInfo.f17638o, "-", b.f17338h, com.tplink.tpm5.component.more.wan.b.K, ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f26831f = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "0", TerminalMeta.ANDROID, "2", "3", TerminalMeta.IPAD, c.f98594b, "6", "7", "8", "9", AppInfo.f17638o, b.f17338h, "CTRL_UL", "CTRL_US"};

    /* renamed from: a  reason: collision with root package name */
    private p3.a f26832a;

    private enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26833a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.zxing.aztec.decoder.Decoder$Table[] r0 = com.google.zxing.aztec.decoder.Decoder.Table.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f26833a = r0
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.UPPER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f26833a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.LOWER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f26833a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.MIXED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f26833a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.PUNCT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f26833a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.zxing.aztec.decoder.Decoder$Table r1 = com.google.zxing.aztec.decoder.Decoder.Table.DIGIT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.a.<clinit>():void");
        }
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = i(zArr, i10 << 3);
        }
        return bArr;
    }

    private boolean[] b(boolean[] zArr) throws FormatException {
        int i10;
        com.google.zxing.common.reedsolomon.a aVar;
        if (this.f26832a.d() <= 2) {
            aVar = com.google.zxing.common.reedsolomon.a.f27042j;
            i10 = 6;
        } else {
            i10 = 8;
            if (this.f26832a.d() <= 8) {
                aVar = com.google.zxing.common.reedsolomon.a.f27046n;
            } else if (this.f26832a.d() <= 22) {
                aVar = com.google.zxing.common.reedsolomon.a.f27041i;
                i10 = 10;
            } else {
                aVar = com.google.zxing.common.reedsolomon.a.f27040h;
                i10 = 12;
            }
        }
        int c10 = this.f26832a.c();
        int length = zArr.length / i10;
        if (length >= c10) {
            int length2 = zArr.length % i10;
            int[] iArr = new int[length];
            int i11 = 0;
            while (i11 < length) {
                iArr[i11] = j(zArr, length2, i10);
                i11++;
                length2 += i10;
            }
            try {
                new com.google.zxing.common.reedsolomon.c(aVar).a(iArr, length - c10);
                int i12 = (1 << i10) - 1;
                int i13 = 0;
                for (int i14 = 0; i14 < c10; i14++) {
                    int i15 = iArr[i14];
                    if (i15 == 0 || i15 == i12) {
                        throw FormatException.getFormatInstance();
                    }
                    if (i15 == 1 || i15 == i12 - 1) {
                        i13++;
                    }
                }
                boolean[] zArr2 = new boolean[((c10 * i10) - i13)];
                int i16 = 0;
                for (int i17 = 0; i17 < c10; i17++) {
                    int i18 = iArr[i17];
                    if (i18 == 1 || i18 == i12 - 1) {
                        Arrays.fill(zArr2, i16, (i16 + i10) - 1, i18 > 1);
                        i16 += i10 - 1;
                    } else {
                        int i19 = i10 - 1;
                        while (i19 >= 0) {
                            int i20 = i16 + 1;
                            zArr2[i16] = ((1 << i19) & i18) != 0;
                            i19--;
                            i16 = i20;
                        }
                    }
                }
                return zArr2;
            } catch (ReedSolomonException e10) {
                throw FormatException.getFormatInstance(e10);
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    private boolean[] d(com.google.zxing.common.b bVar) {
        com.google.zxing.common.b bVar2 = bVar;
        boolean e10 = this.f26832a.e();
        int d10 = this.f26832a.d();
        int i10 = (e10 ? 11 : 14) + (d10 << 2);
        int[] iArr = new int[i10];
        boolean[] zArr = new boolean[k(d10, e10)];
        int i11 = 2;
        if (e10) {
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
        } else {
            int i13 = i10 / 2;
            int i14 = ((i10 + 1) + (((i13 - 1) / 15) * 2)) / 2;
            for (int i15 = 0; i15 < i13; i15++) {
                int i16 = (i15 / 15) + i15;
                iArr[(i13 - i15) - 1] = (i14 - i16) - 1;
                iArr[i13 + i15] = i16 + i14 + 1;
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < d10) {
            int i19 = ((d10 - i17) << i11) + (e10 ? 9 : 12);
            int i20 = i17 << 1;
            int i21 = (i10 - 1) - i20;
            int i22 = 0;
            while (i22 < i19) {
                int i23 = i22 << 1;
                int i24 = 0;
                while (i24 < i11) {
                    int i25 = i20 + i24;
                    int i26 = i20 + i22;
                    zArr[i18 + i23 + i24] = bVar2.f(iArr[i25], iArr[i26]);
                    int i27 = iArr[i26];
                    int i28 = i21 - i24;
                    zArr[(i19 * 2) + i18 + i23 + i24] = bVar2.f(i27, iArr[i28]);
                    int i29 = i21 - i22;
                    zArr[(i19 * 4) + i18 + i23 + i24] = bVar2.f(iArr[i28], iArr[i29]);
                    zArr[(i19 * 6) + i18 + i23 + i24] = bVar2.f(iArr[i29], iArr[i25]);
                    i24++;
                    d10 = d10;
                    e10 = e10;
                    i11 = 2;
                }
                boolean z10 = e10;
                int i30 = d10;
                i22++;
                i11 = 2;
            }
            boolean z11 = e10;
            int i31 = d10;
            i18 += i19 << 3;
            i17++;
            i11 = 2;
        }
        return zArr;
    }

    private static String e(Table table, int i10) {
        int i11 = a.f26833a[table.ordinal()];
        if (i11 == 1) {
            return f26827b[i10];
        }
        if (i11 == 2) {
            return f26828c[i10];
        }
        if (i11 == 3) {
            return f26829d[i10];
        }
        if (i11 == 4) {
            return f26830e[i10];
        }
        if (i11 == 5) {
            return f26831f[i10];
        }
        throw new IllegalStateException("Bad table");
    }

    private static String f(boolean[] zArr) {
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb2 = new StringBuilder(20);
        Table table2 = table;
        int i10 = 0;
        while (i10 < length) {
            if (table == Table.BINARY) {
                if (length - i10 < 5) {
                    break;
                }
                int j10 = j(zArr, i10, 5);
                i10 += 5;
                if (j10 == 0) {
                    if (length - i10 < 11) {
                        break;
                    }
                    j10 = j(zArr, i10, 11) + 31;
                    i10 += 11;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= j10) {
                        break;
                    } else if (length - i10 < 8) {
                        i10 = length;
                        break;
                    } else {
                        sb2.append((char) j(zArr, i10, 8));
                        i10 += 8;
                        i11++;
                    }
                }
            } else {
                int i12 = table == Table.DIGIT ? 4 : 5;
                if (length - i10 < i12) {
                    break;
                }
                int j11 = j(zArr, i10, i12);
                i10 += i12;
                String e10 = e(table, j11);
                if (e10.startsWith("CTRL_")) {
                    table2 = g(e10.charAt(5));
                    if (e10.charAt(6) != 'L') {
                        Table table3 = table2;
                        table2 = table;
                        table = table3;
                    }
                } else {
                    sb2.append(e10);
                }
            }
            table = table2;
        }
        return sb2.toString();
    }

    private static Table g(char c10) {
        return c10 != 'B' ? c10 != 'D' ? c10 != 'P' ? c10 != 'L' ? c10 != 'M' ? Table.UPPER : Table.MIXED : Table.LOWER : Table.PUNCT : Table.DIGIT : Table.BINARY;
    }

    public static String h(boolean[] zArr) {
        return f(zArr);
    }

    private static byte i(boolean[] zArr, int i10) {
        int length = zArr.length - i10;
        return (byte) (length >= 8 ? j(zArr, i10, 8) : j(zArr, i10, length) << (8 - length));
    }

    private static int j(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    private static int k(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }

    public com.google.zxing.common.d c(p3.a aVar) throws FormatException {
        this.f26832a = aVar;
        boolean[] b10 = b(d(aVar.a()));
        com.google.zxing.common.d dVar = new com.google.zxing.common.d(a(b10), f(b10), (List<byte[]>) null, (String) null);
        dVar.n(b10.length);
        return dVar;
    }
}
