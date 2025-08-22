package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import um.c;

public final class zbuu {
    static final Charset zba = Charset.forName(c.f98360b);
    static final Charset zbb = Charset.forName("UTF-8");
    static final Charset zbc = Charset.forName("ISO-8859-1");
    public static final byte[] zbd;
    public static final ByteBuffer zbe;
    public static final zbtl zbf;

    static {
        byte[] bArr = new byte[0];
        zbd = bArr;
        zbe = ByteBuffer.wrap(bArr);
        int i10 = zbtl.zba;
        zbtj zbtj = new zbtj(bArr, 0, 0, false, (zbti) null);
        try {
            zbtj.zba(0);
            zbf = zbtj;
        } catch (zbuw e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int zba(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    static int zbb(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    static Object zbc(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static String zbd(byte[] bArr) {
        return new String(bArr, zbb);
    }

    static boolean zbe(zbvx zbvx) {
        if (!(zbvx instanceof zbsn)) {
            return false;
        }
        zbsn zbsn = (zbsn) zbvx;
        throw null;
    }
}
