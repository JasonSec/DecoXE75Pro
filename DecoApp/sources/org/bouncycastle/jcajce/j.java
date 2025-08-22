package org.bouncycastle.jcajce;

import java.security.InvalidParameterException;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.jcajce.k;

public class j implements CertPathParameters {

    /* renamed from: a  reason: collision with root package name */
    private final k f22301a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<X509Certificate> f22302b;

    /* renamed from: c  reason: collision with root package name */
    private final int f22303c;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final k f22304a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f22305b = 5;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public Set<X509Certificate> f22306c = new HashSet();

        public b(PKIXBuilderParameters pKIXBuilderParameters) {
            this.f22304a = new k.b((PKIXParameters) pKIXBuilderParameters).q();
            this.f22305b = pKIXBuilderParameters.getMaxPathLength();
        }

        public b(k kVar) {
            this.f22304a = kVar;
        }

        public b d(Set<X509Certificate> set) {
            this.f22306c.addAll(set);
            return this;
        }

        public j e() {
            return new j(this);
        }

        public b f(int i10) {
            if (i10 >= -1) {
                this.f22305b = i10;
                return this;
            }
            throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
        }
    }

    private j(b bVar) {
        this.f22301a = bVar.f22304a;
        this.f22302b = Collections.unmodifiableSet(bVar.f22306c);
        this.f22303c = bVar.f22305b;
    }

    public k a() {
        return this.f22301a;
    }

    public Set b() {
        return this.f22302b;
    }

    public Object clone() {
        return this;
    }

    public int d() {
        return this.f22303c;
    }
}
