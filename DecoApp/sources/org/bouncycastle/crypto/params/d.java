package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;
import org.bouncycastle.util.a;

public class d implements k {

    /* renamed from: c  reason: collision with root package name */
    private static final int f50985c = 32;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50986a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50987b;

    public static d b(byte[] bArr) {
        if (bArr != null) {
            d dVar = new d();
            dVar.f50987b = a.p(bArr);
            return dVar;
        }
        throw new IllegalArgumentException("Invalid context");
    }

    public static d e(byte[] bArr) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Invalid keyLength");
        }
        d dVar = new d();
        dVar.f50986a = a.p(bArr);
        return dVar;
    }

    public void a() {
        a.d0(this.f50986a, (byte) 0);
    }

    public byte[] c() {
        return a.p(this.f50987b);
    }

    public byte[] d() {
        return a.p(this.f50986a);
    }
}
