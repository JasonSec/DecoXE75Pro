package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class e extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50690b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50691c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50692d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50693e;

    /* renamed from: f  reason: collision with root package name */
    private int f50694f;

    /* renamed from: g  reason: collision with root package name */
    private f f50695g = null;

    /* renamed from: h  reason: collision with root package name */
    private boolean f50696h;

    /* renamed from: i  reason: collision with root package name */
    private int f50697i;

    public e(f fVar, int i10) {
        super(fVar);
        if (i10 > fVar.getBlockSize() * 8 || i10 < 8 || i10 % 8 != 0) {
            throw new IllegalArgumentException("CFB" + i10 + " not supported");
        }
        this.f50695g = fVar;
        this.f50694f = i10 / 8;
        this.f50690b = new byte[fVar.getBlockSize()];
        this.f50691c = new byte[fVar.getBlockSize()];
        this.f50692d = new byte[fVar.getBlockSize()];
        this.f50693e = new byte[this.f50694f];
    }

    private byte i(byte b10) {
        if (this.f50697i == 0) {
            this.f50695g.d(this.f50691c, 0, this.f50692d, 0);
        }
        byte[] bArr = this.f50693e;
        int i10 = this.f50697i;
        bArr[i10] = b10;
        byte[] bArr2 = this.f50692d;
        int i11 = i10 + 1;
        this.f50697i = i11;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        int i12 = this.f50694f;
        if (i11 == i12) {
            this.f50697i = 0;
            byte[] bArr3 = this.f50691c;
            System.arraycopy(bArr3, i12, bArr3, 0, bArr3.length - i12);
            byte[] bArr4 = this.f50693e;
            byte[] bArr5 = this.f50691c;
            int length = bArr5.length;
            int i13 = this.f50694f;
            System.arraycopy(bArr4, 0, bArr5, length - i13, i13);
        }
        return b11;
    }

    private byte k(byte b10) {
        if (this.f50697i == 0) {
            this.f50695g.d(this.f50691c, 0, this.f50692d, 0);
        }
        byte[] bArr = this.f50692d;
        int i10 = this.f50697i;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        byte[] bArr2 = this.f50693e;
        int i11 = i10 + 1;
        this.f50697i = i11;
        bArr2[i10] = b11;
        int i12 = this.f50694f;
        if (i11 == i12) {
            this.f50697i = 0;
            byte[] bArr3 = this.f50691c;
            System.arraycopy(bArr3, i12, bArr3, 0, bArr3.length - i12);
            byte[] bArr4 = this.f50693e;
            byte[] bArr5 = this.f50691c;
            int length = bArr5.length;
            int i13 = this.f50694f;
            System.arraycopy(bArr4, 0, bArr5, length - i13, i13);
        }
        return b11;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f50696h = z10;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            int length = a10.length;
            byte[] bArr = this.f50690b;
            if (length < bArr.length) {
                System.arraycopy(a10, 0, bArr, bArr.length - a10.length, a10.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.f50690b;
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
            if (v1Var.b() != null) {
                fVar = this.f50695g;
                kVar = v1Var.b();
            } else {
                return;
            }
        } else {
            reset();
            if (kVar != null) {
                fVar = this.f50695g;
            } else {
                return;
            }
        }
        fVar.a(true, kVar);
    }

    public String b() {
        return this.f50695g.b() + "/CFB" + (this.f50694f * 8);
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50694f, bArr2, i11);
        return this.f50694f;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) throws DataLengthException, IllegalStateException {
        return this.f50696h ? k(b10) : i(b10);
    }

    public int getBlockSize() {
        return this.f50694f;
    }

    public int h(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50694f, bArr2, i11);
        return this.f50694f;
    }

    public int j(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50694f, bArr2, i11);
        return this.f50694f;
    }

    public byte[] l() {
        return a.p(this.f50691c);
    }

    public void reset() {
        byte[] bArr = this.f50690b;
        System.arraycopy(bArr, 0, this.f50691c, 0, bArr.length);
        a.d0(this.f50693e, (byte) 0);
        this.f50697i = 0;
        this.f50695g.reset();
    }
}
