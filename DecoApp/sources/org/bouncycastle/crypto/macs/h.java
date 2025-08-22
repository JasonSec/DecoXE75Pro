package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.v;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.a;

public class h implements a0 {

    /* renamed from: j  reason: collision with root package name */
    private static final int f50534j = 8;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50535a;

    /* renamed from: b  reason: collision with root package name */
    private int f50536b;

    /* renamed from: c  reason: collision with root package name */
    private int f50537c;

    /* renamed from: d  reason: collision with root package name */
    private int f50538d;

    /* renamed from: e  reason: collision with root package name */
    private v f50539e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50540f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50541g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50542h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50543i = false;

    public h(int i10, int i11) {
        this.f50539e = new v(i10);
        int i12 = i10 / 8;
        this.f50538d = i12;
        this.f50537c = i11 / 8;
        this.f50540f = new byte[i12];
        this.f50542h = new byte[i12];
        this.f50541g = new byte[i12];
        this.f50535a = new byte[i12];
    }

    private void d(byte[] bArr, int i10) {
        e(this.f50540f, 0, bArr, i10, this.f50541g);
        this.f50539e.d(this.f50541g, 0, this.f50540f, 0);
    }

    private void e(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3) {
        int length = bArr.length - i10;
        int i12 = this.f50538d;
        if (length < i12 || bArr2.length - i11 < i12 || bArr3.length < i12) {
            throw new IllegalArgumentException("some of input buffers too short");
        }
        for (int i13 = 0; i13 < this.f50538d; i13++) {
            bArr3[i13] = (byte) (bArr[i13 + i10] ^ bArr2[i13 + i11]);
        }
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof n1) {
            this.f50539e.a(true, kVar);
            this.f50543i = true;
            reset();
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to DSTU7624Mac");
    }

    public String b() {
        return "DSTU7624Mac";
    }

    public int c() {
        return this.f50537c;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        int i11 = this.f50536b;
        byte[] bArr2 = this.f50535a;
        if (i11 % bArr2.length == 0) {
            e(this.f50540f, 0, bArr2, 0, this.f50541g);
            e(this.f50541g, 0, this.f50542h, 0, this.f50540f);
            v vVar = this.f50539e;
            byte[] bArr3 = this.f50540f;
            vVar.d(bArr3, 0, bArr3, 0);
            int i12 = this.f50537c;
            if (i12 + i10 <= bArr.length) {
                System.arraycopy(this.f50540f, 0, bArr, i10, i12);
                reset();
                return this.f50537c;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new DataLengthException("input must be a multiple of blocksize");
    }

    public void reset() {
        a.d0(this.f50540f, (byte) 0);
        a.d0(this.f50541g, (byte) 0);
        a.d0(this.f50542h, (byte) 0);
        a.d0(this.f50535a, (byte) 0);
        this.f50539e.reset();
        if (this.f50543i) {
            v vVar = this.f50539e;
            byte[] bArr = this.f50542h;
            vVar.d(bArr, 0, bArr, 0);
        }
        this.f50536b = 0;
    }

    public void update(byte b10) {
        int i10 = this.f50536b;
        byte[] bArr = this.f50535a;
        if (i10 == bArr.length) {
            d(bArr, 0);
            this.f50536b = 0;
        }
        byte[] bArr2 = this.f50535a;
        int i11 = this.f50536b;
        this.f50536b = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int blockSize = this.f50539e.getBlockSize();
            int i12 = this.f50536b;
            int i13 = blockSize - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50535a, i12, i13);
                d(this.f50535a, 0);
                this.f50536b = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > blockSize) {
                    d(bArr, i10);
                    i11 -= blockSize;
                    i10 += blockSize;
                }
            }
            System.arraycopy(bArr, i10, this.f50535a, this.f50536b, i11);
            this.f50536b += i11;
            return;
        }
        throw new IllegalArgumentException("can't have a negative input length!");
    }
}
