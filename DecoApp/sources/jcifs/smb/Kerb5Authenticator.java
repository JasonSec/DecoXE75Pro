package jcifs.smb;

import java.io.IOException;
import java.security.Principal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import javax.security.auth.Subject;
import jcifs.CIFSException;
import jcifs.spnego.a;
import jcifs.spnego.c;
import org.bouncycastle.asn1.y;
import org.ietf.jgss.GSSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

public class Kerb5Authenticator extends NtlmPasswordAuthenticator {
    private static final String DEFAULT_SERVICE = "cifs";
    private static final Set<y> PREFERRED_MECHS;
    private static final Logger log = LoggerFactory.getLogger((Class<?>) Kerb5Authenticator.class);
    private static final long serialVersionUID = 1999400043787454432L;
    private boolean canFallback = false;
    private int contextLifetime = 0;
    private boolean forceFallback;
    private String realm = null;
    private String service = DEFAULT_SERVICE;
    private Subject subject;
    private String user = null;
    private int userLifetime = 0;

    static {
        HashSet hashSet = new HashSet();
        PREFERRED_MECHS = hashSet;
        hashSet.add(new y("1.2.840.113554.1.2.2"));
        hashSet.add(new y(c.f92122c));
    }

    public Kerb5Authenticator(Subject subject2) {
        this.subject = subject2;
    }

    public Kerb5Authenticator(Subject subject2, String str, String str2, String str3) {
        super(str, str2, str3);
        this.subject = subject2;
    }

    public static void cloneInternal(Kerb5Authenticator kerb5Authenticator, Kerb5Authenticator kerb5Authenticator2) {
        NtlmPasswordAuthenticator.cloneInternal(kerb5Authenticator, kerb5Authenticator2);
        kerb5Authenticator.setUser(kerb5Authenticator2.getUser());
        kerb5Authenticator.setRealm(kerb5Authenticator2.getRealm());
        kerb5Authenticator.setService(kerb5Authenticator2.getService());
        kerb5Authenticator.setLifeTime(kerb5Authenticator2.getLifeTime());
        kerb5Authenticator.setUserLifeTime(kerb5Authenticator2.getUserLifeTime());
        kerb5Authenticator.canFallback = kerb5Authenticator2.canFallback;
        kerb5Authenticator.forceFallback = kerb5Authenticator2.forceFallback;
    }

    private d1 createContext(d dVar, String str, String str2) throws GSSException {
        return new d1(dVar.b(), new m(str2, this.service, this.user, this.userLifetime, this.contextLifetime, str != null ? str.toUpperCase(Locale.ROOT) : null));
    }

    public Kerb5Authenticator clone() {
        Kerb5Authenticator kerb5Authenticator = new Kerb5Authenticator(getSubject());
        cloneInternal(kerb5Authenticator, this);
        return kerb5Authenticator;
    }

    public w createContext(d dVar, String str, String str2, byte[] bArr, boolean z10) throws SmbException {
        if (str2.indexOf(46) >= 0 || !str2.toUpperCase(Locale.ROOT).equals(str2)) {
            try {
                a aVar = new a(bArr);
                Logger logger = log;
                if (logger.isDebugEnabled()) {
                    logger.debug("Have initial token " + aVar);
                }
                if (aVar.i() != null) {
                    HashSet hashSet = new HashSet(Arrays.asList(aVar.i()));
                    boolean z11 = false;
                    for (y contains : m.f91902g) {
                        z11 |= hashSet.contains(contains);
                    }
                    if ((!z11 || this.forceFallback) && this.canFallback && dVar.b().k0()) {
                        log.debug("Falling back to NTLM authentication");
                        return super.createContext(dVar, str, str2, bArr, z10);
                    } else if (!z11) {
                        throw new SmbUnsupportedOperationException("Server does not support kerberos authentication");
                    }
                }
            } catch (SmbException e10) {
                throw e10;
            } catch (IOException e11) {
                log.debug("Ignoring invalid initial token", (Throwable) e11);
            }
            try {
                return createContext(dVar, str, str2);
            } catch (GSSException e12) {
                throw new SmbException("Context setup failed", (Throwable) e12);
            }
        } else {
            throw new SmbUnsupportedOperationException("Cannot use netbios/short names with kerberos authentication, have " + str2);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Kerb5Authenticator)) {
            return false;
        }
        return Objects.equals(getSubject(), ((Kerb5Authenticator) obj).getSubject());
    }

    public int getLifeTime() {
        return this.contextLifetime;
    }

    public String getRealm() {
        return this.realm;
    }

    public String getService() {
        return this.service;
    }

    public Subject getSubject() {
        return this.subject;
    }

    public String getUser() {
        return this.user;
    }

    public String getUserDomain() {
        if (this.realm == null && getSubject() != null) {
            Iterator<Principal> it2 = getSubject().getPrincipals().iterator();
            while (it2.hasNext()) {
                try {
                    return it2.next().getRealm();
                } catch (Exception unused) {
                }
            }
        }
        String str = this.realm;
        return str != null ? str : super.getUserDomain();
    }

    public int getUserLifeTime() {
        return this.userLifetime;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean isAnonymous() {
        return getSubject() == null && super.isAnonymous();
    }

    public boolean isPreferredMech(y yVar) {
        return isAnonymous() ? super.isPreferredMech(yVar) : PREFERRED_MECHS.contains(yVar);
    }

    public void refresh() throws CIFSException {
        throw new SmbUnsupportedOperationException("Refreshing credentials is not supported by this authenticator");
    }

    public void setForceFallback(boolean z10) {
        this.forceFallback = z10;
    }

    public void setLifeTime(int i10) {
        this.contextLifetime = i10;
    }

    public void setRealm(String str) {
        this.realm = str;
    }

    public void setService(String str) {
        this.service = str;
    }

    /* access modifiers changed from: protected */
    public void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public void setUser(String str) {
        this.user = str;
    }

    public void setUserLifeTime(int i10) {
        this.userLifetime = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Kerb5Authenticatior[subject=");
        sb2.append(getSubject() != null ? getSubject().getPrincipals() : null);
        sb2.append(",user=");
        sb2.append(this.user);
        sb2.append(",realm=");
        sb2.append(this.realm);
        sb2.append("]");
        return sb2.toString();
    }
}
