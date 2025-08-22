package jcifs.internal.smb2;

import java.nio.charset.StandardCharsets;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.generators.a0;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.j1;

final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f91502a = f("SmbSign");

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f91503b = f("SMB2AESCMAC");

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f91504c = f("SMBSigningKey");

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f91505d = f("SmbRpc");

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f91506e = f("SMB2APP");

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f91507f = f("SMBAppKey");

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f91508g = f("ServerIn ");

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f91509h = f("SMB2AESCCM");

    /* renamed from: i  reason: collision with root package name */
    private static final byte[] f91510i = f("SMB2C2SCipherKey");

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f91511j = f("ServerOut");

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f91512k = f("SMB2AESCCM");

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f91513l = f("SMB2S2CCipherKey");

    private j() {
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        a0 a0Var = new a0(new k(new e0()));
        int length = bArr2.length + bArr3.length + 5;
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, bArr2.length + 1, bArr3.length);
        bArr4[length - 1] = Byte.MIN_VALUE;
        a0Var.a(new j1(bArr, (byte[]) null, bArr4, 32));
        byte[] bArr5 = new byte[16];
        a0Var.b(bArr5, 0, 16);
        return bArr5;
    }

    public static byte[] b(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = i10 == 785 ? f91513l : f91512k;
        if (i10 != 785) {
            bArr2 = f91511j;
        }
        return a(bArr, bArr3, bArr2);
    }

    public static byte[] c(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = i10 == 785 ? f91510i : f91509h;
        if (i10 != 785) {
            bArr2 = f91508g;
        }
        return a(bArr, bArr3, bArr2);
    }

    public static byte[] d(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = i10 == 785 ? f91504c : f91503b;
        if (i10 != 785) {
            bArr2 = f91502a;
        }
        return a(bArr, bArr3, bArr2);
    }

    public static byte[] e(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = i10 == 785 ? f91507f : f91506e;
        if (i10 != 785) {
            bArr2 = f91505d;
        }
        return a(bArr, bArr3, bArr2);
    }

    private static byte[] f(String str) {
        byte[] bArr = new byte[(str.length() + 1)];
        System.arraycopy(str.getBytes(StandardCharsets.US_ASCII), 0, bArr, 0, str.length());
        return bArr;
    }
}
