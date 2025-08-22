package okhttp3.internal.ws;

import okio.ByteString;
import okio.c;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    static final String f94024a = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* renamed from: b  reason: collision with root package name */
    static final int f94025b = 128;

    /* renamed from: c  reason: collision with root package name */
    static final int f94026c = 64;

    /* renamed from: d  reason: collision with root package name */
    static final int f94027d = 32;

    /* renamed from: e  reason: collision with root package name */
    static final int f94028e = 16;

    /* renamed from: f  reason: collision with root package name */
    static final int f94029f = 15;

    /* renamed from: g  reason: collision with root package name */
    static final int f94030g = 8;

    /* renamed from: h  reason: collision with root package name */
    static final int f94031h = 128;

    /* renamed from: i  reason: collision with root package name */
    static final int f94032i = 127;

    /* renamed from: j  reason: collision with root package name */
    static final int f94033j = 0;

    /* renamed from: k  reason: collision with root package name */
    static final int f94034k = 1;

    /* renamed from: l  reason: collision with root package name */
    static final int f94035l = 2;

    /* renamed from: m  reason: collision with root package name */
    static final int f94036m = 8;

    /* renamed from: n  reason: collision with root package name */
    static final int f94037n = 9;

    /* renamed from: o  reason: collision with root package name */
    static final int f94038o = 10;

    /* renamed from: p  reason: collision with root package name */
    static final long f94039p = 125;

    /* renamed from: q  reason: collision with root package name */
    static final long f94040q = 123;

    /* renamed from: r  reason: collision with root package name */
    static final int f94041r = 126;

    /* renamed from: s  reason: collision with root package name */
    static final long f94042s = 65535;

    /* renamed from: t  reason: collision with root package name */
    static final int f94043t = 127;

    /* renamed from: u  reason: collision with root package name */
    static final int f94044u = 1001;

    /* renamed from: v  reason: collision with root package name */
    static final int f94045v = 1005;

    private b() {
        throw new AssertionError("No instances.");
    }

    public static String a(String str) {
        return ByteString.encodeUtf8(str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
    }

    static String b(int i10) {
        StringBuilder sb2;
        if (i10 < 1000 || i10 >= 5000) {
            sb2 = new StringBuilder();
            sb2.append("Code must be in range [1000,5000): ");
            sb2.append(i10);
        } else if ((i10 < 1004 || i10 > 1006) && (i10 < 1012 || i10 > 2999)) {
            return null;
        } else {
            sb2 = new StringBuilder();
            sb2.append("Code ");
            sb2.append(i10);
            sb2.append(" is reserved and may not be used.");
        }
        return sb2.toString();
    }

    static void c(c.C0602c cVar, byte[] bArr) {
        int length = bArr.length;
        int i10 = 0;
        do {
            byte[] bArr2 = cVar.f94284e;
            int i11 = cVar.f94285f;
            int i12 = cVar.f94286g;
            while (i11 < i12) {
                int i13 = i10 % length;
                bArr2[i11] = (byte) (bArr2[i11] ^ bArr[i13]);
                i11++;
                i10 = i13 + 1;
            }
        } while (cVar.c() != -1);
    }

    static void d(int i10) {
        String b10 = b(i10);
        if (b10 != null) {
            throw new IllegalArgumentException(b10);
        }
    }
}
