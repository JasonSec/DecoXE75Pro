package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f95736a;

    /* renamed from: b  reason: collision with root package name */
    private z f95737b;

    /* renamed from: c  reason: collision with root package name */
    private z f95738c;

    private k(f0 f0Var) {
        int i10 = 0;
        if (f0Var.size() == 3) {
            this.f95736a = b.K(f0Var.c0(0));
            i10 = 1;
        }
        this.f95737b = z.Z(f0Var.c0(i10));
        this.f95738c = z.Z(f0Var.c0(i10 + 1));
    }

    public k(b bVar, byte[] bArr, byte[] bArr2) {
        this.f95736a = bVar;
        this.f95737b = new f2(bArr);
        this.f95738c = new f2(bArr2);
    }

    public k(byte[] bArr, byte[] bArr2) {
        this((b) null, bArr, bArr2);
    }

    private void J(i iVar, h hVar) {
        if (hVar != null) {
            iVar.a(hVar);
        }
    }

    public static k L(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public byte[] K() {
        return this.f95738c.b0();
    }

    public b Q() {
        return this.f95736a;
    }

    public byte[] S() {
        return this.f95737b.b0();
    }

    public c0 o() {
        i iVar = new i(3);
        J(iVar, this.f95736a);
        iVar.a(this.f95737b);
        iVar.a(this.f95738c);
        return new j2(iVar);
    }
}
