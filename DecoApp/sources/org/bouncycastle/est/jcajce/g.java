package org.bouncycastle.est.jcajce;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSession;
import org.bouncycastle.asn1.x500.a;
import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.h;

public class g implements i {

    /* renamed from: b  reason: collision with root package name */
    private static Logger f98152b = Logger.getLogger(g.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f98153a;

    public g(Set<String> set) {
        this.f98153a = set;
    }

    public static boolean b(String str, String str2, Set<String> set) throws IOException {
        if (!str2.contains("*")) {
            return str.equalsIgnoreCase(str2);
        }
        int indexOf = str2.indexOf(42);
        if (indexOf != str2.lastIndexOf("*") || str2.contains("..") || str2.charAt(str2.length() - 1) == '*') {
            return false;
        }
        int indexOf2 = str2.indexOf(46, indexOf);
        if (set == null || !set.contains(Strings.k(str2.substring(indexOf2)))) {
            String k10 = Strings.k(str2.substring(indexOf + 1));
            String k11 = Strings.k(str);
            if (k11.equals(k10) || k10.length() > k11.length()) {
                return false;
            }
            if (indexOf > 0) {
                return k11.startsWith(str2.substring(0, indexOf)) && k11.endsWith(k10) && k11.substring(indexOf, k11.length() - k10.length()).indexOf(46) < 0;
            }
            if (k11.substring(0, k11.length() - k10.length()).indexOf(46) > 0) {
                return false;
            }
            return k11.endsWith(k10);
        }
        throw new IOException("Wildcard `" + str2 + "` matches known public suffix.");
    }

    public boolean a(String str, SSLSession sSLSession) throws IOException {
        try {
            return c(str, (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(sSLSession.getPeerCertificates()[0].getEncoded())));
        } catch (Exception e10) {
            if (e10 instanceof ESTException) {
                throw ((ESTException) e10);
            }
            throw new ESTException(e10.getMessage(), e10);
        }
    }

    public boolean c(String str, X509Certificate x509Certificate) throws IOException {
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                for (List next : subjectAlternativeNames) {
                    int intValue = ((Number) next.get(0)).intValue();
                    if (intValue != 2) {
                        if (intValue != 7) {
                            if (f98152b.isLoggable(Level.INFO)) {
                                String j10 = next.get(1) instanceof byte[] ? h.j((byte[]) next.get(1)) : next.get(1).toString();
                                f98152b.log(Level.INFO, "ignoring type " + intValue + " value = " + j10);
                            }
                        } else if (InetAddress.getByName(str).equals(InetAddress.getByName(next.get(1).toString()))) {
                            return true;
                        }
                    } else if (b(str, next.get(1).toString(), this.f98153a)) {
                        return true;
                    }
                }
                return false;
            } else if (x509Certificate.getSubjectX500Principal() == null) {
                return false;
            } else {
                c[] T = d.L(x509Certificate.getSubjectX500Principal().getEncoded()).T();
                for (int length = T.length - 1; length >= 0; length--) {
                    a[] S = T[length].S();
                    for (int i10 = 0; i10 != S.length; i10++) {
                        a aVar = S[i10];
                        if (aVar.K().T(org.bouncycastle.asn1.x500.style.c.f97156g)) {
                            return b(str, aVar.L().toString(), this.f98153a);
                        }
                    }
                }
                return false;
            }
        } catch (Exception e10) {
            throw new ESTException(e10.getMessage(), e10);
        }
    }
}
