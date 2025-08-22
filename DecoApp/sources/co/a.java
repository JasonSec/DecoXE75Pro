package co;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.w1;

public class a implements b {

    /* renamed from: f  reason: collision with root package name */
    private static final BigInteger f22486f = BigInteger.valueOf(16);

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f22487g = BigInteger.valueOf(6);

    /* renamed from: h  reason: collision with root package name */
    private static byte[] f22488h = {BinaryMemcacheOpcodes.APPEND, 3, 5, 8, 9, 4, 2, BinaryMemcacheOpcodes.PREPEND, 0, 13, 11, 6, 7, 10, 12, 1};

    /* renamed from: i  reason: collision with root package name */
    private static byte[] f22489i = {8, BinaryMemcacheOpcodes.PREPEND, 6, 1, 5, 2, 11, 12, 3, 4, 13, 10, BinaryMemcacheOpcodes.APPEND, 9, 0, 7};

    /* renamed from: a  reason: collision with root package name */
    private b f22490a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f22491b;

    /* renamed from: c  reason: collision with root package name */
    private int f22492c;

    /* renamed from: d  reason: collision with root package name */
    private int f22493d = 0;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f22494e;

    public a(b bVar) {
        this.f22490a = bVar;
    }

    private static byte[] e(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    private byte[] f(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] d10 = this.f22490a.d(bArr, i10, i11);
        int i12 = (this.f22492c + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, d10);
        BigInteger bigInteger2 = f22486f;
        BigInteger mod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = f22487g;
        if (!mod.equals(bigInteger3)) {
            if (this.f22494e.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                bigInteger = this.f22494e.subtract(bigInteger);
            } else {
                throw new InvalidCipherTextException("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
        }
        byte[] e10 = e(bigInteger);
        if ((e10[e10.length - 1] & BinaryMemcacheOpcodes.PREPEND) == 6) {
            e10[e10.length - 1] = (byte) (((e10[e10.length - 1] & 255) >>> 4) | (f22489i[(e10[e10.length - 2] & 255) >> 4] << 4));
            byte[] bArr2 = f22488h;
            byte b10 = e10[1];
            byte b11 = bArr2[b10 & BinaryMemcacheOpcodes.PREPEND];
            e10[0] = (byte) (b11 | (bArr2[(b10 & 255) >>> 4] << 4));
            byte b12 = 1;
            int i13 = 0;
            boolean z10 = false;
            for (int length = e10.length - 1; length >= e10.length - (i12 * 2); length -= 2) {
                byte[] bArr3 = f22488h;
                byte b13 = e10[length];
                byte b14 = bArr3[b13 & BinaryMemcacheOpcodes.PREPEND] | (bArr3[(b13 & 255) >>> 4] << 4);
                int i14 = length - 1;
                byte b15 = e10[i14];
                if (((b15 ^ b14) & 255) != 0) {
                    if (!z10) {
                        b12 = (b15 ^ b14) & 255;
                        z10 = true;
                        i13 = i14;
                    } else {
                        throw new InvalidCipherTextException("invalid tsums in block");
                    }
                }
            }
            e10[i13] = 0;
            int length2 = (e10.length - i13) / 2;
            byte[] bArr4 = new byte[length2];
            for (int i15 = 0; i15 < length2; i15++) {
                bArr4[i15] = e10[(i15 * 2) + i13 + 1];
            }
            this.f22493d = b12 - 1;
            return bArr4;
        }
        throw new InvalidCipherTextException("invalid forcing byte in block");
    }

    private byte[] g(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        int i12 = this.f22492c;
        int i13 = (i12 + 7) / 8;
        byte[] bArr2 = new byte[i13];
        int i14 = 1;
        int i15 = this.f22493d + 1;
        int i16 = (i12 + 13) / 16;
        int i17 = 0;
        while (i17 < i16) {
            if (i17 > i16 - i11) {
                int i18 = i16 - i17;
                System.arraycopy(bArr, (i10 + i11) - i18, bArr2, i13 - i16, i18);
            } else {
                System.arraycopy(bArr, i10, bArr2, i13 - (i17 + i11), i11);
            }
            i17 += i11;
        }
        for (int i19 = i13 - (i16 * 2); i19 != i13; i19 += 2) {
            byte b10 = bArr2[(i13 - i16) + (i19 / 2)];
            byte[] bArr3 = f22488h;
            bArr2[i19] = (byte) (bArr3[b10 & BinaryMemcacheOpcodes.PREPEND] | (bArr3[(b10 & 255) >>> 4] << 4));
            bArr2[i19 + 1] = b10;
        }
        int i20 = i13 - (i11 * 2);
        bArr2[i20] = (byte) (bArr2[i20] ^ i15);
        int i21 = i13 - 1;
        bArr2[i21] = (byte) ((bArr2[i21] << 4) | 6);
        int i22 = 8 - ((this.f22492c - 1) % 8);
        if (i22 != 8) {
            byte b11 = (byte) (bArr2[0] & (255 >>> i22));
            bArr2[0] = b11;
            bArr2[0] = (byte) ((128 >>> i22) | b11);
            i14 = 0;
        } else {
            bArr2[0] = 0;
            bArr2[1] = (byte) (bArr2[1] | 128);
        }
        return this.f22490a.d(bArr2, i14, i13 - i14);
    }

    public void a(boolean z10, k kVar) {
        e2 e2Var = kVar instanceof w1 ? (e2) ((w1) kVar).a() : (e2) kVar;
        this.f22490a.a(z10, kVar);
        BigInteger g10 = e2Var.g();
        this.f22494e = g10;
        this.f22492c = g10.bitLength();
        this.f22491b = z10;
    }

    public int b() {
        int b10 = this.f22490a.b();
        return this.f22491b ? b10 : (b10 + 1) / 2;
    }

    public int c() {
        int c10 = this.f22490a.c();
        return this.f22491b ? (c10 + 1) / 2 : c10;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f22491b ? g(bArr, i10, i11) : f(bArr, i10, i11);
    }

    public int h() {
        return this.f22493d;
    }

    public b i() {
        return this.f22490a;
    }

    public void j(int i10) {
        if (i10 <= 7) {
            this.f22493d = i10;
            return;
        }
        throw new IllegalArgumentException("padBits > 7");
    }
}
