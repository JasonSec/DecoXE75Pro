package com.google.zxing.maxicode.decoder;

import com.google.zxing.common.d;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.text.DecimalFormat;
import java.util.List;
import jcifs.internal.smb1.c;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final char f27165a = '￰';

    /* renamed from: b  reason: collision with root package name */
    private static final char f27166b = '￱';

    /* renamed from: c  reason: collision with root package name */
    private static final char f27167c = '￲';

    /* renamed from: d  reason: collision with root package name */
    private static final char f27168d = '￳';

    /* renamed from: e  reason: collision with root package name */
    private static final char f27169e = '￴';

    /* renamed from: f  reason: collision with root package name */
    private static final char f27170f = '￵';

    /* renamed from: g  reason: collision with root package name */
    private static final char f27171g = '￶';

    /* renamed from: h  reason: collision with root package name */
    private static final char f27172h = '￷';

    /* renamed from: i  reason: collision with root package name */
    private static final char f27173i = '￸';

    /* renamed from: j  reason: collision with root package name */
    private static final char f27174j = '￹';

    /* renamed from: k  reason: collision with root package name */
    private static final char f27175k = '￺';

    /* renamed from: l  reason: collision with root package name */
    private static final char f27176l = '￻';

    /* renamed from: m  reason: collision with root package name */
    private static final char f27177m = '￼';

    /* renamed from: n  reason: collision with root package name */
    private static final char f27178n = '\u001c';

    /* renamed from: o  reason: collision with root package name */
    private static final char f27179o = '\u001d';

    /* renamed from: p  reason: collision with root package name */
    private static final char f27180p = '\u001e';

    /* renamed from: q  reason: collision with root package name */
    private static final String[] f27181q = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ￺\u001c\u001d\u001e￻ ￼\"#$%&'()*+,-./0123456789:￱￲￳￴￸", "`abcdefghijklmnopqrstuvwxyz￺\u001c\u001d\u001e￻{￼}~;<=>?[\\]^_ ,./:@!|￼￵￶￼￰￲￳￴￷", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ￺\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾￷ ￹￳￴￸", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú￺\u001c\u001d\u001e￻ûüýþÿ¡¨«¯°´·¸»¿￷ ￲￹￴￸", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a￺￼￼\u001b￻\u001c\u001d\u001e\u001f ¢£¤¥¦§©­®¶￷ ￲￳￹￸", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    private b() {
    }

    static d a(byte[] bArr, int i10) {
        String str;
        String str2;
        int i11;
        StringBuilder sb2 = new StringBuilder(144);
        if (i10 == 2 || i10 == 3) {
            int i12 = 0;
            if (i10 == 2) {
                str = new DecimalFormat("0000000000".substring(0, g(bArr))).format((long) f(bArr));
            } else {
                str = h(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String format = decimalFormat.format((long) c(bArr));
            String format2 = decimalFormat.format((long) i(bArr));
            sb2.append(e(bArr, 10, 84));
            if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                str2 = str + f27179o + format + f27179o + format2 + f27179o;
                i12 = 9;
            } else {
                str2 = str + f27179o + format + f27179o + format2 + f27179o;
            }
            sb2.insert(i12, str2);
        } else {
            if (i10 == 4) {
                i11 = 93;
            } else if (i10 == 5) {
                i11 = 77;
            }
            sb2.append(e(bArr, 1, i11));
        }
        return new d(bArr, sb2.toString(), (List<byte[]>) null, String.valueOf(i10));
    }

    private static int b(int i10, byte[] bArr) {
        int i11 = i10 - 1;
        return ((1 << (5 - (i11 % 6))) & bArr[i11 / 6]) == 0 ? 0 : 1;
    }

    private static int c(byte[] bArr) {
        return d(bArr, new byte[]{53, 54, c.f91086e1, HttpConstants.COMMA, c.f91087f1, c.f91088g1, c.f91089h1, 48, c.f91083b1, 38});
    }

    private static int d(byte[] bArr, byte[] bArr2) {
        if (bArr2.length != 0) {
            int i10 = 0;
            for (int i11 = 0; i11 < bArr2.length; i11++) {
                i10 += b(bArr2[i11], bArr) << ((bArr2.length - i11) - 1);
            }
            return i10;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0057, code lost:
        r6 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0058, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0061, code lost:
        r7 = r5 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0063, code lost:
        if (r5 != 0) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0065, code lost:
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        r3 = r3 + 1;
        r5 = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String e(byte[] r12, int r13, int r14) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = -1
            r2 = 0
            r3 = r13
            r5 = r1
            r4 = r2
            r6 = r4
        L_0x000b:
            int r7 = r13 + r14
            r8 = 1
            if (r3 >= r7) goto L_0x0069
            java.lang.String[] r7 = f27181q
            r7 = r7[r4]
            byte r9 = r12[r3]
            char r7 = r7.charAt(r9)
            switch(r7) {
                case 65520: goto L_0x005a;
                case 65521: goto L_0x005a;
                case 65522: goto L_0x005a;
                case 65523: goto L_0x005a;
                case 65524: goto L_0x005a;
                case 65525: goto L_0x0056;
                case 65526: goto L_0x0054;
                case 65527: goto L_0x0052;
                case 65528: goto L_0x004f;
                case 65529: goto L_0x004d;
                case 65530: goto L_0x001d;
                case 65531: goto L_0x0021;
                default: goto L_0x001d;
            }
        L_0x001d:
            r0.append(r7)
            goto L_0x0061
        L_0x0021:
            int r3 = r3 + 1
            byte r7 = r12[r3]
            int r7 = r7 << 24
            int r3 = r3 + r8
            byte r9 = r12[r3]
            int r9 = r9 << 18
            int r7 = r7 + r9
            int r3 = r3 + r8
            byte r9 = r12[r3]
            int r9 = r9 << 12
            int r7 = r7 + r9
            int r3 = r3 + r8
            byte r9 = r12[r3]
            int r9 = r9 << 6
            int r7 = r7 + r9
            int r3 = r3 + r8
            byte r9 = r12[r3]
            int r7 = r7 + r9
            java.text.DecimalFormat r9 = new java.text.DecimalFormat
            java.lang.String r10 = "000000000"
            r9.<init>(r10)
            long r10 = (long) r7
            java.lang.String r7 = r9.format(r10)
            r0.append(r7)
            goto L_0x0061
        L_0x004d:
            r5 = r1
            goto L_0x0061
        L_0x004f:
            r5 = r1
            r4 = r8
            goto L_0x0061
        L_0x0052:
            r5 = r1
            goto L_0x0058
        L_0x0054:
            r5 = 3
            goto L_0x0057
        L_0x0056:
            r5 = 2
        L_0x0057:
            r6 = r4
        L_0x0058:
            r4 = r2
            goto L_0x0061
        L_0x005a:
            r5 = 65520(0xfff0, float:9.1813E-41)
            int r7 = r7 - r5
            r6 = r4
            r4 = r7
            r5 = r8
        L_0x0061:
            int r7 = r5 + -1
            if (r5 != 0) goto L_0x0066
            r4 = r6
        L_0x0066:
            int r3 = r3 + r8
            r5 = r7
            goto L_0x000b
        L_0x0069:
            int r12 = r0.length()
            if (r12 <= 0) goto L_0x0086
            int r12 = r0.length()
            int r12 = r12 - r8
            char r12 = r0.charAt(r12)
            r13 = 65532(0xfffc, float:9.183E-41)
            if (r12 != r13) goto L_0x0086
            int r12 = r0.length()
            int r12 = r12 - r8
            r0.setLength(r12)
            goto L_0x0069
        L_0x0086:
            java.lang.String r12 = r0.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.maxicode.decoder.b.e(byte[], int, int):java.lang.String");
    }

    private static int f(byte[] bArr) {
        return d(bArr, new byte[]{BinaryMemcacheOpcodes.SASL_AUTH, 34, 35, 36, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
    }

    private static int g(byte[] bArr) {
        return d(bArr, new byte[]{39, 40, 41, c.f91085d1, 31, 32});
    }

    private static String h(byte[] bArr) {
        String[] strArr = f27181q;
        return String.valueOf(new char[]{strArr[0].charAt(d(bArr, new byte[]{39, 40, 41, c.f91085d1, 31, 32})), strArr[0].charAt(d(bArr, new byte[]{BinaryMemcacheOpcodes.SASL_AUTH, 34, 35, 36, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ})), strArr[0].charAt(d(bArr, new byte[]{27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.REPLACEQ, 20})), strArr[0].charAt(d(bArr, new byte[]{BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, 13, BinaryMemcacheOpcodes.APPEND})), strArr[0].charAt(d(bArr, new byte[]{BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, 7, 8})), strArr[0].charAt(d(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
    }

    private static int i(byte[] bArr) {
        return d(bArr, new byte[]{55, 56, 57, HttpConstants.COLON, HttpConstants.SEMICOLON, 60, 49, c.f91090i1, 51, c.f91091j1});
    }
}
