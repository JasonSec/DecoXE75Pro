package com.google.zxing.datamatrix.encoder;

import com.google.mlkit.common.MlKitException;
import jcifs.smb.e1;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.nntp.h;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.xbill.DNS.WKSRecord;
import tj.a;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f27103a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* renamed from: b  reason: collision with root package name */
    private static final int[][] f27104b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, WKSRecord.Service.INGRES_NET, 240, 92, 254}, new int[]{28, 24, 185, 166, h.f95111k, f.f95292i, 116, 255, 110, 61}, new int[]{175, WKSRecord.Service.NETBIOS_DGM, 205, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, WKSRecord.Service.BL_IDM, l.f94881i, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, WKSRecord.Service.NETBIOS_DGM, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, l.f94881i, 109, 129, 94, 254, l.f94886n, 48, 90, 188}, new int[]{15, 195, f.f95296m, 9, e1.Z2, 71, 168, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 251, h.f95111k, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, 103, 174, 37, 151, a.A, 53, 75, 34, 249, 121, 17, WKSRecord.Service.NETBIOS_DGM, 110, l.f94881i, WKSRecord.Service.EMFIS_CNTL, WKSRecord.Service.PROFILE, 120, 151, e1.Z2, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, a.L, 181, 102, 120, 84, 179, 220, 251, 80, 182, l.f94889q, 18, 2, 4, 68, 33, 101, WKSRecord.Service.NETBIOS_NS, 95, 119, 115, 44, 175, 184, 59, 25, l.f94886n, 98, 81, 112}, new int[]{77, 193, WKSRecord.Service.NETBIOS_NS, 31, 19, 38, 22, 153, f.f95293j, 105, 122, 2, 245, WKSRecord.Service.STATSRV, 242, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, f.f95292i, 202, 69, 50, 150, 177, l.f94887o, 5, 9, 5}, new int[]{245, WKSRecord.Service.CISCO_SYS, 172, h.f95111k, 96, 32, 117, 22, f.f95302s, WKSRecord.Service.STATSRV, f.f95302s, 231, 205, 188, f.f95303t, 87, 191, 106, 16, 147, 118, 23, 37, 90, a.A, 205, 131, 88, 120, 100, 66, WKSRecord.Service.NETBIOS_DGM, 186, 240, 82, 44, 176, 87, a.B, 147, 160, 175, 69, l.f94881i, 92, 253, l.f94886n, 19}, new int[]{175, 9, h.f95111k, f.f95302s, 12, 17, 220, 208, 100, 29, 175, a.A, 230, 192, l.f94883k, 235, 150, 159, 36, h.f95111k, 38, 200, WKSRecord.Service.CISCO_SYS, 54, 228, 146, 218, 234, 117, 203, 29, e1.Y2, 144, f.f95302s, 22, 150, 201, 117, 62, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 164, 13, WKSRecord.Service.NETBIOS_NS, 245, 127, 67, f.f95293j, 28, 155, 43, 203, 107, e1.Z2, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, 185, 112, WKSRecord.Service.INGRES_NET, 230, 245, 63, 197, 190, 250, 106, 185, 221, 175, 64, 114, 71, a.K, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, a.A, 4, 107, e1.Y2, 7, 94, 166, p1.f96724s4, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, f.f95296m, 154, 36, 73, 127, l.f94881i, WKSRecord.Service.PROFILE, f.f95292i, 180, 234, 197, 158, 177, 68, 122, 93, l.f94881i, 15, 160, l.f94888p, f.f95304u, 66, WKSRecord.Service.NETBIOS_SSN, 153, 185, 202, 167, 179, 25, 220, e1.Y2, 96, 210, 231, WKSRecord.Service.PROFILE, h.f95111k, f.f95301r, 181, 241, 59, 52, 172, 25, 49, e1.Y2, 211, 189, 64, 54, 108, 153, WKSRecord.Service.CISCO_SYS, 63, 96, 103, 82, 186}};

    /* renamed from: c  reason: collision with root package name */
    private static final int f27105c = 301;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f27106d = new int[256];

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f27107e = new int[255];

    static {
        int i10 = 1;
        for (int i11 = 0; i11 < 255; i11++) {
            f27107e[i11] = i10;
            f27106d[i10] = i11;
            i10 <<= 1;
            if (i10 >= 256) {
                i10 ^= 301;
            }
        }
    }

    private i() {
    }

    private static String a(CharSequence charSequence, int i10) {
        return b(charSequence, 0, charSequence.length(), i10);
    }

    private static String b(CharSequence charSequence, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15 = 0;
        while (true) {
            int[] iArr = f27103a;
            if (i15 >= iArr.length) {
                i15 = -1;
                break;
            } else if (iArr[i15] == i12) {
                break;
            } else {
                i15++;
            }
        }
        if (i15 >= 0) {
            int[] iArr2 = f27104b[i15];
            char[] cArr = new char[i12];
            for (int i16 = 0; i16 < i12; i16++) {
                cArr[i16] = 0;
            }
            for (int i17 = i10; i17 < i10 + i11; i17++) {
                int i18 = i12 - 1;
                char charAt = cArr[i18] ^ charSequence.charAt(i17);
                while (i18 > 0) {
                    if (charAt == 0 || (i14 = iArr2[i18]) == 0) {
                        cArr[i18] = cArr[i18 - 1];
                    } else {
                        char c10 = cArr[i18 - 1];
                        int[] iArr3 = f27107e;
                        int[] iArr4 = f27106d;
                        cArr[i18] = (char) (iArr3[(iArr4[charAt] + iArr4[i14]) % 255] ^ c10);
                    }
                    i18--;
                }
                if (charAt == 0 || (i13 = iArr2[0]) == 0) {
                    cArr[0] = 0;
                } else {
                    int[] iArr5 = f27107e;
                    int[] iArr6 = f27106d;
                    cArr[0] = (char) iArr5[(iArr6[charAt] + iArr6[i13]) % 255];
                }
            }
            char[] cArr2 = new char[i12];
            for (int i19 = 0; i19 < i12; i19++) {
                cArr2[i19] = cArr[(i12 - i19) - 1];
            }
            return String.valueOf(cArr2);
        }
        throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i12)));
    }

    public static String c(String str, k kVar) {
        if (str.length() == kVar.b()) {
            StringBuilder sb2 = new StringBuilder(kVar.b() + kVar.d());
            sb2.append(str);
            int g10 = kVar.g();
            if (g10 == 1) {
                sb2.append(a(str, kVar.d()));
            } else {
                sb2.setLength(sb2.capacity());
                int[] iArr = new int[g10];
                int[] iArr2 = new int[g10];
                int[] iArr3 = new int[g10];
                int i10 = 0;
                while (i10 < g10) {
                    int i11 = i10 + 1;
                    iArr[i10] = kVar.c(i11);
                    iArr2[i10] = kVar.e(i11);
                    iArr3[i10] = 0;
                    if (i10 > 0) {
                        iArr3[i10] = iArr3[i10 - 1] + iArr[i10];
                    }
                    i10 = i11;
                }
                for (int i12 = 0; i12 < g10; i12++) {
                    StringBuilder sb3 = new StringBuilder(iArr[i12]);
                    for (int i13 = i12; i13 < kVar.b(); i13 += g10) {
                        sb3.append(str.charAt(i13));
                    }
                    String a10 = a(sb3.toString(), iArr2[i12]);
                    int i14 = i12;
                    int i15 = 0;
                    while (i14 < iArr2[i12] * g10) {
                        sb2.setCharAt(kVar.b() + i14, a10.charAt(i15));
                        i14 += g10;
                        i15++;
                    }
                }
            }
            return sb2.toString();
        }
        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
    }
}
