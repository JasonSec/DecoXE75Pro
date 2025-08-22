package org.bouncycastle.jcajce;

import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.jcajce.i;

public class k implements CertPathParameters {

    /* renamed from: m  reason: collision with root package name */
    public static final int f22307m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f22308n = 1;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final PKIXParameters f22309a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final i f22310b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Date f22311c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Date f22312d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List<h> f22313e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final Map<b0, h> f22314f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final List<d> f22315g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final Map<b0, d> f22316h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f22317i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final boolean f22318j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final int f22319k;

    /* renamed from: l  reason: collision with root package name */
    private final Set<TrustAnchor> f22320l;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final PKIXParameters f22321a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Date f22322b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final Date f22323c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public i f22324d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public List<h> f22325e = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public Map<b0, h> f22326f = new HashMap();
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public List<d> f22327g = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public Map<b0, d> f22328h = new HashMap();
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public boolean f22329i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public int f22330j = 0;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public boolean f22331k = false;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public Set<TrustAnchor> f22332l;

        public b(PKIXParameters pKIXParameters) {
            this.f22321a = (PKIXParameters) pKIXParameters.clone();
            CertSelector targetCertConstraints = pKIXParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
                this.f22324d = new i.b(targetCertConstraints).a();
            }
            Date date = pKIXParameters.getDate();
            this.f22322b = date;
            this.f22323c = date == null ? new Date() : date;
            this.f22329i = pKIXParameters.isRevocationEnabled();
            this.f22332l = pKIXParameters.getTrustAnchors();
        }

        public b(k kVar) {
            this.f22321a = kVar.f22309a;
            this.f22322b = kVar.f22311c;
            this.f22323c = kVar.f22312d;
            this.f22324d = kVar.f22310b;
            this.f22325e = new ArrayList(kVar.f22313e);
            this.f22326f = new HashMap(kVar.f22314f);
            this.f22327g = new ArrayList(kVar.f22315g);
            this.f22328h = new HashMap(kVar.f22316h);
            this.f22331k = kVar.f22318j;
            this.f22330j = kVar.f22319k;
            this.f22329i = kVar.D();
            this.f22332l = kVar.x();
        }

        public b m(d dVar) {
            this.f22327g.add(dVar);
            return this;
        }

        public b n(h hVar) {
            this.f22325e.add(hVar);
            return this;
        }

        public b o(b0 b0Var, d dVar) {
            this.f22328h.put(b0Var, dVar);
            return this;
        }

        public b p(b0 b0Var, h hVar) {
            this.f22326f.put(b0Var, hVar);
            return this;
        }

        public k q() {
            return new k(this);
        }

        public void r(boolean z10) {
            this.f22329i = z10;
        }

        public b s(i iVar) {
            this.f22324d = iVar;
            return this;
        }

        public b t(TrustAnchor trustAnchor) {
            this.f22332l = Collections.singleton(trustAnchor);
            return this;
        }

        public b u(Set<TrustAnchor> set) {
            this.f22332l = set;
            return this;
        }

        public b v(boolean z10) {
            this.f22331k = z10;
            return this;
        }

        public b w(int i10) {
            this.f22330j = i10;
            return this;
        }
    }

    private k(b bVar) {
        this.f22309a = bVar.f22321a;
        this.f22311c = bVar.f22322b;
        this.f22312d = bVar.f22323c;
        this.f22313e = Collections.unmodifiableList(bVar.f22325e);
        this.f22314f = Collections.unmodifiableMap(new HashMap(bVar.f22326f));
        this.f22315g = Collections.unmodifiableList(bVar.f22327g);
        this.f22316h = Collections.unmodifiableMap(new HashMap(bVar.f22328h));
        this.f22310b = bVar.f22324d;
        this.f22317i = bVar.f22329i;
        this.f22318j = bVar.f22331k;
        this.f22319k = bVar.f22330j;
        this.f22320l = Collections.unmodifiableSet(bVar.f22332l);
    }

    public boolean A() {
        return this.f22309a.isAnyPolicyInhibited();
    }

    public boolean B() {
        return this.f22309a.isExplicitPolicyRequired();
    }

    public boolean C() {
        return this.f22309a.isPolicyMappingInhibited();
    }

    public boolean D() {
        return this.f22317i;
    }

    public boolean E() {
        return this.f22318j;
    }

    public Object clone() {
        return this;
    }

    public List<d> l() {
        return this.f22315g;
    }

    public List n() {
        return this.f22309a.getCertPathCheckers();
    }

    public List<CertStore> o() {
        return this.f22309a.getCertStores();
    }

    public List<h> p() {
        return this.f22313e;
    }

    public Date q() {
        return new Date(this.f22312d.getTime());
    }

    public Set r() {
        return this.f22309a.getInitialPolicies();
    }

    public Map<b0, d> s() {
        return this.f22316h;
    }

    public Map<b0, h> t() {
        return this.f22314f;
    }

    public boolean u() {
        return this.f22309a.getPolicyQualifiersRejected();
    }

    public String v() {
        return this.f22309a.getSigProvider();
    }

    public i w() {
        return this.f22310b;
    }

    public Set x() {
        return this.f22320l;
    }

    public Date y() {
        if (this.f22311c == null) {
            return null;
        }
        return new Date(this.f22311c.getTime());
    }

    public int z() {
        return this.f22319k;
    }
}
