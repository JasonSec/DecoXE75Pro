package org.bouncycastle.x509;

import com.alibaba.android.arouter.utils.b;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public class f extends PKIXParameters {

    /* renamed from: k  reason: collision with root package name */
    public static final int f102491k = 0;

    /* renamed from: l  reason: collision with root package name */
    public static final int f102492l = 1;

    /* renamed from: a  reason: collision with root package name */
    private List f102493a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private q f102494b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f102495c;

    /* renamed from: d  reason: collision with root package name */
    private List f102496d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private Set f102497e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private Set f102498f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private Set f102499g = new HashSet();

    /* renamed from: h  reason: collision with root package name */
    private Set f102500h = new HashSet();

    /* renamed from: i  reason: collision with root package name */
    private int f102501i = 0;

    /* renamed from: j  reason: collision with root package name */
    private boolean f102502j = false;

    public f(Set set) throws InvalidAlgorithmParameterException {
        super(set);
    }

    public static f g(PKIXParameters pKIXParameters) {
        try {
            f fVar = new f(pKIXParameters.getTrustAnchors());
            fVar.t(pKIXParameters);
            return fVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void a(s sVar) {
        b(sVar);
    }

    public void b(s sVar) {
        if (sVar != null) {
            this.f102496d.add(sVar);
        }
    }

    public Object clone() {
        try {
            f fVar = new f(getTrustAnchors());
            fVar.t(this);
            return fVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void d(s sVar) {
        if (sVar != null) {
            this.f102493a.add(sVar);
        }
    }

    public List e() {
        return Collections.unmodifiableList(this.f102496d);
    }

    public Set f() {
        return Collections.unmodifiableSet(this.f102500h);
    }

    public Set h() {
        return Collections.unmodifiableSet(this.f102498f);
    }

    public Set i() {
        return Collections.unmodifiableSet(this.f102499g);
    }

    public List j() {
        return Collections.unmodifiableList(new ArrayList(this.f102493a));
    }

    public q k() {
        q qVar = this.f102494b;
        if (qVar != null) {
            return (q) qVar.clone();
        }
        return null;
    }

    public Set l() {
        return Collections.unmodifiableSet(this.f102497e);
    }

    public int n() {
        return this.f102501i;
    }

    public boolean o() {
        return this.f102495c;
    }

    public boolean p() {
        return this.f102502j;
    }

    public void q(boolean z10) {
        this.f102495c = z10;
    }

    public void r(Set set) {
        if (set == null) {
            this.f102500h.clear();
            return;
        }
        for (Object obj : set) {
            if (!(obj instanceof g)) {
                throw new ClassCastException("All elements of set must be of type " + g.class.getName() + b.f17338h);
            }
        }
        this.f102500h.clear();
        this.f102500h.addAll(set);
    }

    public void s(Set set) {
        if (set == null) {
            this.f102498f.clear();
            return;
        }
        for (Object obj : set) {
            if (!(obj instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f102498f.clear();
        this.f102498f.addAll(set);
    }

    public void setCertStores(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                addCertStore((CertStore) it2.next());
            }
        }
    }

    public void setTargetCertConstraints(CertSelector certSelector) {
        super.setTargetCertConstraints(certSelector);
        this.f102494b = certSelector != null ? o.a((X509CertSelector) certSelector) : null;
    }

    /* access modifiers changed from: protected */
    public void t(PKIXParameters pKIXParameters) {
        setDate(pKIXParameters.getDate());
        setCertPathCheckers(pKIXParameters.getCertPathCheckers());
        setCertStores(pKIXParameters.getCertStores());
        setAnyPolicyInhibited(pKIXParameters.isAnyPolicyInhibited());
        setExplicitPolicyRequired(pKIXParameters.isExplicitPolicyRequired());
        setPolicyMappingInhibited(pKIXParameters.isPolicyMappingInhibited());
        setRevocationEnabled(pKIXParameters.isRevocationEnabled());
        setInitialPolicies(pKIXParameters.getInitialPolicies());
        setPolicyQualifiersRejected(pKIXParameters.getPolicyQualifiersRejected());
        setSigProvider(pKIXParameters.getSigProvider());
        setTargetCertConstraints(pKIXParameters.getTargetCertConstraints());
        try {
            setTrustAnchors(pKIXParameters.getTrustAnchors());
            if (pKIXParameters instanceof f) {
                f fVar = (f) pKIXParameters;
                this.f102501i = fVar.f102501i;
                this.f102502j = fVar.f102502j;
                this.f102495c = fVar.f102495c;
                q qVar = fVar.f102494b;
                this.f102494b = qVar == null ? null : (q) qVar.clone();
                this.f102493a = new ArrayList(fVar.f102493a);
                this.f102496d = new ArrayList(fVar.f102496d);
                this.f102497e = new HashSet(fVar.f102497e);
                this.f102499g = new HashSet(fVar.f102499g);
                this.f102498f = new HashSet(fVar.f102498f);
                this.f102500h = new HashSet(fVar.f102500h);
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void u(Set set) {
        if (set == null) {
            this.f102499g.clear();
            return;
        }
        for (Object obj : set) {
            if (!(obj instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f102499g.clear();
        this.f102499g.addAll(set);
    }

    public void v(List list) {
        if (list == null) {
            this.f102493a = new ArrayList();
            return;
        }
        for (Object obj : list) {
            if (!(obj instanceof s)) {
                throw new ClassCastException("All elements of list must be of type org.bouncycastle.util.Store.");
            }
        }
        this.f102493a = new ArrayList(list);
    }

    public void w(q qVar) {
        this.f102494b = qVar != null ? (q) qVar.clone() : null;
    }

    public void x(Set set) {
        if (set == null) {
            this.f102497e.clear();
            return;
        }
        for (Object obj : set) {
            if (!(obj instanceof TrustAnchor)) {
                throw new ClassCastException("All elements of set must be of type " + TrustAnchor.class.getName() + b.f17338h);
            }
        }
        this.f102497e.clear();
        this.f102497e.addAll(set);
    }

    public void y(boolean z10) {
        this.f102502j = z10;
    }

    public void z(int i10) {
        this.f102501i = i10;
    }
}
