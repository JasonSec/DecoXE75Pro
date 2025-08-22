package co;

import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class b implements org.bouncycastle.crypto.b {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f22495a;

    /* renamed from: b  reason: collision with root package name */
    private s f22496b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.crypto.b f22497c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f22498d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f22499e;

    public b(org.bouncycastle.crypto.b bVar) {
        this(bVar, f.c(), (byte[]) null);
    }

    public b(org.bouncycastle.crypto.b bVar, s sVar) {
        this(bVar, sVar, (byte[]) null);
    }

    public b(org.bouncycastle.crypto.b bVar, s sVar, s sVar2, byte[] bArr) {
        this.f22497c = bVar;
        this.f22496b = sVar2;
        this.f22495a = new byte[sVar.e()];
        sVar.reset();
        if (bArr != null) {
            sVar.update(bArr, 0, bArr.length);
        }
        sVar.doFinal(this.f22495a, 0);
    }

    public b(org.bouncycastle.crypto.b bVar, s sVar, byte[] bArr) {
        this(bVar, sVar, sVar, bArr);
    }

    private byte[] h(byte[] bArr, int i10, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        int e10 = this.f22496b.e();
        byte[] bArr3 = new byte[e10];
        byte[] bArr4 = new byte[4];
        this.f22496b.reset();
        int i13 = 0;
        while (i13 < i12 / e10) {
            o.h(i13, bArr4, 0);
            this.f22496b.update(bArr, i10, i11);
            this.f22496b.update(bArr4, 0, 4);
            this.f22496b.doFinal(bArr3, 0);
            System.arraycopy(bArr3, 0, bArr2, i13 * e10, e10);
            i13++;
        }
        int i14 = e10 * i13;
        if (i14 < i12) {
            o.h(i13, bArr4, 0);
            this.f22496b.update(bArr, i10, i11);
            this.f22496b.update(bArr4, 0, 4);
            this.f22496b.doFinal(bArr3, 0);
            System.arraycopy(bArr3, 0, bArr2, i14, i12 - i14);
        }
        return bArr2;
    }

    public void a(boolean z10, k kVar) {
        this.f22498d = kVar instanceof w1 ? ((w1) kVar).b() : n.f();
        this.f22497c.a(z10, kVar);
        this.f22499e = z10;
    }

    public int b() {
        int b10 = this.f22497c.b();
        return this.f22499e ? b10 : (b10 - 1) - (this.f22495a.length * 2);
    }

    public int c() {
        int c10 = this.f22497c.c();
        return this.f22499e ? (c10 - 1) - (this.f22495a.length * 2) : c10;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f22499e ? f(bArr, i10, i11) : e(bArr, i10, i11);
    }

    public byte[] e(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        byte[] bArr3;
        byte[] d10 = this.f22497c.d(bArr, i10, i11);
        int b10 = this.f22497c.b();
        byte[] bArr4 = new byte[b10];
        boolean z10 = b10 < (this.f22495a.length * 2) + 1;
        if (d10.length <= b10) {
            System.arraycopy(d10, 0, bArr4, b10 - d10.length, d10.length);
        } else {
            System.arraycopy(d10, 0, bArr4, 0, b10);
            z10 = true;
        }
        byte[] bArr5 = this.f22495a;
        byte[] h10 = h(bArr4, bArr5.length, b10 - bArr5.length, bArr5.length);
        int i12 = 0;
        while (true) {
            bArr2 = this.f22495a;
            if (i12 == bArr2.length) {
                break;
            }
            bArr4[i12] = (byte) (bArr4[i12] ^ h10[i12]);
            i12++;
        }
        byte[] h11 = h(bArr4, 0, bArr2.length, b10 - bArr2.length);
        for (int length = this.f22495a.length; length != b10; length++) {
            bArr4[length] = (byte) (bArr4[length] ^ h11[length - this.f22495a.length]);
        }
        int i13 = 0;
        boolean z11 = false;
        while (true) {
            bArr3 = this.f22495a;
            if (i13 == bArr3.length) {
                break;
            }
            if (bArr3[i13] != bArr4[bArr3.length + i13]) {
                z11 = true;
            }
            i13++;
        }
        int i14 = b10;
        for (int length2 = bArr3.length * 2; length2 != b10; length2++) {
            if ((bArr4[length2] != 0) && (i14 == b10)) {
                i14 = length2;
            }
        }
        boolean z12 = i14 > b10 + -1;
        boolean z13 = bArr4[i14] != 1;
        int i15 = i14 + 1;
        if (!(z12 | z13) && !(z10 | z11)) {
            int i16 = b10 - i15;
            byte[] bArr6 = new byte[i16];
            System.arraycopy(bArr4, i15, bArr6, 0, i16);
            a.d0(bArr4, (byte) 0);
            return bArr6;
        }
        a.d0(bArr4, (byte) 0);
        throw new InvalidCipherTextException("data wrong");
    }

    public byte[] f(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (i11 <= c()) {
            int c10 = c() + 1 + (this.f22495a.length * 2);
            byte[] bArr2 = new byte[c10];
            int i12 = c10 - i11;
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            bArr2[i12 - 1] = 1;
            byte[] bArr3 = this.f22495a;
            System.arraycopy(bArr3, 0, bArr2, bArr3.length, bArr3.length);
            int length = this.f22495a.length;
            byte[] bArr4 = new byte[length];
            this.f22498d.nextBytes(bArr4);
            byte[] h10 = h(bArr4, 0, length, c10 - this.f22495a.length);
            for (int length2 = this.f22495a.length; length2 != c10; length2++) {
                bArr2[length2] = (byte) (bArr2[length2] ^ h10[length2 - this.f22495a.length]);
            }
            System.arraycopy(bArr4, 0, bArr2, 0, this.f22495a.length);
            byte[] bArr5 = this.f22495a;
            byte[] h11 = h(bArr2, bArr5.length, c10 - bArr5.length, bArr5.length);
            for (int i13 = 0; i13 != this.f22495a.length; i13++) {
                bArr2[i13] = (byte) (bArr2[i13] ^ h11[i13]);
            }
            return this.f22497c.d(bArr2, 0, c10);
        }
        throw new DataLengthException("input data too long");
    }

    public org.bouncycastle.crypto.b g() {
        return this.f22497c;
    }
}
