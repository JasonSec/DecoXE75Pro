package org.bouncycastle.crypto.prng.drbg;

import com.tplink.tpm5.component.more.wan.b;
import java.util.Hashtable;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.j;

class g {

    /* renamed from: a  reason: collision with root package name */
    static final Hashtable f51269a;

    static {
        Hashtable hashtable = new Hashtable();
        f51269a = hashtable;
        hashtable.put("SHA-1", j.g(128));
        hashtable.put("SHA-224", j.g(192));
        hashtable.put("SHA-256", j.g(256));
        hashtable.put("SHA-384", j.g(256));
        hashtable.put("SHA-512", j.g(256));
        hashtable.put(f.f94473h, j.g(192));
        hashtable.put("SHA-512/256", j.g(256));
    }

    g() {
    }

    static int a(s sVar) {
        return ((Integer) f51269a.get(sVar.b())).intValue();
    }

    static int b(a0 a0Var) {
        String b10 = a0Var.b();
        return ((Integer) f51269a.get(b10.substring(0, b10.indexOf(b.K)))).intValue();
    }

    static byte[] c(s sVar, byte[] bArr, int i10) {
        int i11 = (i10 + 7) / 8;
        byte[] bArr2 = new byte[i11];
        int e10 = i11 / sVar.e();
        int e11 = sVar.e();
        byte[] bArr3 = new byte[e11];
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 0; i14 <= e10; i14++) {
            sVar.update((byte) i12);
            sVar.update((byte) (i10 >> 24));
            sVar.update((byte) (i10 >> 16));
            sVar.update((byte) (i10 >> 8));
            sVar.update((byte) i10);
            sVar.update(bArr, 0, bArr.length);
            sVar.doFinal(bArr3, 0);
            int i15 = i14 * e11;
            int i16 = i11 - i15;
            if (i16 > e11) {
                i16 = e11;
            }
            System.arraycopy(bArr3, 0, bArr2, i15, i16);
            i12++;
        }
        int i17 = i10 % 8;
        if (i17 != 0) {
            int i18 = 8 - i17;
            byte b10 = 0;
            while (i13 != i11) {
                byte b11 = bArr2[i13] & 255;
                bArr2[i13] = (byte) ((b10 << (8 - i18)) | (b11 >>> i18));
                i13++;
                b10 = b11;
            }
        }
        return bArr2;
    }

    static boolean d(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }
}
