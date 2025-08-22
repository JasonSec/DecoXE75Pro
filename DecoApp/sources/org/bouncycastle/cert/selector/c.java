package org.bouncycastle.cert.selector;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.a;
import org.bouncycastle.cert.b;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private a f98070a;

    /* renamed from: b  reason: collision with root package name */
    private b f98071b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f98072c;

    /* renamed from: d  reason: collision with root package name */
    private Date f98073d;

    /* renamed from: e  reason: collision with root package name */
    private X509AttributeCertificateHolder f98074e;

    /* renamed from: f  reason: collision with root package name */
    private Collection f98075f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private Collection f98076g = new HashSet();

    private Set d(Collection collection) throws IOException {
        if (collection == null || collection.isEmpty()) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (Object K : collection) {
            hashSet.add(b0.K(K));
        }
        return hashSet;
    }

    public void a(b0 b0Var) {
        this.f98076g.add(b0Var);
    }

    public void b(b0 b0Var) {
        this.f98075f.add(b0Var);
    }

    public b c() {
        return new b(this.f98070a, this.f98071b, this.f98072c, this.f98073d, this.f98074e, Collections.unmodifiableCollection(new HashSet(this.f98075f)), Collections.unmodifiableCollection(new HashSet(this.f98076g)));
    }

    public void e(X509AttributeCertificateHolder x509AttributeCertificateHolder) {
        this.f98074e = x509AttributeCertificateHolder;
    }

    public void f(Date date) {
        if (date != null) {
            this.f98073d = new Date(date.getTime());
        } else {
            this.f98073d = null;
        }
    }

    public void g(a aVar) {
        this.f98070a = aVar;
    }

    public void h(b bVar) {
        this.f98071b = bVar;
    }

    public void i(BigInteger bigInteger) {
        this.f98072c = bigInteger;
    }

    public void j(Collection collection) throws IOException {
        this.f98076g = d(collection);
    }

    public void k(Collection collection) throws IOException {
        this.f98075f = d(collection);
    }
}
