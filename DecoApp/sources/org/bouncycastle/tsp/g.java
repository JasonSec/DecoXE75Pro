package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.cmp.v;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.tsp.l;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z2;

public class g {

    /* renamed from: a  reason: collision with root package name */
    int f102334a;

    /* renamed from: b  reason: collision with root package name */
    i f102335b;

    /* renamed from: c  reason: collision with root package name */
    int f102336c;

    /* renamed from: d  reason: collision with root package name */
    private i f102337d;

    /* renamed from: e  reason: collision with root package name */
    private Set f102338e;

    /* renamed from: f  reason: collision with root package name */
    private Set f102339f;

    /* renamed from: g  reason: collision with root package name */
    private Set f102340g;

    class a extends u1 {
        a(int i10) {
            super(d.a0(i10), d.e0(i10));
        }
    }

    public g(i iVar, Set set) {
        this(iVar, set, (Set) null, (Set) null);
    }

    public g(i iVar, Set set, Set set2) {
        this(iVar, set, set2, (Set) null);
    }

    public g(i iVar, Set set, Set set2, Set set3) {
        this.f102337d = iVar;
        this.f102338e = b(set);
        this.f102339f = b(set2);
        this.f102340g = b(set3);
        this.f102335b = new i();
    }

    private void a(String str) {
        this.f102335b.a(new p2(str));
    }

    private Set b(Set set) {
        if (set == null) {
            return set;
        }
        HashSet hashSet = new HashSet(set.size());
        for (Object next : set) {
            if (next instanceof String) {
                hashSet.add(new y((String) next));
            } else {
                hashSet.add(next);
            }
        }
        return hashSet;
    }

    private b0 i() {
        i iVar = new i();
        iVar.a(new t((long) this.f102334a));
        if (this.f102335b.i() > 0) {
            iVar.a(v.J(new j2(this.f102335b)));
        }
        if (this.f102336c != 0) {
            iVar.a(new a(this.f102336c));
        }
        return b0.K(new j2(iVar));
    }

    private void j(int i10) {
        this.f102336c = i10 | this.f102336c;
    }

    public f c(d dVar, BigInteger bigInteger, Date date) throws TSPException {
        try {
            return f(dVar, bigInteger, date, "Operation Okay");
        } catch (Exception e10) {
            return h(e10);
        }
    }

    public f d(int i10, int i11, String str) throws TSPException {
        this.f102334a = i10;
        this.f102335b = new i();
        j(i11);
        if (str != null) {
            a(str);
        }
        try {
            return new f(new l(i(), (n) null));
        } catch (IOException unused) {
            throw new TSPException("created badly formatted response!");
        }
    }

    public f e(d dVar, BigInteger bigInteger, Date date) throws TSPException {
        return f(dVar, bigInteger, date, (String) null);
    }

    public f f(d dVar, BigInteger bigInteger, Date date, String str) throws TSPException {
        return g(dVar, bigInteger, date, str, (z) null);
    }

    public f g(d dVar, BigInteger bigInteger, Date date, String str, z zVar) throws TSPException {
        if (date != null) {
            dVar.q(this.f102338e, this.f102339f, this.f102340g);
            this.f102334a = 0;
            this.f102335b = new i();
            if (str != null) {
                a(str);
            }
            try {
                try {
                    return new f(new z2(new h[]{i().o(), this.f102337d.g(dVar, bigInteger, date, zVar).l().q().o()}));
                } catch (IOException unused) {
                    throw new TSPException("created badly formatted response!");
                }
            } catch (TSPException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new TSPException("Timestamp token received cannot be converted to ContentInfo", e11);
            }
        } else {
            throw new TSPValidationException("The time source is not available.", 512);
        }
    }

    public f h(Exception exc) throws TSPException {
        return d(2, exc instanceof TSPValidationException ? ((TSPValidationException) exc).getFailureCode() : 1073741824, exc.getMessage());
    }
}
