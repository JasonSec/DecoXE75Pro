package org.bouncycastle.asn1.cmc;

import gn.e;
import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class j0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f95594c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95595d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95596e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f95597a = 1;

    /* renamed from: b  reason: collision with root package name */
    private final h f95598b;

    public j0(e eVar) {
        this.f95598b = eVar;
    }

    public j0(h0 h0Var) {
        this.f95598b = h0Var;
    }

    private j0(f0 f0Var) {
        this.f95598b = f0Var;
    }

    public static j0 J(Object obj) {
        if (obj instanceof j0) {
            return (j0) obj;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof h) {
            n0 k02 = n0.k0(((h) obj).o());
            int n10 = k02.n();
            if (n10 == 0) {
                return new j0(h0.K(k02, false));
            }
            if (n10 == 1) {
                return new j0(e.Q(k02, false));
            }
            if (n10 == 2) {
                return new j0(f0.b0(k02, false));
            }
            throw new IllegalArgumentException("unknown tag in getInstance(): " + k02.n());
        } else if (obj instanceof byte[]) {
            try {
                return J(c0.V((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unknown encoding in getInstance()");
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
        }
    }

    public h K() {
        return this.f95598b;
    }

    public int n() {
        return this.f95597a;
    }

    public c0 o() {
        return new n2(false, this.f95597a, this.f95598b);
    }
}
