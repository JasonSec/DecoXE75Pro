package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.g1;
import org.bouncycastle.asn1.x509.h1;
import org.bouncycastle.asn1.x509.i1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.util.q;

public class k implements q {

    /* renamed from: a  reason: collision with root package name */
    private a f102515a;

    /* renamed from: b  reason: collision with root package name */
    private b f102516b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f102517c;

    /* renamed from: d  reason: collision with root package name */
    private Date f102518d;

    /* renamed from: e  reason: collision with root package name */
    private l f102519e;

    /* renamed from: f  reason: collision with root package name */
    private Collection f102520f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private Collection f102521g = new HashSet();

    private Set f(Collection collection) throws IOException {
        if (collection == null || collection.isEmpty()) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (Object next : collection) {
            if (!(next instanceof b0)) {
                next = b0.K(c0.V((byte[]) next));
            }
            hashSet.add(next);
        }
        return hashSet;
    }

    public void a(b0 b0Var) {
        this.f102521g.add(b0Var);
    }

    public void b(byte[] bArr) throws IOException {
        a(b0.K(c0.V(bArr)));
    }

    public Object clone() {
        k kVar = new k();
        kVar.f102519e = this.f102519e;
        kVar.f102518d = h();
        kVar.f102515a = this.f102515a;
        kVar.f102516b = this.f102516b;
        kVar.f102517c = this.f102517c;
        kVar.f102521g = l();
        kVar.f102520f = n();
        return kVar;
    }

    public void d(b0 b0Var) {
        this.f102520f.add(b0Var);
    }

    public void e(byte[] bArr) throws IOException {
        d(b0.K(c0.V(bArr)));
    }

    public l g() {
        return this.f102519e;
    }

    public Date h() {
        if (this.f102518d != null) {
            return new Date(this.f102518d.getTime());
        }
        return null;
    }

    public boolean h8(Object obj) {
        byte[] extensionValue;
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        l lVar2 = this.f102519e;
        if (lVar2 != null && !lVar2.equals(lVar)) {
            return false;
        }
        if (this.f102517c != null && !lVar.getSerialNumber().equals(this.f102517c)) {
            return false;
        }
        if (this.f102515a != null && !lVar.a().equals(this.f102515a)) {
            return false;
        }
        if (this.f102516b != null && !lVar.g().equals(this.f102516b)) {
            return false;
        }
        Date date = this.f102518d;
        if (date != null) {
            try {
                lVar.checkValidity(date);
            } catch (CertificateExpiredException | CertificateNotYetValidException unused) {
                return false;
            }
        }
        if ((!this.f102520f.isEmpty() || !this.f102521g.isEmpty()) && (extensionValue = lVar.getExtensionValue(y.H.d0())) != null) {
            try {
                i1[] K = h1.J(new s(((f2) c0.V(extensionValue)).b0()).r()).K();
                if (!this.f102520f.isEmpty()) {
                    boolean z10 = false;
                    for (i1 K2 : K) {
                        g1[] K3 = K2.K();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= K3.length) {
                                break;
                            } else if (this.f102520f.contains(b0.K(K3[i10].L()))) {
                                z10 = true;
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                    if (!z10) {
                        return false;
                    }
                }
                if (!this.f102521g.isEmpty()) {
                    boolean z11 = false;
                    for (i1 K4 : K) {
                        g1[] K5 = K4.K();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= K5.length) {
                                break;
                            } else if (this.f102521g.contains(b0.K(K5[i11].K()))) {
                                z11 = true;
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                    if (!z11) {
                        return false;
                    }
                }
            } catch (IOException | IllegalArgumentException unused2) {
            }
        }
        return true;
    }

    public a i() {
        return this.f102515a;
    }

    public b j() {
        return this.f102516b;
    }

    public BigInteger k() {
        return this.f102517c;
    }

    public Collection l() {
        return Collections.unmodifiableCollection(this.f102521g);
    }

    public Collection n() {
        return Collections.unmodifiableCollection(this.f102520f);
    }

    public void o(l lVar) {
        this.f102519e = lVar;
    }

    public void p(Date date) {
        if (date != null) {
            this.f102518d = new Date(date.getTime());
        } else {
            this.f102518d = null;
        }
    }

    public void q(a aVar) {
        this.f102515a = aVar;
    }

    public void r(b bVar) {
        this.f102516b = bVar;
    }

    public void s(BigInteger bigInteger) {
        this.f102517c = bigInteger;
    }

    public void t(Collection collection) throws IOException {
        this.f102521g = f(collection);
    }

    public void u(Collection collection) throws IOException {
        this.f102520f = f(collection);
    }
}
