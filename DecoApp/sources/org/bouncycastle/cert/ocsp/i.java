package org.bouncycastle.cert.ocsp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.cert.X509CertificateHolder;

class i {

    /* renamed from: a  reason: collision with root package name */
    static final X509CertificateHolder[] f98003a = new X509CertificateHolder[0];

    /* renamed from: b  reason: collision with root package name */
    static Set f98004b = Collections.unmodifiableSet(new HashSet());

    /* renamed from: c  reason: collision with root package name */
    static List f98005c = Collections.unmodifiableList(new ArrayList());

    i() {
    }

    static Date a(o oVar) {
        try {
            return oVar.c0();
        } catch (Exception e10) {
            throw new IllegalStateException("exception processing GeneralizedTime: " + e10.getMessage());
        }
    }

    static Set b(z zVar) {
        return zVar == null ? f98004b : Collections.unmodifiableSet(new HashSet(Arrays.asList(zVar.K())));
    }

    static List c(z zVar) {
        return zVar == null ? f98005c : Collections.unmodifiableList(Arrays.asList(zVar.S()));
    }

    static Set d(z zVar) {
        return zVar == null ? f98004b : Collections.unmodifiableSet(new HashSet(Arrays.asList(zVar.Z())));
    }
}
