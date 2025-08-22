package org.bouncycastle.crypto;

public class g {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f34643a;

    /* renamed from: b  reason: collision with root package name */
    protected int f34644b;

    /* renamed from: c  reason: collision with root package name */
    private final b f34645c;

    public g(b bVar) {
        this.f34645c = bVar;
    }

    public byte[] a() throws InvalidCipherTextException {
        byte[] d10 = this.f34645c.d(this.f34643a, 0, this.f34644b);
        i();
        return d10;
    }

    public int b() {
        return this.f34644b;
    }

    public int c() {
        return this.f34645c.c();
    }

    public int d() {
        return this.f34645c.b();
    }

    public b e() {
        return this.f34645c;
    }

    public void f(boolean z10, k kVar) {
        i();
        this.f34645c.a(z10, kVar);
        this.f34643a = new byte[(this.f34645c.c() + (z10 ? 1 : 0))];
        this.f34644b = 0;
    }

    public void g(byte b10) {
        int i10 = this.f34644b;
        byte[] bArr = this.f34643a;
        if (i10 < bArr.length) {
            this.f34644b = i10 + 1;
            bArr[i10] = b10;
            return;
        }
        throw new DataLengthException("attempt to process message too long for cipher");
    }

    public void h(byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            if (i11 >= 0) {
                int i12 = this.f34644b;
                int i13 = i12 + i11;
                byte[] bArr2 = this.f34643a;
                if (i13 <= bArr2.length) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f34644b += i11;
                    return;
                }
                throw new DataLengthException("attempt to process message too long for cipher");
            }
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
    }

    public void i() {
        if (this.f34643a != null) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f34643a;
                if (i10 >= bArr.length) {
                    break;
                }
                bArr[i10] = 0;
                i10++;
            }
        }
        this.f34644b = 0;
    }
}
