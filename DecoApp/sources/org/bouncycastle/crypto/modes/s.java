package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class s extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50861b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50862c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50863d;

    /* renamed from: e  reason: collision with root package name */
    private int f50864e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50865f;

    /* renamed from: g  reason: collision with root package name */
    private f f50866g;

    public s(f fVar) {
        super(fVar);
        this.f50866g = fVar;
        this.f50861b = new byte[fVar.getBlockSize()];
        this.f50862c = new byte[fVar.getBlockSize()];
        this.f50863d = new byte[fVar.getBlockSize()];
    }

    private void h() {
    }

    private void i(int i10) {
        while (true) {
            byte[] bArr = this.f50862c;
            if (i10 < bArr.length) {
                int i11 = i10 + 1;
                byte b10 = (byte) (bArr[i10] + 1);
                bArr[i10] = b10;
                if (b10 == 0) {
                    i10 = i11;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        this.f50865f = true;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            byte[] bArr = this.f50861b;
            a.d0(bArr, (byte) 0);
            System.arraycopy(a10, 0, this.f50861b, bArr.length - a10.length, a10.length);
            k b10 = v1Var.b();
            if (b10 != null) {
                this.f50866g.a(true, b10);
            }
            reset();
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed");
    }

    public String b() {
        return this.f50866g.b() + "/KCTR";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (bArr.length - i10 < getBlockSize()) {
            throw new DataLengthException("input buffer too short");
        } else if (bArr2.length - i11 >= getBlockSize()) {
            c(bArr, i10, getBlockSize(), bArr2, i11);
            return getBlockSize();
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        int i10 = this.f50864e;
        if (i10 == 0) {
            i(0);
            h();
            this.f50866g.d(this.f50862c, 0, this.f50863d, 0);
            byte[] bArr = this.f50863d;
            int i11 = this.f50864e;
            this.f50864e = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.f50863d;
        int i12 = i10 + 1;
        this.f50864e = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.f50862c.length) {
            this.f50864e = 0;
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50866g.getBlockSize();
    }

    public void reset() {
        if (this.f50865f) {
            this.f50866g.d(this.f50861b, 0, this.f50862c, 0);
        }
        this.f50866g.reset();
        this.f50864e = 0;
    }
}
