package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.y;

public class o1 implements r0 {

    /* renamed from: a  reason: collision with root package name */
    private final y f22125a;

    /* renamed from: b  reason: collision with root package name */
    private final h f22126b;

    public o1(y yVar, h hVar) {
        this.f22125a = yVar;
        this.f22126b = hVar;
    }

    public Object a() {
        return this.f22126b;
    }

    public void b(OutputStream outputStream) throws IOException, CMSException {
        h hVar = this.f22126b;
        if (hVar instanceof f0) {
            Iterator<h> it2 = f0.a0(hVar).iterator();
            while (it2.hasNext()) {
                outputStream.write(it2.next().o().G(j.f96487a));
            }
            return;
        }
        byte[] G = hVar.o().G(j.f96487a);
        int i10 = 1;
        while ((G[i10] & 255) > Byte.MAX_VALUE) {
            i10++;
        }
        int i11 = i10 + 1;
        outputStream.write(G, i11, G.length - i11);
    }

    public y getContentType() {
        return this.f22125a;
    }
}
