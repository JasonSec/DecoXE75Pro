package org.bouncycastle.crypto.modes;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.params.x1;

public class m extends j0 {

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f50775f = {105, 0, c.f91093l1, 34, 100, -55, 4, 35, -115, HttpConstants.COLON, -37, -106, 70, -23, c.f91085d1, -60, BinaryMemcacheOpcodes.FLUSHQ, -2, -84, -108, 0, -19, 7, 18, -64, -122, -36, -62, -17, 76, -87, c.f91086e1};

    /* renamed from: b  reason: collision with root package name */
    private final e f50776b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f50777c;

    /* renamed from: d  reason: collision with root package name */
    private long f50778d = 0;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50779e;

    public m(f fVar) {
        super(fVar);
        this.f50776b = new e(fVar, fVar.getBlockSize() * 8);
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        this.f50778d = 0;
        this.f50776b.a(z10, kVar);
        this.f50779e = z10;
        if (kVar instanceof v1) {
            kVar = ((v1) kVar).b();
        }
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        if (kVar instanceof x1) {
            kVar = ((x1) kVar).a();
        }
        this.f50777c = (n1) kVar;
    }

    public String b() {
        String b10 = this.f50776b.b();
        return b10.substring(0, b10.indexOf(47)) + "/G" + b10.substring(b10.indexOf(47) + 1);
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50776b.getBlockSize(), bArr2, i11);
        return this.f50776b.getBlockSize();
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        long j10 = this.f50778d;
        if (j10 > 0 && j10 % 1024 == 0) {
            f g10 = this.f50776b.g();
            g10.a(false, this.f50777c);
            byte[] bArr = new byte[32];
            byte[] bArr2 = f50775f;
            g10.d(bArr2, 0, bArr, 0);
            g10.d(bArr2, 8, bArr, 8);
            g10.d(bArr2, 16, bArr, 16);
            g10.d(bArr2, 24, bArr, 24);
            n1 n1Var = new n1(bArr);
            this.f50777c = n1Var;
            g10.a(true, n1Var);
            byte[] l10 = this.f50776b.l();
            g10.d(l10, 0, l10, 0);
            this.f50776b.a(this.f50779e, new v1(this.f50777c, l10));
        }
        this.f50778d++;
        return this.f50776b.f(b10);
    }

    public int getBlockSize() {
        return this.f50776b.getBlockSize();
    }

    public void reset() {
        this.f50778d = 0;
        this.f50776b.reset();
    }
}
