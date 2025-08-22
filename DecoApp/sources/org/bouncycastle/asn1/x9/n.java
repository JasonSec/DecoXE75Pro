package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.a;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z f97761a;

    /* renamed from: b  reason: collision with root package name */
    private e f97762b;

    /* renamed from: c  reason: collision with root package name */
    private i f97763c;

    public n(e eVar, z zVar) {
        this(eVar, zVar.b0());
    }

    public n(e eVar, byte[] bArr) {
        this.f97762b = eVar;
        this.f97761a = new f2(a.p(bArr));
    }

    public n(i iVar, boolean z10) {
        this.f97763c = iVar.B();
        this.f97761a = new f2(iVar.l(z10));
    }

    public synchronized i J() {
        if (this.f97763c == null) {
            this.f97763c = this.f97762b.k(this.f97761a.b0()).B();
        }
        return this.f97763c;
    }

    public byte[] K() {
        return a.p(this.f97761a.b0());
    }

    public boolean L() {
        byte[] b02 = this.f97761a.b0();
        if (b02 == null || b02.length <= 0) {
            return false;
        }
        byte b10 = b02[0];
        return b10 == 2 || b10 == 3;
    }

    public c0 o() {
        return this.f97761a;
    }
}
