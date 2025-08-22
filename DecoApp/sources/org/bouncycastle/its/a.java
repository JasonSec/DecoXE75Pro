package org.bouncycastle.its;

import java.io.IOException;
import java.io.OutputStream;
import oo.c;
import org.bouncycastle.oer.b;
import org.bouncycastle.oer.its.d1;
import org.bouncycastle.oer.its.e;
import org.bouncycastle.oer.its.n0;
import org.bouncycastle.util.g;

public class a implements g {

    /* renamed from: a  reason: collision with root package name */
    private final e f16359a;

    public a(e eVar) {
        this.f16359a = eVar;
    }

    public n0 a() {
        return this.f16359a.b().L();
    }

    public ITSPublicEncryptionKey b() {
        d1 j02 = this.f16359a.b().S().j0();
        if (j02 != null) {
            return new ITSPublicEncryptionKey(j02);
        }
        return null;
    }

    public ITSValidityPeriod c() {
        return new ITSValidityPeriod(this.f16359a.b().S().m0());
    }

    public boolean d(c cVar) throws Exception {
        org.bouncycastle.operator.g gVar = cVar.get(this.f16359a.b().Q().K());
        OutputStream outputStream = gVar.getOutputStream();
        outputStream.write(b.a(this.f16359a.b().S(), wo.a.L));
        outputStream.close();
        return gVar.verify(oo.a.b(this.f16359a.b().Q()));
    }

    public e e() {
        return this.f16359a;
    }

    public byte[] getEncoded() throws IOException {
        return b.a(this.f16359a.b(), wo.a.K);
    }
}
