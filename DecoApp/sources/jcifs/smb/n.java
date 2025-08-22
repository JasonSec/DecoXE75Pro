package jcifs.smb;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Objects;
import org.bouncycastle.asn1.y;

class n {

    /* renamed from: c  reason: collision with root package name */
    private static byte[] f91916c = {4, 1};

    /* renamed from: d  reason: collision with root package name */
    private static int f91917d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static int f91918e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static int f91919f = 4;

    /* renamed from: a  reason: collision with root package name */
    private y f91920a;

    /* renamed from: b  reason: collision with root package name */
    private String f91921b;

    n(y yVar, String str) {
        this.f91920a = yVar;
        this.f91921b = str;
    }

    n(byte[] bArr) {
        if (bArr.length >= f91917d + f91918e) {
            int i10 = 0;
            while (true) {
                byte[] bArr2 = f91916c;
                if (i10 >= bArr2.length) {
                    int i11 = i10 + 1;
                    int i12 = i11 + 1;
                    int i13 = ((bArr[i10] << 8) & 65280) | (bArr[i11] & 255);
                    int i14 = i12 + i13;
                    if (bArr.length >= i14) {
                        byte[] bArr3 = new byte[i13];
                        System.arraycopy(bArr, i12, bArr3, 0, i13);
                        this.f91920a = y.e0(bArr3);
                        if (bArr.length >= f91919f + i14) {
                            int i15 = i14 + 1;
                            int i16 = i15 + 1;
                            int i17 = i16 + 1;
                            byte b10 = ((bArr[i15] << 16) & 16711680) | ((bArr[i14] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) | ((bArr[i16] << 8) & 65280);
                            int i18 = i17 + 1;
                            byte b11 = b10 | (bArr[i17] & 255);
                            if (bArr.length >= i18 + b11) {
                                this.f91921b = new String(bArr, i18, b11);
                                return;
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    }
                    throw new IllegalArgumentException();
                } else if (bArr2[i10] == bArr[i10]) {
                    i10++;
                } else {
                    throw new IllegalArgumentException();
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!Objects.equals(this.f91920a, nVar.f91920a)) {
            return false;
        }
        String str = this.f91921b;
        if (str == null && nVar.f91921b == null) {
            return true;
        }
        return str != null && str.equalsIgnoreCase(nVar.f91921b);
    }

    public int hashCode() {
        return this.f91920a.hashCode();
    }

    public String toString() {
        return this.f91921b;
    }
}
