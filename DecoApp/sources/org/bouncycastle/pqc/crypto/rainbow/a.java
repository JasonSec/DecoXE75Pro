package org.bouncycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.pqc.crypto.rainbow.util.b;
import org.bouncycastle.pqc.crypto.rainbow.util.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f101735a;

    /* renamed from: b  reason: collision with root package name */
    private int f101736b;

    /* renamed from: c  reason: collision with root package name */
    private int f101737c;

    /* renamed from: d  reason: collision with root package name */
    private short[][][] f101738d;

    /* renamed from: e  reason: collision with root package name */
    private short[][][] f101739e;

    /* renamed from: f  reason: collision with root package name */
    private short[][] f101740f;

    /* renamed from: g  reason: collision with root package name */
    private short[] f101741g;

    public a(byte b10, byte b11, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        byte b12 = b10 & 255;
        this.f101735a = b12;
        byte b13 = b11 & 255;
        this.f101736b = b13;
        this.f101737c = b13 - b12;
        this.f101738d = sArr;
        this.f101739e = sArr2;
        this.f101740f = sArr3;
        this.f101741g = sArr4;
    }

    public a(int i10, int i11, SecureRandom secureRandom) {
        this.f101735a = i10;
        this.f101736b = i11;
        int i12 = i11 - i10;
        this.f101737c = i12;
        int[] iArr = new int[3];
        iArr[2] = i10;
        iArr[1] = i12;
        iArr[0] = i12;
        this.f101738d = (short[][][]) Array.newInstance(Short.TYPE, iArr);
        int i13 = this.f101737c;
        int i14 = this.f101735a;
        int[] iArr2 = new int[3];
        iArr2[2] = i14;
        iArr2[1] = i14;
        iArr2[0] = i13;
        this.f101739e = (short[][][]) Array.newInstance(Short.TYPE, iArr2);
        int i15 = this.f101737c;
        int[] iArr3 = new int[2];
        iArr3[1] = this.f101736b;
        iArr3[0] = i15;
        this.f101740f = (short[][]) Array.newInstance(Short.TYPE, iArr3);
        int i16 = this.f101737c;
        this.f101741g = new short[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            for (int i18 = 0; i18 < this.f101737c; i18++) {
                for (int i19 = 0; i19 < this.f101735a; i19++) {
                    this.f101738d[i17][i18][i19] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i20 = 0; i20 < i16; i20++) {
            for (int i21 = 0; i21 < this.f101735a; i21++) {
                for (int i22 = 0; i22 < this.f101735a; i22++) {
                    this.f101739e[i20][i21][i22] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i23 = 0; i23 < i16; i23++) {
            for (int i24 = 0; i24 < this.f101736b; i24++) {
                this.f101740f[i23][i24] = (short) (secureRandom.nextInt() & 255);
            }
        }
        for (int i25 = 0; i25 < i16; i25++) {
            this.f101741g[i25] = (short) (secureRandom.nextInt() & 255);
        }
    }

    public short[][][] a() {
        return this.f101738d;
    }

    public short[][][] b() {
        return this.f101739e;
    }

    public short[] c() {
        return this.f101741g;
    }

    public short[][] d() {
        return this.f101740f;
    }

    public int e() {
        return this.f101737c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f101735a == aVar.f() && this.f101736b == aVar.g() && this.f101737c == aVar.e() && c.k(this.f101738d, aVar.a()) && c.k(this.f101739e, aVar.b()) && c.j(this.f101740f, aVar.d()) && c.i(this.f101741g, aVar.c());
    }

    public int f() {
        return this.f101735a;
    }

    public int g() {
        return this.f101736b;
    }

    public short[][] h(short[] sArr) {
        int i10 = this.f101737c;
        int[] iArr = new int[2];
        iArr[1] = i10 + 1;
        int i11 = 0;
        iArr[0] = i10;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr);
        short[] sArr3 = new short[this.f101737c];
        for (int i12 = 0; i12 < this.f101737c; i12++) {
            for (int i13 = 0; i13 < this.f101735a; i13++) {
                for (int i14 = 0; i14 < this.f101735a; i14++) {
                    sArr3[i12] = b.a(sArr3[i12], b.e(b.e(this.f101739e[i12][i13][i14], sArr[i13]), sArr[i14]));
                }
            }
        }
        for (int i15 = 0; i15 < this.f101737c; i15++) {
            for (int i16 = 0; i16 < this.f101737c; i16++) {
                for (int i17 = 0; i17 < this.f101735a; i17++) {
                    short e10 = b.e(this.f101738d[i15][i16][i17], sArr[i17]);
                    short[] sArr4 = sArr2[i15];
                    sArr4[i16] = b.a(sArr4[i16], e10);
                }
            }
        }
        for (int i18 = 0; i18 < this.f101737c; i18++) {
            for (int i19 = 0; i19 < this.f101735a; i19++) {
                sArr3[i18] = b.a(sArr3[i18], b.e(this.f101740f[i18][i19], sArr[i19]));
            }
        }
        for (int i20 = 0; i20 < this.f101737c; i20++) {
            for (int i21 = this.f101735a; i21 < this.f101736b; i21++) {
                short[] sArr5 = sArr2[i20];
                int i22 = this.f101735a;
                sArr5[i21 - i22] = b.a(this.f101740f[i20][i21], sArr5[i21 - i22]);
            }
        }
        for (int i23 = 0; i23 < this.f101737c; i23++) {
            sArr3[i23] = b.a(sArr3[i23], this.f101741g[i23]);
        }
        while (true) {
            int i24 = this.f101737c;
            if (i11 >= i24) {
                return sArr2;
            }
            sArr2[i11][i24] = sArr3[i11];
            i11++;
        }
    }

    public int hashCode() {
        return (((((((((((this.f101735a * 37) + this.f101736b) * 37) + this.f101737c) * 37) + org.bouncycastle.util.a.D0(this.f101738d)) * 37) + org.bouncycastle.util.a.D0(this.f101739e)) * 37) + org.bouncycastle.util.a.C0(this.f101740f)) * 37) + org.bouncycastle.util.a.A0(this.f101741g);
    }
}
