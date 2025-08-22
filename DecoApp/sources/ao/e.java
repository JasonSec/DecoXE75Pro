package ao;

import org.bouncycastle.crypto.r;

public class e implements r {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f22414a;

    /* renamed from: b  reason: collision with root package name */
    private final int f22415b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f22416c;

    public e(byte[] bArr, int i10) {
        this(bArr, i10, (byte[]) null);
    }

    public e(byte[] bArr, int i10, byte[] bArr2) {
        this.f22414a = bArr;
        this.f22415b = i10;
        this.f22416c = bArr2;
    }

    public byte[] a() {
        return this.f22416c;
    }

    public int b() {
        return this.f22415b;
    }

    public byte[] c() {
        return this.f22414a;
    }
}
