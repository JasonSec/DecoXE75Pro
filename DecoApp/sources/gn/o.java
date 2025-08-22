package gn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class o extends w implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final int f87726b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f87727c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f87728d = 2;

    /* renamed from: a  reason: collision with root package name */
    private h f87729a;

    public o(l lVar) {
        this.f87729a = lVar;
    }

    private o(n0 n0Var) {
        h hVar;
        int n10 = n0Var.n();
        if (n10 == 0) {
            hVar = l.J(n0Var.m0());
        } else if (n10 == 1) {
            hVar = z.a0(n0Var, false);
        } else if (n10 == 2) {
            hVar = f.b0(n0Var, false);
        } else {
            throw new IllegalArgumentException("unknown tag number: " + n0Var.n());
        }
        this.f87729a = hVar;
    }

    public o(z zVar) {
        this.f87729a = zVar;
    }

    public o(boolean z10) {
        this.f87729a = f.c0(z10);
    }

    public static o J(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (obj instanceof n0) {
            return new o((n0) obj);
        }
        throw new IllegalArgumentException("unknown object: " + obj);
    }

    public int K() {
        h hVar = this.f87729a;
        if (hVar instanceof l) {
            return 0;
        }
        return hVar instanceof z ? 1 : 2;
    }

    public h L() {
        return this.f87729a;
    }

    public c0 o() {
        h hVar = this.f87729a;
        return hVar instanceof l ? new n2(true, 0, hVar) : hVar instanceof z ? new n2(false, 1, hVar) : new n2(false, 2, hVar);
    }
}
