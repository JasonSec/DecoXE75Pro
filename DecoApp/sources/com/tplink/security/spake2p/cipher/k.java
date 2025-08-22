package com.tplink.security.spake2p.cipher;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.params.f1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.s;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final a f57507a;

    /* renamed from: b  reason: collision with root package name */
    private final s f57508b;

    /* renamed from: c  reason: collision with root package name */
    private final q f57509c;

    /* renamed from: d  reason: collision with root package name */
    private final a0 f57510d;

    public k(a aVar, m mVar, n nVar, o oVar) {
        this.f57507a = aVar;
        this.f57508b = mVar.a();
        this.f57509c = nVar.a();
        this.f57510d = oVar.a();
    }

    public k(l lVar) {
        this(lVar.c(), lVar.a(), lVar.d(), lVar.b());
    }

    public a a() {
        return this.f57507a;
    }

    public byte[] b(byte[] bArr) {
        this.f57508b.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[this.f57508b.e()];
        this.f57508b.doFinal(bArr2, 0);
        return bArr2;
    }

    public byte[] c(byte[] bArr, String str, boolean z10) {
        this.f57509c.a(new f1(bArr, (byte[]) null, str.getBytes()));
        int c10 = z10 ? this.f57510d.c() * 2 : this.f57508b.e();
        byte[] bArr2 = new byte[c10];
        this.f57509c.b(bArr2, 0, c10);
        return bArr2;
    }

    public byte[] d(byte[] bArr, byte[] bArr2) {
        this.f57510d.a(new n1(bArr));
        this.f57510d.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.f57510d.c()];
        this.f57510d.doFinal(bArr3, 0);
        return bArr3;
    }
}
