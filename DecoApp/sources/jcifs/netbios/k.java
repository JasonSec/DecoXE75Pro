package jcifs.netbios;

import java.io.IOException;
import java.io.InputStream;
import org.xbill.DNS.WKSRecord;

class k extends l {
    k() {
        this.f91702a = WKSRecord.Service.CISCO_SYS;
        this.f91703b = 6;
    }

    /* access modifiers changed from: package-private */
    public int f(InputStream inputStream, byte[] bArr, int i10) throws IOException {
        if (inputStream.read(bArr, i10, this.f91703b) == this.f91703b) {
            new g((b) null, l.c(bArr, i10), false, 0);
            l.b(bArr, i10 + 4);
            return this.f91703b;
        }
        throw new IOException("unexpected EOF reading netbios retarget session response");
    }

    /* access modifiers changed from: package-private */
    public int l(byte[] bArr, int i10) {
        return 0;
    }
}
