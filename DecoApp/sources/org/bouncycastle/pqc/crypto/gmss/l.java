package org.bouncycastle.pqc.crypto.gmss;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.m;
import zo.g;

public class l implements g {

    /* renamed from: a  reason: collision with root package name */
    private final k f101407a;

    /* renamed from: b  reason: collision with root package name */
    private g f101408b;

    class a implements a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f101409a;

        a(m mVar) {
            this.f101409a = mVar;
        }

        public s get() {
            return (s) this.f101409a.copy();
        }
    }

    public l(s sVar) {
        if (sVar instanceof m) {
            this.f101407a = new k(new a(((m) sVar).copy()));
            return;
        }
        throw new IllegalArgumentException("digest must implement Memoable");
    }

    public void a(boolean z10, k kVar) {
        if (z10) {
            this.f101408b = kVar instanceof w1 ? (g) ((w1) kVar).a() : (g) kVar;
        }
        this.f101407a.a(z10, kVar);
    }

    public byte[] b(byte[] bArr) {
        if (this.f101408b != null) {
            byte[] b10 = this.f101407a.b(bArr);
            this.f101408b = this.f101408b.t();
            return b10;
        }
        throw new IllegalStateException("signing key no longer usable");
    }

    public c c() {
        g gVar = this.f101408b;
        this.f101408b = null;
        return gVar;
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        return this.f101407a.d(bArr, bArr2);
    }
}
