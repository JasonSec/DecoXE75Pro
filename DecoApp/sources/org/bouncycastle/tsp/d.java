package org.bouncycastle.tsp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.tsp.k;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;

public class d {

    /* renamed from: c  reason: collision with root package name */
    private static Set f102306c = Collections.unmodifiableSet(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    private k f102307a;

    /* renamed from: b  reason: collision with root package name */
    private z f102308b;

    public d(InputStream inputStream) throws IOException {
        this(p(inputStream));
    }

    public d(k kVar) {
        this.f102307a = kVar;
        this.f102308b = kVar.L();
    }

    public d(byte[] bArr) throws IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    private Set a(Set set) {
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

    private static k p(InputStream inputStream) throws IOException {
        try {
            return k.Q(new s(inputStream).r());
        } catch (ClassCastException e10) {
            throw new IOException("malformed request: " + e10);
        } catch (IllegalArgumentException e11) {
            throw new IOException("malformed request: " + e11);
        }
    }

    public boolean b() {
        if (this.f102307a.K() != null) {
            return this.f102307a.K().d0();
        }
        return false;
    }

    public Set c() {
        return this.f102308b == null ? f102306c : Collections.unmodifiableSet(new HashSet(Arrays.asList(this.f102308b.K())));
    }

    public byte[] d() throws IOException {
        return this.f102307a.getEncoded();
    }

    public org.bouncycastle.asn1.x509.y e(y yVar) {
        z zVar = this.f102308b;
        if (zVar != null) {
            return zVar.L(yVar);
        }
        return null;
    }

    public List f() {
        return c.c(this.f102308b);
    }

    /* access modifiers changed from: package-private */
    public z g() {
        return this.f102308b;
    }

    public b h() {
        return this.f102307a.S().J();
    }

    public y i() {
        return this.f102307a.S().J().J();
    }

    public byte[] j() {
        return this.f102307a.S().K();
    }

    public Set k() {
        return this.f102308b == null ? f102306c : Collections.unmodifiableSet(new HashSet(Arrays.asList(this.f102308b.Z())));
    }

    public BigInteger l() {
        if (this.f102307a.T() != null) {
            return this.f102307a.T().c0();
        }
        return null;
    }

    public y m() {
        if (this.f102307a.V() != null) {
            return this.f102307a.V();
        }
        return null;
    }

    public int n() {
        return this.f102307a.W().i0();
    }

    public boolean o() {
        return this.f102308b != null;
    }

    public void q(Set set, Set set2, Set set3) throws TSPException {
        Set a10 = a(set);
        Set a11 = a(set2);
        Set a12 = a(set3);
        if (!a10.contains(i())) {
            throw new TSPValidationException("request contains unknown algorithm", 128);
        } else if (a11 == null || m() == null || a11.contains(m())) {
            if (!(g() == null || a12 == null)) {
                Enumeration a02 = g().a0();
                while (a02.hasMoreElements()) {
                    if (!a12.contains((y) a02.nextElement())) {
                        throw new TSPValidationException("request contains unknown extension", 8388608);
                    }
                }
            }
            if (c.b(i().d0()) != j().length) {
                throw new TSPValidationException("imprint digest the wrong length", 4);
            }
        } else {
            throw new TSPValidationException("request contains unknown policy", 256);
        }
    }
}
