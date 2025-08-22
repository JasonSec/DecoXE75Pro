package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class i extends w {

    /* renamed from: d  reason: collision with root package name */
    public static final int f95905d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95906e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final b f95907a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95908b;

    /* renamed from: c  reason: collision with root package name */
    private final b f95909c;

    private i(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95907a = b.K(f0Var.c0(0));
            n0 k02 = n0.k0(f0Var.c0(1));
            if (k02.n() == 1) {
                this.f95908b = b.L(k02, false);
                this.f95909c = null;
            } else if (k02.n() == 2) {
                this.f95908b = null;
                this.f95909c = b.L(k02, false);
            } else {
                throw new IllegalArgumentException("Unknown tag found: " + k02.n());
            }
        } else {
            throw new IllegalArgumentException("Sequence wrong size: One of signatureAlgorithm or macAlgorithm must be present");
        }
    }

    public i(b bVar, int i10, b bVar2) {
        if (bVar == null || bVar2 == null) {
            throw new NullPointerException("AlgorithmIdentifiers cannot be null");
        }
        this.f95907a = bVar;
        if (i10 == 1) {
            this.f95908b = bVar2;
            this.f95909c = null;
        } else if (i10 == 2) {
            this.f95908b = null;
            this.f95909c = bVar2;
        } else {
            throw new IllegalArgumentException("Unknown type: " + i10);
        }
    }

    public static i K(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f95907a;
    }

    public b L() {
        return this.f95909c;
    }

    public b Q() {
        return this.f95908b;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(3);
        iVar.a(this.f95907a);
        b bVar = this.f95908b;
        if (bVar != null) {
            iVar.a(new n2(false, 1, (h) bVar));
        }
        b bVar2 = this.f95909c;
        if (bVar2 != null) {
            iVar.a(new n2(false, 2, (h) bVar2));
        }
        return new j2(iVar);
    }
}
