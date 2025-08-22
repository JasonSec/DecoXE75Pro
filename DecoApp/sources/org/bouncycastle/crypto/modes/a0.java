package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;

public class a0 implements f {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50658a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50659b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50660c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50661d;

    /* renamed from: e  reason: collision with root package name */
    private f f50662e;

    /* renamed from: f  reason: collision with root package name */
    private int f50663f;

    /* renamed from: g  reason: collision with root package name */
    private int f50664g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f50665h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50666i;

    public a0(f fVar, boolean z10) {
        this.f50662e = fVar;
        this.f50666i = z10;
        int blockSize = fVar.getBlockSize();
        this.f50664g = blockSize;
        this.f50658a = new byte[blockSize];
        this.f50659b = new byte[blockSize];
        this.f50660c = new byte[blockSize];
        this.f50661d = new byte[blockSize];
    }

    private int c(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12 = this.f50664g;
        if (i10 + i12 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            int i13 = 0;
            this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
            for (int i14 = 0; i14 < this.f50664g; i14++) {
                bArr2[i11 + i14] = h(bArr[i10 + i14], i14);
            }
            while (true) {
                int i15 = this.f50664g;
                if (i13 >= i15) {
                    return i15;
                }
                this.f50659b[i13] = bArr[i10 + i13];
                i13++;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12;
        int i13 = this.f50664g;
        if (i10 + i13 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + i13 <= bArr2.length) {
            int i14 = this.f50663f;
            if (i14 == 0) {
                for (int i15 = 0; i15 < this.f50664g; i15++) {
                    this.f50659b[i15] = bArr[i10 + i15];
                }
                this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                this.f50663f += this.f50664g;
                return 0;
            } else if (i14 == i13) {
                System.arraycopy(bArr, i10, this.f50661d, 0, i13);
                byte[] bArr3 = this.f50659b;
                System.arraycopy(bArr3, 2, bArr3, 0, this.f50664g - 2);
                byte[] bArr4 = this.f50659b;
                int i16 = this.f50664g;
                byte[] bArr5 = this.f50661d;
                bArr4[i16 - 2] = bArr5[0];
                bArr4[i16 - 1] = bArr5[1];
                this.f50662e.d(bArr4, 0, this.f50660c, 0);
                int i17 = 0;
                while (true) {
                    int i18 = this.f50664g;
                    if (i17 < i18 - 2) {
                        bArr2[i11 + i17] = h(this.f50661d[i17 + 2], i17);
                        i17++;
                    } else {
                        System.arraycopy(this.f50661d, 2, this.f50659b, 0, i18 - 2);
                        this.f50663f += 2;
                        return this.f50664g - 2;
                    }
                }
            } else {
                if (i14 >= i13 + 2) {
                    System.arraycopy(bArr, i10, this.f50661d, 0, i13);
                    bArr2[i11 + 0] = h(this.f50661d[0], this.f50664g - 2);
                    bArr2[i11 + 1] = h(this.f50661d[1], this.f50664g - 1);
                    System.arraycopy(this.f50661d, 0, this.f50659b, this.f50664g - 2, 2);
                    this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                    int i19 = 0;
                    while (true) {
                        i12 = this.f50664g;
                        if (i19 >= i12 - 2) {
                            break;
                        }
                        bArr2[i11 + i19 + 2] = h(this.f50661d[i19 + 2], i19);
                        i19++;
                    }
                    System.arraycopy(this.f50661d, 2, this.f50659b, 0, i12 - 2);
                }
                return this.f50664g;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12 = this.f50664g;
        if (i10 + i12 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            int i13 = 0;
            this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
            for (int i14 = 0; i14 < this.f50664g; i14++) {
                bArr2[i11 + i14] = h(bArr[i10 + i14], i14);
            }
            while (true) {
                int i15 = this.f50664g;
                if (i13 >= i15) {
                    return i15;
                }
                this.f50659b[i13] = bArr2[i11 + i13];
                i13++;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int g(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12;
        int i13;
        int i14 = this.f50664g;
        if (i10 + i14 <= bArr.length) {
            int i15 = this.f50663f;
            if (i15 != 0) {
                if (i15 >= i14 + 2) {
                    if (i14 + i11 <= bArr2.length) {
                        this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                        int i16 = 0;
                        while (true) {
                            i12 = this.f50664g;
                            if (i16 >= i12) {
                                break;
                            }
                            bArr2[i11 + i16] = h(bArr[i10 + i16], i16);
                            i16++;
                        }
                        System.arraycopy(bArr2, i11, this.f50659b, 0, i12);
                    } else {
                        throw new OutputLengthException("output buffer too short");
                    }
                }
                return this.f50664g;
            } else if ((i14 * 2) + i11 + 2 <= bArr2.length) {
                this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                int i17 = 0;
                while (true) {
                    i13 = this.f50664g;
                    if (i17 >= i13) {
                        break;
                    }
                    bArr2[i11 + i17] = h(this.f50658a[i17], i17);
                    i17++;
                }
                System.arraycopy(bArr2, i11, this.f50659b, 0, i13);
                this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                int i18 = this.f50664g;
                bArr2[i11 + i18] = h(this.f50658a[i18 - 2], 0);
                int i19 = this.f50664g;
                bArr2[i11 + i19 + 1] = h(this.f50658a[i19 - 1], 1);
                System.arraycopy(bArr2, i11 + 2, this.f50659b, 0, this.f50664g);
                this.f50662e.d(this.f50659b, 0, this.f50660c, 0);
                int i20 = 0;
                while (true) {
                    int i21 = this.f50664g;
                    if (i20 < i21) {
                        bArr2[i21 + i11 + 2 + i20] = h(bArr[i10 + i20], i20);
                        i20++;
                    } else {
                        System.arraycopy(bArr2, i11 + i21 + 2, this.f50659b, 0, i21);
                        int i22 = this.f50663f;
                        int i23 = this.f50664g;
                        this.f50663f = i22 + (i23 * 2) + 2;
                        return (i23 * 2) + 2;
                    }
                }
            } else {
                throw new OutputLengthException("output buffer too short");
            }
        } else {
            throw new DataLengthException("input buffer too short");
        }
    }

    private byte h(byte b10, int i10) {
        return (byte) (b10 ^ this.f50660c[i10]);
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f50665h = z10;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            int length = a10.length;
            byte[] bArr = this.f50658a;
            if (length < bArr.length) {
                System.arraycopy(a10, 0, bArr, bArr.length - a10.length, a10.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.f50658a;
                    if (i10 >= bArr2.length - a10.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(a10, 0, bArr, 0, bArr.length);
            }
            reset();
            fVar = this.f50662e;
            kVar = v1Var.b();
        } else {
            reset();
            fVar = this.f50662e;
        }
        fVar.a(true, kVar);
    }

    public String b() {
        StringBuilder sb2;
        String str;
        if (this.f50666i) {
            sb2 = new StringBuilder();
            sb2.append(this.f50662e.b());
            str = "/PGPCFBwithIV";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f50662e.b());
            str = "/PGPCFB";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        return this.f50666i ? this.f50665h ? g(bArr, i10, bArr2, i11) : e(bArr, i10, bArr2, i11) : this.f50665h ? f(bArr, i10, bArr2, i11) : c(bArr, i10, bArr2, i11);
    }

    public int getBlockSize() {
        return this.f50662e.getBlockSize();
    }

    public f i() {
        return this.f50662e;
    }

    public void reset() {
        this.f50663f = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50659b;
            if (i10 != bArr.length) {
                if (this.f50666i) {
                    bArr[i10] = 0;
                } else {
                    bArr[i10] = this.f50658a[i10];
                }
                i10++;
            } else {
                this.f50662e.reset();
                return;
            }
        }
    }
}
