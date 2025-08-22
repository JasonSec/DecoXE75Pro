package org.bouncycastle.cms;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.b0;

public abstract class x1 {

    /* renamed from: a  reason: collision with root package name */
    protected v1 f22215a;

    /* renamed from: b  reason: collision with root package name */
    protected b f22216b;

    /* renamed from: c  reason: collision with root package name */
    protected b f22217c;

    /* renamed from: d  reason: collision with root package name */
    protected i0 f22218d;

    /* renamed from: e  reason: collision with root package name */
    private a f22219e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f22220f;

    /* renamed from: g  reason: collision with root package name */
    private z1 f22221g;

    x1(b bVar, b bVar2, i0 i0Var, a aVar) {
        this.f22216b = bVar;
        this.f22217c = bVar2;
        this.f22218d = i0Var;
        this.f22219e = aVar;
    }

    private byte[] a(h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    public byte[] b(u1 u1Var) throws CMSException {
        try {
            return t0.w(d(u1Var).b());
        } catch (IOException e10) {
            throw new CMSException("unable to parse internal stream: " + e10.getMessage(), e10);
        }
    }

    public byte[] c() {
        i0 i0Var = this.f22218d;
        if (i0Var instanceof b0.b) {
            return ((b0.b) i0Var).b();
        }
        return null;
    }

    public s0 d(u1 u1Var) throws CMSException, IOException {
        this.f22221g = k(u1Var);
        a aVar = this.f22219e;
        if (aVar == null) {
            return new s0(this.f22218d.getContentType(), this.f22221g.b(this.f22218d.getInputStream()));
        }
        if (!aVar.b()) {
            return new s0(this.f22218d.getContentType(), this.f22218d.getInputStream());
        }
        this.f22221g.a().write(this.f22219e.a().G(j.f96487a));
        return new s0(this.f22218d.getContentType(), this.f22221g.b(this.f22218d.getInputStream()));
    }

    public y e() {
        return this.f22218d.getContentType();
    }

    public String f() {
        return this.f22216b.J().d0();
    }

    public byte[] g() {
        try {
            return a(this.f22216b.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public b h() {
        return this.f22216b;
    }

    public byte[] i() {
        if (this.f22220f == null && this.f22221g.e()) {
            if (this.f22219e != null) {
                try {
                    c.a(this.f22221g.b(new ByteArrayInputStream(this.f22219e.a().G(j.f96487a))));
                } catch (IOException e10) {
                    throw new IllegalStateException("unable to drain input: " + e10.getMessage());
                }
            }
            this.f22220f = this.f22221g.c();
        }
        return this.f22220f;
    }

    public v1 j() {
        return this.f22215a;
    }

    /* access modifiers changed from: protected */
    public abstract z1 k(u1 u1Var) throws CMSException, IOException;
}
