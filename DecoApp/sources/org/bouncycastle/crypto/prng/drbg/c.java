package org.bouncycastle.crypto.prng.drbg;

import java.math.BigInteger;
import org.bouncycastle.crypto.prng.d;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.ec.k;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class c implements f {
    private static final int A = 4096;
    private static final int B = 4096;
    private static final int C = 4096;

    /* renamed from: m  reason: collision with root package name */
    private static final BigInteger f51224m;

    /* renamed from: n  reason: collision with root package name */
    private static final BigInteger f51225n;

    /* renamed from: o  reason: collision with root package name */
    private static final BigInteger f51226o;

    /* renamed from: p  reason: collision with root package name */
    private static final BigInteger f51227p;

    /* renamed from: q  reason: collision with root package name */
    private static final BigInteger f51228q;

    /* renamed from: r  reason: collision with root package name */
    private static final BigInteger f51229r;

    /* renamed from: s  reason: collision with root package name */
    private static final BigInteger f51230s;

    /* renamed from: t  reason: collision with root package name */
    private static final BigInteger f51231t;

    /* renamed from: u  reason: collision with root package name */
    private static final BigInteger f51232u;

    /* renamed from: v  reason: collision with root package name */
    private static final BigInteger f51233v;

    /* renamed from: w  reason: collision with root package name */
    private static final BigInteger f51234w;

    /* renamed from: x  reason: collision with root package name */
    private static final BigInteger f51235x;

    /* renamed from: y  reason: collision with root package name */
    private static final b[] f51236y;

    /* renamed from: z  reason: collision with root package name */
    private static final long f51237z = 2147483648L;

    /* renamed from: a  reason: collision with root package name */
    private s f51238a;

    /* renamed from: b  reason: collision with root package name */
    private long f51239b;

    /* renamed from: c  reason: collision with root package name */
    private d f51240c;

    /* renamed from: d  reason: collision with root package name */
    private int f51241d;

    /* renamed from: e  reason: collision with root package name */
    private int f51242e;

    /* renamed from: f  reason: collision with root package name */
    private int f51243f;

    /* renamed from: g  reason: collision with root package name */
    private e.f f51244g;

    /* renamed from: h  reason: collision with root package name */
    private i f51245h;

    /* renamed from: i  reason: collision with root package name */
    private i f51246i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f51247j;

    /* renamed from: k  reason: collision with root package name */
    private int f51248k;

    /* renamed from: l  reason: collision with root package name */
    private h f51249l;

    static {
        BigInteger bigInteger = new BigInteger("6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", 16);
        f51224m = bigInteger;
        BigInteger bigInteger2 = new BigInteger("4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5", 16);
        f51225n = bigInteger2;
        BigInteger bigInteger3 = new BigInteger("c97445f45cdef9f0d3e05e1e585fc297235b82b5be8ff3efca67c59852018192", 16);
        f51226o = bigInteger3;
        BigInteger bigInteger4 = new BigInteger("b28ef557ba31dfcbdd21ac46e2a91e3c304f44cb87058ada2cb815151e610046", 16);
        f51227p = bigInteger4;
        BigInteger bigInteger5 = new BigInteger("aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", 16);
        f51228q = bigInteger5;
        BigInteger bigInteger6 = new BigInteger("3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f", 16);
        f51229r = bigInteger6;
        BigInteger bigInteger7 = new BigInteger("8e722de3125bddb05580164bfe20b8b432216a62926c57502ceede31c47816edd1e89769124179d0b695106428815065", 16);
        f51230s = bigInteger7;
        BigInteger bigInteger8 = new BigInteger("023b1660dd701d0839fd45eec36f9ee7b32e13b315dc02610aa1b636e346df671f790f84c5e09b05674dbb7e45c803dd", 16);
        f51231t = bigInteger8;
        BigInteger bigInteger9 = new BigInteger("c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", 16);
        f51232u = bigInteger9;
        BigInteger bigInteger10 = new BigInteger("11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650", 16);
        f51233v = bigInteger10;
        BigInteger bigInteger11 = new BigInteger("1b9fa3e518d683c6b65763694ac8efbaec6fab44f2276171a42726507dd08add4c3b3f4c1ebc5b1222ddba077f722943b24c3edfa0f85fe24d0c8c01591f0be6f63", 16);
        f51234w = bigInteger11;
        BigInteger bigInteger12 = new BigInteger("1f3bdba585295d9a1110d1df1f9430ef8442c5018976ff3437ef91b81dc0b8132c8d5c39c32d0e004a3092b7d327c0e7a4d26d2c7b69b58f9066652911e457779de", 16);
        f51235x = bigInteger12;
        b[] bVarArr = new b[3];
        f51236y = bVarArr;
        e.f fVar = (e.f) org.bouncycastle.asn1.nist.c.b("P-256").K();
        bVarArr[0] = new b(128, fVar.h(bigInteger, bigInteger2), fVar.h(bigInteger3, bigInteger4), 1);
        e.f fVar2 = (e.f) org.bouncycastle.asn1.nist.c.b("P-384").K();
        bVarArr[1] = new b(192, fVar2.h(bigInteger5, bigInteger6), fVar2.h(bigInteger7, bigInteger8), 1);
        e.f fVar3 = (e.f) org.bouncycastle.asn1.nist.c.b("P-521").K();
        bVarArr[2] = new b(256, fVar3.h(bigInteger9, bigInteger10), fVar3.h(bigInteger11, bigInteger12), 1);
    }

    public c(s sVar, int i10, d dVar, byte[] bArr, byte[] bArr2) {
        this(f51236y, sVar, i10, dVar, bArr, bArr2);
    }

    public c(b[] bVarArr, s sVar, int i10, d dVar, byte[] bArr, byte[] bArr2) {
        this.f51249l = new k();
        this.f51238a = sVar;
        this.f51240c = dVar;
        this.f51241d = i10;
        if (g.d(bArr, 512)) {
            throw new IllegalArgumentException("Personalization string too large");
        } else if (dVar.c() < i10 || dVar.c() > 4096) {
            throw new IllegalArgumentException("EntropySource must provide between " + i10 + " and " + 4096 + " bits");
        } else {
            byte[] C2 = a.C(c(), bArr2, bArr);
            int i11 = 0;
            while (true) {
                if (i11 == bVarArr.length) {
                    break;
                } else if (i10 > bVarArr[i11].e()) {
                    i11++;
                } else if (g.a(sVar) >= bVarArr[i11].e()) {
                    this.f51242e = bVarArr[i11].f();
                    this.f51243f = bVarArr[i11].b() / 8;
                    this.f51245h = bVarArr[i11].c();
                    this.f51246i = bVarArr[i11].d();
                } else {
                    throw new IllegalArgumentException("Requested security strength is not supported by digest");
                }
            }
            if (this.f51245h != null) {
                byte[] c10 = g.c(this.f51238a, C2, this.f51242e);
                this.f51247j = c10;
                this.f51248k = c10.length;
                this.f51239b = 0;
                return;
            }
            throw new IllegalArgumentException("security strength cannot be greater than 256 bits");
        }
    }

    private byte[] c() {
        byte[] a10 = this.f51240c.a();
        if (a10.length >= (this.f51241d + 7) / 8) {
            return a10;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private BigInteger d(i iVar, BigInteger bigInteger) {
        return this.f51249l.a(iVar, bigInteger).B().f().v();
    }

    private byte[] e(byte[] bArr, int i10) {
        int i11 = i10 % 8;
        if (i11 == 0) {
            return bArr;
        }
        int i12 = 8 - i11;
        int length = bArr.length - 1;
        byte b10 = 0;
        while (length >= 0) {
            byte b11 = bArr[length] & 255;
            bArr[length] = (byte) ((b10 >> (8 - i12)) | (b11 << i12));
            length--;
            b10 = b11;
        }
        return bArr;
    }

    private byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            return bArr;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    public int a(byte[] bArr, byte[] bArr2, boolean z10) {
        BigInteger bigInteger;
        int length = bArr.length * 8;
        int length2 = bArr.length / this.f51243f;
        if (g.d(bArr2, 512)) {
            throw new IllegalArgumentException("Additional input too large");
        } else if (this.f51239b + ((long) length2) > f51237z) {
            return -1;
        } else {
            if (z10) {
                b(bArr2);
                bArr2 = null;
            }
            if (bArr2 != null) {
                bigInteger = new BigInteger(1, f(this.f51247j, g.c(this.f51238a, bArr2, this.f51242e)));
            } else {
                bigInteger = new BigInteger(1, this.f51247j);
            }
            int i10 = 0;
            a.d0(bArr, (byte) 0);
            int i11 = 0;
            for (int i12 = 0; i12 < length2; i12++) {
                bigInteger = d(this.f51245h, bigInteger);
                byte[] byteArray = d(this.f51246i, bigInteger).toByteArray();
                int length3 = byteArray.length;
                int i13 = this.f51243f;
                if (length3 > i13) {
                    System.arraycopy(byteArray, byteArray.length - i13, bArr, i11, i13);
                } else {
                    System.arraycopy(byteArray, 0, bArr, (i13 - byteArray.length) + i11, byteArray.length);
                }
                i11 += this.f51243f;
                this.f51239b++;
            }
            if (i11 < bArr.length) {
                bigInteger = d(this.f51245h, bigInteger);
                byte[] byteArray2 = d(this.f51246i, bigInteger).toByteArray();
                int length4 = bArr.length - i11;
                int length5 = byteArray2.length;
                int i14 = this.f51243f;
                if (length5 > i14) {
                    i10 = byteArray2.length - i14;
                } else {
                    i11 += i14 - byteArray2.length;
                }
                System.arraycopy(byteArray2, i10, bArr, i11, length4);
                this.f51239b++;
            }
            this.f51247j = b.b(this.f51248k, d(this.f51245h, bigInteger));
            return length;
        }
    }

    public void b(byte[] bArr) {
        if (!g.d(bArr, 512)) {
            this.f51247j = g.c(this.f51238a, a.C(e(this.f51247j, this.f51242e), c(), bArr), this.f51242e);
            this.f51239b = 0;
            return;
        }
        throw new IllegalArgumentException("Additional input string too large");
    }

    public int getBlockSize() {
        return this.f51243f * 8;
    }
}
