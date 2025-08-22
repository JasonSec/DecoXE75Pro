package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.cms.r;
import org.bouncycastle.asn1.cms.u;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.b0;

public class y extends r {

    /* renamed from: c  reason: collision with root package name */
    y1 f22222c;

    /* renamed from: d  reason: collision with root package name */
    u f22223d;

    /* renamed from: e  reason: collision with root package name */
    private b f22224e;

    /* renamed from: f  reason: collision with root package name */
    private org.bouncycastle.asn1.cms.b f22225f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f22226g;

    /* renamed from: h  reason: collision with root package name */
    private n1 f22227h;

    public y(InputStream inputStream) throws CMSException, IOException {
        super(inputStream);
        this.f22226g = true;
        u uVar = new u((g0) this.f22172a.a(16));
        this.f22223d = uVar;
        org.bouncycastle.asn1.cms.g0 b10 = uVar.b();
        if (b10 != null) {
            this.f22227h = new n1(b10);
        }
        h0 Z = h0.Z(this.f22223d.c().o());
        r a10 = this.f22223d.a();
        this.f22224e = a10.a();
        this.f22222c = b0.a(Z, this.f22224e, new b0.c(this.f22224e, a10.b(), new g0(((a0) a10.c(4)).b())));
    }

    public y(byte[] bArr) throws CMSException, IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private byte[] b(h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    public b c() {
        return this.f22224e;
    }

    public String d() {
        return this.f22224e.J().toString();
    }

    public byte[] e() {
        try {
            return b(this.f22224e.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public n1 f() {
        return this.f22227h;
    }

    public y1 g() {
        return this.f22222c;
    }

    public org.bouncycastle.asn1.cms.b h() throws IOException {
        if (this.f22225f == null && this.f22226g) {
            i0 d10 = this.f22223d.d();
            this.f22226g = false;
            if (d10 != null) {
                i iVar = new i();
                while (true) {
                    h readObject = d10.readObject();
                    if (readObject == null) {
                        break;
                    }
                    iVar.a(((g0) readObject).o());
                }
                this.f22225f = new org.bouncycastle.asn1.cms.b((h0) new l2(iVar));
            }
        }
        return this.f22225f;
    }
}
