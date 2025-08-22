package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;
import org.bouncycastle.util.a;

public class f1 implements r {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f51006a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f51007b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f51008c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f51009d;

    private f1(byte[] bArr, boolean z10, byte[] bArr2, byte[] bArr3) {
        if (bArr != null) {
            this.f51006a = a.p(bArr);
            this.f51007b = z10;
            if (bArr2 == null || bArr2.length == 0) {
                this.f51008c = null;
            } else {
                this.f51008c = a.p(bArr2);
            }
            if (bArr3 == null) {
                this.f51009d = new byte[0];
            } else {
                this.f51009d = a.p(bArr3);
            }
        } else {
            throw new IllegalArgumentException("IKM (input keying material) should not be null");
        }
    }

    public f1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this(bArr, false, bArr2, bArr3);
    }

    public static f1 a(byte[] bArr) {
        return new f1(bArr, false, (byte[]) null, (byte[]) null);
    }

    public static f1 f(byte[] bArr, byte[] bArr2) {
        return new f1(bArr, true, (byte[]) null, bArr2);
    }

    public byte[] b() {
        return a.p(this.f51006a);
    }

    public byte[] c() {
        return a.p(this.f51009d);
    }

    public byte[] d() {
        return a.p(this.f51008c);
    }

    public boolean e() {
        return this.f51007b;
    }
}
