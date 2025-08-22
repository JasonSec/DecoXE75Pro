package zo;

import org.bouncycastle.util.a;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.crypto.params.c f104588a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f104589b;

    public c(org.bouncycastle.crypto.params.c cVar, byte[] bArr) {
        this.f104588a = cVar;
        this.f104589b = a.p(bArr);
    }

    public org.bouncycastle.crypto.params.c a() {
        return this.f104588a;
    }

    public byte[] b() {
        return a.p(this.f104589b);
    }
}
