package okhttp3.internal.http2;

import java.io.IOException;
import okio.ByteString;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    static final ByteString f93756a = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b  reason: collision with root package name */
    static final int f93757b = 16384;

    /* renamed from: c  reason: collision with root package name */
    static final byte f93758c = 0;

    /* renamed from: d  reason: collision with root package name */
    static final byte f93759d = 1;

    /* renamed from: e  reason: collision with root package name */
    static final byte f93760e = 2;

    /* renamed from: f  reason: collision with root package name */
    static final byte f93761f = 3;

    /* renamed from: g  reason: collision with root package name */
    static final byte f93762g = 4;

    /* renamed from: h  reason: collision with root package name */
    static final byte f93763h = 5;

    /* renamed from: i  reason: collision with root package name */
    static final byte f93764i = 6;

    /* renamed from: j  reason: collision with root package name */
    static final byte f93765j = 7;

    /* renamed from: k  reason: collision with root package name */
    static final byte f93766k = 8;

    /* renamed from: l  reason: collision with root package name */
    static final byte f93767l = 9;

    /* renamed from: m  reason: collision with root package name */
    static final byte f93768m = 0;

    /* renamed from: n  reason: collision with root package name */
    static final byte f93769n = 1;

    /* renamed from: o  reason: collision with root package name */
    static final byte f93770o = 1;

    /* renamed from: p  reason: collision with root package name */
    static final byte f93771p = 4;

    /* renamed from: q  reason: collision with root package name */
    static final byte f93772q = 4;

    /* renamed from: r  reason: collision with root package name */
    static final byte f93773r = 8;

    /* renamed from: s  reason: collision with root package name */
    static final byte f93774s = 32;

    /* renamed from: t  reason: collision with root package name */
    static final byte f93775t = 32;

    /* renamed from: u  reason: collision with root package name */
    private static final String[] f93776u = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: v  reason: collision with root package name */
    static final String[] f93777v = new String[64];

    /* renamed from: w  reason: collision with root package name */
    static final String[] f93778w = new String[256];

    static {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            String[] strArr = f93778w;
            if (i11 >= strArr.length) {
                break;
            }
            strArr[i11] = okhttp3.internal.c.s("%8s", Integer.toBinaryString(i11)).replace(' ', '0');
            i11++;
        }
        String[] strArr2 = f93777v;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[1 | 8] = strArr2[1] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f93777v;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            strArr3[i15 | 8] = strArr3[i14] + '|' + strArr3[i13] + "|PADDED";
        }
        while (true) {
            String[] strArr4 = f93777v;
            if (i10 < strArr4.length) {
                if (strArr4[i10] == null) {
                    strArr4[i10] = f93778w[i10];
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private c() {
    }

    static String a(byte b10, byte b11) {
        if (b11 == 0) {
            return "";
        }
        if (!(b10 == 2 || b10 == 3)) {
            if (b10 == 4 || b10 == 6) {
                return b11 == 1 ? "ACK" : f93778w[b11];
            }
            if (!(b10 == 7 || b10 == 8)) {
                String[] strArr = f93777v;
                String str = b11 < strArr.length ? strArr[b11] : f93778w[b11];
                return (b10 != 5 || (b11 & 4) == 0) ? (b10 != 0 || (b11 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED") : str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f93778w[b11];
    }

    static String b(boolean z10, int i10, int i11, byte b10, byte b11) {
        String[] strArr = f93776u;
        String s10 = b10 < strArr.length ? strArr[b10] : okhttp3.internal.c.s("0x%02x", Byte.valueOf(b10));
        String a10 = a(b10, b11);
        Object[] objArr = new Object[5];
        objArr[0] = z10 ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i10);
        objArr[2] = Integer.valueOf(i11);
        objArr[3] = s10;
        objArr[4] = a10;
        return okhttp3.internal.c.s("%s 0x%08x %5d %-13s %s", objArr);
    }

    static IllegalArgumentException c(String str, Object... objArr) {
        throw new IllegalArgumentException(okhttp3.internal.c.s(str, objArr));
    }

    static IOException d(String str, Object... objArr) throws IOException {
        throw new IOException(okhttp3.internal.c.s(str, objArr));
    }
}
