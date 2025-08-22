package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;

public class x extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private int f50917b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50918c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50919d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50920e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50921f;

    /* renamed from: g  reason: collision with root package name */
    private final f f50922g;

    public x(f fVar, int i10) {
        super(fVar);
        if (i10 > fVar.getBlockSize() * 8 || i10 < 8 || i10 % 8 != 0) {
            throw new IllegalArgumentException("0FB" + i10 + " not supported");
        }
        this.f50922g = fVar;
        this.f50921f = i10 / 8;
        this.f50918c = new byte[fVar.getBlockSize()];
        this.f50919d = new byte[fVar.getBlockSize()];
        this.f50920e = new byte[fVar.getBlockSize()];
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            int length = a10.length;
            byte[] bArr = this.f50918c;
            if (length < bArr.length) {
                System.arraycopy(a10, 0, bArr, bArr.length - a10.length, a10.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.f50918c;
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
                fVar = this.f50922g;
                kVar = v1Var.b();
            } else {
                return;
            }
        } else {
            reset();
            if (kVar != null) {
                fVar = this.f50922g;
            } else {
                return;
            }
        }
        fVar.a(true, kVar);
    }

    public String b() {
        return this.f50922g.b() + "/OFB" + (this.f50921f * 8);
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50921f, bArr2, i11);
        return this.f50921f;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) throws DataLengthException, IllegalStateException {
        if (this.f50917b == 0) {
            this.f50922g.d(this.f50919d, 0, this.f50920e, 0);
        }
        byte[] bArr = this.f50920e;
        int i10 = this.f50917b;
        int i11 = i10 + 1;
        this.f50917b = i11;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i12 = this.f50921f;
        if (i11 == i12) {
            this.f50917b = 0;
            byte[] bArr2 = this.f50919d;
            System.arraycopy(bArr2, i12, bArr2, 0, bArr2.length - i12);
            byte[] bArr3 = this.f50920e;
            byte[] bArr4 = this.f50919d;
            int length = bArr4.length;
            int i13 = this.f50921f;
            System.arraycopy(bArr3, 0, bArr4, length - i13, i13);
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50921f;
    }

    public void reset() {
        byte[] bArr = this.f50918c;
        System.arraycopy(bArr, 0, this.f50919d, 0, bArr.length);
        this.f50917b = 0;
        this.f50922g.reset();
    }
}
