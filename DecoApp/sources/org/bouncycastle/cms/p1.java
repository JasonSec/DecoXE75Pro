package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.n;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.y;

public class p1 extends s0 {

    /* renamed from: d  reason: collision with root package name */
    private final h f22160d;

    public p1(y yVar, h hVar) throws IOException {
        super(yVar);
        this.f22160d = hVar;
    }

    private InputStream e(h hVar) throws IOException {
        byte b10;
        byte[] G = hVar.o().G(j.f96487a);
        int i10 = 1;
        if ((G[0] & 31) == 31) {
            do {
                b10 = G[i10] & 128;
                i10++;
            } while (b10 != 0);
        }
        int i11 = i10 + 1;
        byte b11 = G[i10];
        if ((b11 & 128) != 0) {
            i11 += b11 & n.f92537c;
        }
        return new ByteArrayInputStream(G, i11, G.length - i11);
    }

    public void a() throws IOException {
        this.f22160d.o();
    }

    public InputStream b() {
        try {
            return e(this.f22160d);
        } catch (IOException e10) {
            throw new CMSRuntimeException("unable to convert content to stream: " + e10.getMessage(), e10);
        }
    }

    public h d() {
        return this.f22160d;
    }
}
