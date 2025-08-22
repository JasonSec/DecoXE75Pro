package com.tplink.security.spake2p.cipher;

import java.math.BigInteger;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.m;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class c extends a {

    /* renamed from: d  reason: collision with root package name */
    private static final m f57467d = new a();

    /* renamed from: b  reason: collision with root package name */
    private final i f57468b;

    /* renamed from: c  reason: collision with root package name */
    private final i f57469c;

    class a extends m {
        a() {
        }

        /* access modifiers changed from: protected */
        public l a() {
            com.tplink.security.spake2p.cipher.ec.a aVar = new com.tplink.security.spake2p.cipher.ec.a();
            n nVar = new n((e) aVar, new BigInteger(1, h.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF")).toByteArray());
            b0.c(nVar.J());
            return new l(aVar, nVar, aVar.y(), aVar.r(), (byte[]) null);
        }
    }

    public c() {
        super("curve448");
        m mVar = f57467d;
        this.f57468b = mVar.b().K().k(h.b("b6221038a775ecd007a4e4dde39fd76ae91d3cf0cc92be8f0c2fa6d6b66f9a12942f5a92646109152292464f3e63d354701c7848d9fc3b8880"));
        this.f57469c = mVar.b().K().k(h.b("6034c65b66e4cd7a49b0edec3e3c9ccc4588afd8cf324e29f0a84a072531c4dbf97ff9af195ed714a689251f08f8e06e2d1f24a0ffc0146600"));
    }

    public l a() {
        return super.a() == null ? f57467d.b() : super.a();
    }

    public i b() {
        return this.f57468b;
    }

    public i c() {
        return this.f57469c;
    }
}
