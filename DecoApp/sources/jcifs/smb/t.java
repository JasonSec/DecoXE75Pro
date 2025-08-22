package jcifs.smb;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.ShortBufferException;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import jcifs.util.b;
import jcifs.util.f;
import pe.h;
import tl.d;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f92049a = {75, 71, a.f91201k2, BinaryMemcacheOpcodes.SASL_AUTH, h.J, 35, 36, c.f91083b1};

    private t() {
    }

    static void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws ShortBufferException {
        byte[] bArr4 = new byte[7];
        byte[] bArr5 = new byte[8];
        for (int i10 = 0; i10 < bArr.length / 7; i10++) {
            System.arraycopy(bArr, i10 * 7, bArr4, 0, 7);
            b.c(bArr4).update(bArr2, 0, bArr2.length, bArr5);
            System.arraycopy(bArr5, 0, bArr3, i10 * 8, 8);
        }
    }

    static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11) {
        MessageDigest d10 = b.d(bArr);
        d10.update(bArr2);
        d10.update(bArr3, i10, i11);
        byte[] digest = d10.digest();
        byte[] bArr4 = new byte[(digest.length + bArr3.length)];
        System.arraycopy(digest, 0, bArr4, 0, digest.length);
        System.arraycopy(bArr3, 0, bArr4, digest.length, bArr3.length);
        return bArr4;
    }

    public static byte[] c(String str, String str2, String str3, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = new byte[24];
        MessageDigest e10 = b.e();
        e10.update(f.h(str3));
        MessageDigest d10 = b.d(e10.digest());
        d10.update(f.h(str2.toUpperCase()));
        d10.update(f.h(str.toUpperCase()));
        MessageDigest d11 = b.d(d10.digest());
        d11.update(bArr);
        d11.update(bArr2);
        d11.digest(bArr3, 0, 16);
        System.arraycopy(bArr2, 0, bArr3, 16, 8);
        return bArr3;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return b(bArr, bArr2, bArr3, 0, bArr3.length);
    }

    public static byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        byte[] bArr4 = new byte[8];
        MessageDigest f10 = b.f();
        f10.update(bArr2);
        f10.update(bArr3, 0, 8);
        System.arraycopy(f10.digest(), 0, bArr4, 0, 8);
        byte[] bArr5 = new byte[21];
        System.arraycopy(bArr, 0, bArr5, 0, 16);
        byte[] bArr6 = new byte[24];
        a(bArr5, bArr4, bArr6);
        return bArr6;
    }

    public static byte[] f(String str, byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = new byte[21];
        byte[] bArr3 = new byte[24];
        byte[] h10 = f.h(str);
        MessageDigest e10 = b.e();
        e10.update(h10);
        e10.digest(bArr2, 0, 16);
        a(bArr2, bArr, bArr3);
        return bArr3;
    }

    public static byte[] g(byte[] bArr, byte[] bArr2, byte[] bArr3, long j10, byte[] bArr4) {
        int length = bArr4 != null ? bArr4.length : 0;
        int i10 = length + 28;
        int i11 = i10 + 4;
        byte[] bArr5 = new byte[i11];
        jcifs.util.c.v(257, bArr5, 0);
        jcifs.util.c.v(0, bArr5, 4);
        jcifs.util.c.x(j10, bArr5, 8);
        System.arraycopy(bArr3, 0, bArr5, 16, 8);
        jcifs.util.c.v(0, bArr5, 24);
        if (bArr4 != null) {
            System.arraycopy(bArr4, 0, bArr5, 28, length);
        }
        jcifs.util.c.v(0, bArr5, i10);
        return b(bArr, bArr2, bArr5, 0, i11);
    }

    public static byte[] h(d dVar, String str, byte[] bArr) throws GeneralSecurityException {
        int i10 = 14;
        byte[] bArr2 = new byte[14];
        byte[] bArr3 = new byte[21];
        byte[] bArr4 = new byte[24];
        byte[] g10 = f.g(str, dVar.b());
        int length = g10.length;
        if (length <= 14) {
            i10 = length;
        }
        System.arraycopy(g10, 0, bArr2, 0, i10);
        a(bArr2, f92049a, bArr3);
        a(bArr3, bArr, bArr4);
        return bArr4;
    }

    public static byte[] i(String str) {
        if (str != null) {
            MessageDigest e10 = b.e();
            e10.update(f.h(str));
            return e10.digest();
        }
        throw new NullPointerException("Password parameter is required");
    }

    public static byte[] j(String str, String str2, String str3) {
        MessageDigest e10 = b.e();
        e10.update(f.h(str3));
        MessageDigest d10 = b.d(e10.digest());
        d10.update(f.h(str2.toUpperCase()));
        d10.update(f.h(str));
        return d10.digest();
    }
}
